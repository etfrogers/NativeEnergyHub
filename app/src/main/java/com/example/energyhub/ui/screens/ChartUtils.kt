package com.example.energyhub.ui.screens

import android.animation.ArgbEvaluator
import androidx.annotation.ColorRes
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.unit.dp
import com.patrykandpatrick.vico.compose.cartesian.CartesianChartHost
import com.patrykandpatrick.vico.compose.cartesian.layer.rememberColumnCartesianLayer
import com.patrykandpatrick.vico.compose.cartesian.layer.rememberLineCartesianLayer
import com.patrykandpatrick.vico.compose.cartesian.layer.rememberLine
import com.patrykandpatrick.vico.compose.cartesian.rememberCartesianChart
import com.patrykandpatrick.vico.compose.cartesian.rememberVicoZoomState
import com.patrykandpatrick.vico.compose.common.component.rememberLineComponent
import com.patrykandpatrick.vico.core.cartesian.Zoom
import com.patrykandpatrick.vico.core.cartesian.axis.Axis
import com.patrykandpatrick.vico.core.cartesian.data.CartesianChartModelProducer
import com.patrykandpatrick.vico.core.cartesian.data.ColumnCartesianLayerModel
import com.patrykandpatrick.vico.core.cartesian.data.LineCartesianLayerModel
import com.patrykandpatrick.vico.core.cartesian.layer.ColumnCartesianLayer
import com.patrykandpatrick.vico.core.common.shape.Shape
import kotlinx.datetime.TimeZone
import com.example.energyhub.model.minusAssign
import com.example.energyhub.model.sum
import com.example.energyhub.model.toFractionalHours
import com.patrykandpatrick.vico.compose.cartesian.axis.rememberBottom
import com.patrykandpatrick.vico.compose.cartesian.axis.rememberStart
import com.patrykandpatrick.vico.core.cartesian.axis.HorizontalAxis
import com.patrykandpatrick.vico.core.cartesian.axis.VerticalAxis
import com.patrykandpatrick.vico.core.cartesian.layer.LineCartesianLayer
import com.patrykandpatrick.vico.core.common.Fill

//internal class HorizontalAxisItemPlacer(
//    private val spacing: Int,
//    private val offset: Int = 0,
//    private val shiftExtremeTicks: Boolean,
//    private val addExtremeLabelPadding: Boolean = false,
//) : HorizontalAxis.ItemPlacer {
//    private val CartesianMeasureContext.addExtremeLabelPadding
//        get() =
//            this@HorizontalAxisItemPlacer.addExtremeLabelPadding &&
//                    horizontalLayout is HorizontalLayout.FullWidth
//
//    private val ChartValues.measuredLabelValues
//        get() = buildList {
//            add(minX)
//            if (xLength < xStep) return@buildList
//            add(minX + xStep * floor(xLength / xStep))
//            if (xLength >= 2 * xStep) add(minX + xStep * round((xLength / 2) / xStep))
//        }
//
//    override fun getShiftExtremeLines(context: CartesianDrawContext): Boolean = shiftExtremeTicks
//
//    override fun getFirstLabelValue(context: CartesianMeasureContext, maxLabelWidth: Float) =
//        if (context.addExtremeLabelPadding)
//            context.chartValues.minX + offset * context.chartValues.xStep
//        else null
//
//    override fun getLastLabelValue(context: CartesianMeasureContext, maxLabelWidth: Float) =
//        if (context.addExtremeLabelPadding) {
//            with(context.chartValues) { maxX - (xLength - xStep * offset) % (xStep * spacing) }
//        } else {
//            null
//        }
//
//    override fun getLabelValues(
//        context: CartesianDrawContext,
//        visibleXRange: ClosedFloatingPointRange<Float>,
//        fullXRange: ClosedFloatingPointRange<Float>,
//        maxLabelWidth: Float,
//    ): List<Float> {
//        with(context) {
//            val dynamicSpacing =
//                spacing *
//                        if (this.addExtremeLabelPadding) {
//                            ceil(maxLabelWidth / (horizontalDimensions.xSpacing * spacing)).toInt()
//                        } else {
//                            1
//                        }
//            val remainder =
//                ((visibleXRange.start - chartValues.minX) / chartValues.xStep - offset) % dynamicSpacing
//            val firstValue =
//                visibleXRange.start + (dynamicSpacing - remainder) % dynamicSpacing * chartValues.xStep
//            val minXOffset = chartValues.minX % chartValues.xStep
//            val values = mutableListOf<Float>()
//            var multiplier = -LABEL_OVERFLOW_SIZE
//            var hasEndOverflow = false
//            while (true) {
//                var potentialValue = firstValue + multiplier++ * dynamicSpacing * chartValues.xStep
//                potentialValue =
//                    chartValues.xStep * round((potentialValue - minXOffset) / chartValues.xStep) + minXOffset
//                if (potentialValue < chartValues.minX || potentialValue == fullXRange.start) continue
//                if (potentialValue > chartValues.maxX || potentialValue == fullXRange.endInclusive) break
//                values += potentialValue
//                if (
//                    potentialValue > visibleXRange.endInclusive &&
//                    hasEndOverflow.also { hasEndOverflow = true }
//                )
//                    break
//            }
//            return values
//        }
//    }
//
//    override fun getWidthMeasurementLabelValues(
//        context: CartesianMeasureContext,
//        horizontalDimensions: HorizontalDimensions,
//        fullXRange: ClosedFloatingPointRange<Float>,
//    ) = if (context.addExtremeLabelPadding) context.chartValues.measuredLabelValues else emptyList()
//
//    override fun getHeightMeasurementLabelValues(
//        context: CartesianMeasureContext,
//        horizontalDimensions: HorizontalDimensions,
//        fullXRange: ClosedFloatingPointRange<Float>,
//        maxLabelWidth: Float,
//    ) = context.chartValues.measuredLabelValues
//
//    override fun getLineValues(
//        context: CartesianDrawContext,
//        visibleXRange: ClosedFloatingPointRange<Float>,
//        fullXRange: ClosedFloatingPointRange<Float>,
//        maxLabelWidth: Float,
//    ): List<Float> {
//        return getLabelValues(context,visibleXRange, fullXRange, maxLabelWidth)}
//
//    override fun getStartHorizontalAxisInset(
//        context: CartesianMeasureContext,
//        horizontalDimensions: HorizontalDimensions,
//        tickThickness: Float,
//        maxLabelWidth: Float,
//    ): Float {
//        val tickSpace = if (shiftExtremeTicks) tickThickness else (tickThickness/2)
//        return when (context.horizontalLayout) {
//            is HorizontalLayout.Segmented -> tickSpace
//            is HorizontalLayout.FullWidth ->
//                (tickSpace - horizontalDimensions.unscalableStartPadding).coerceAtLeast(0f)
//        }
//    }
//
//    override fun getEndHorizontalAxisInset(
//        context: CartesianMeasureContext,
//        horizontalDimensions: HorizontalDimensions,
//        tickThickness: Float,
//        maxLabelWidth: Float,
//    ): Float {
//        val tickSpace = if (shiftExtremeTicks) tickThickness else (tickThickness/2)
//        return when (context.horizontalLayout) {
//            is HorizontalLayout.Segmented -> tickSpace
//            is HorizontalLayout.FullWidth ->
//                (tickSpace - horizontalDimensions.unscalableEndPadding).coerceAtLeast(0f)
//        }
//    }
//
//    private companion object {
//        const val LABEL_OVERFLOW_SIZE = 2
//        const val TICK_OVERFLOW_SIZE = 1
//    }
//}

@Composable
//internal fun rememberMarker(
//    labelPosition: DefaultCartesianMarker.LabelPosition = DefaultCartesianMarker.LabelPosition.Top,
//    showIndicator: Boolean = true,
//): CartesianMarker {
//    val labelBackgroundShape = Shape. markerCornered(Corner.FullyRounded)
//    val labelBackground =
//        rememberShapeComponent(shape = labelBackgroundShape, color = MaterialTheme.colorScheme.surface)
//            .setShadow(
//                radius = LABEL_BACKGROUND_SHADOW_RADIUS_DP,
//                dy = LABEL_BACKGROUND_SHADOW_DY_DP,
////                applyElevationOverlay = true,
//            )
//    val label =
//        rememberTextComponent(
//            color = MaterialTheme.colorScheme.onSurface,
//            background = labelBackground,
//            padding = Dimensions.of(8.dp, 4.dp),
//            typeface = Typeface.MONOSPACE,
//            textAlignment = Layout.Alignment.ALIGN_CENTER,
//            minWidth = TextComponent.MinWidth.fixed(40.dp),
//        )
//    val indicatorFrontComponent =
//        rememberShapeComponent(
//            shape = Shape.Pill,
//            color = MaterialTheme.colorScheme.surface)
//    val indicatorCenterComponent = rememberShapeComponent(shape = Shape.Pill)
//    val indicatorRearComponent = rememberShapeComponent(shape = Shape.Pill)
//    val indicator =
//        rememberLayeredComponent(
//            rear = indicatorRearComponent,
//            front =
//            rememberLayeredComponent(
//                rear = indicatorCenterComponent,
//                front = indicatorFrontComponent,
//                padding = Dimensions.of(5.dp),
//            ),
//            padding = Dimensions.of(10.dp),
//        )
//    val guideline = rememberAxisGuidelineComponent()
//    return remember(label, labelPosition, indicator, showIndicator, guideline) {
//        object :
//            DefaultCartesianMarker(
//                label = label,
//                labelPosition = labelPosition,
//                indicator = if (showIndicator) indicator else null,
//                indicatorSizeDp = 36f,
//                setIndicatorColor =
//                if (showIndicator) {
//                    { color ->
//                        indicatorRearComponent.color = Color(color).copy(alpha = .15f).toArgb()
//                        indicatorCenterComponent.color = color
//                        indicatorCenterComponent.setShadow(radius = 12f, color = color)
//                    }
//                } else {
//                    null
//                },
//                guideline = guideline,
//            ) {
////            override fun updateInsets(
////                context: CartesianMeasureContext,
////                outInsets: Insets,
////                horizontalDimensions: HorizontalDimensions,
////            ) {
////                with(context) {
////                    super.getInsets(context, outInsets, horizontalDimensions)
////                    val baseShadowInsetDp =
////                        CLIPPING_FREE_SHADOW_RADIUS_MULTIPLIER * LABEL_BACKGROUND_SHADOW_RADIUS_DP
////                    outInsets.top += (baseShadowInsetDp - LABEL_BACKGROUND_SHADOW_DY_DP).pixels
////                    outInsets.bottom += (baseShadowInsetDp + LABEL_BACKGROUND_SHADOW_DY_DP).pixels
////                }
////            }
//        }
//    }
//}

//private const val LABEL_BACKGROUND_SHADOW_RADIUS_DP = 4f
//private const val LABEL_BACKGROUND_SHADOW_DY_DP = 2f

//@Composable
fun totalCartesianColumnLayer(@ColorRes colorIds: List<Int>): ColumnCartesianLayer {
    return rememberColumnCartesianLayer(
        columnProvider =
        ColumnCartesianLayer.ColumnProvider.series(
            colorIds.map { color ->
                rememberLineComponent(
                    fill = Fill(colorResource(id = color).toArgb()),
                    thickness = 40.dp,
                    shape = Shape.Rectangle
                )
            }
        ),
        mergeMode = { ColumnCartesianLayer.MergeMode.Stacked },
        verticalAxisPosition = Axis.Position.Vertical.Start,
    )
}

internal fun ColumnCartesianLayerModel.BuilderScope.singleSeries(x: Int, vararg y: Number) {
    y.forEach {
        series(listOf(x), listOf(it))
    }
}

internal fun LineCartesianLayerModel.BuilderScope.stackedSeries(
    x: List<Number>,
    vararg y: List<Number>
) {
    val topLine = y.toList().sum().toMutableList()
    y.forEach {
        series(x, topLine)
        topLine -= it
    }
}

@Composable
fun DailyChart(
    @ColorRes colors: List<Int>,
    timezone: TimeZone,
    modelProducer: CartesianChartModelProducer,
    modifier: Modifier = Modifier,
    maxY: Float? = null,
    solidColor: Boolean = true
) {
//    val marker = rememberMarker()
    CartesianChartHost(
        chart =
        rememberCartesianChart(
            rememberLineCartesianLayer(
                LineCartesianLayer.LineProvider.series(
                    colors.map {
                        colorResource(id = it).let { color ->
                            val backgroundColors = if (solidColor) {
                                val palerColor: Int = ArgbEvaluator().evaluate(
                                    0.5f,
                                    color.toArgb(),
                                    Color.White.toArgb()
                                )!! as Int
                                listOf(color, Color(color = palerColor))
                            } else {
                                listOf(color.copy(alpha = 0.5f), color.copy(alpha = 0f))
                            }
                            LineCartesianLayer.rememberLine(
                                fill = LineCartesianLayer.LineFill.single(Fill(color.toArgb())),
                                areaFill = LineCartesianLayer.AreaFill.double(
                                    Fill(backgroundColors[0].toArgb()),
                                    Fill(backgroundColors[1].toArgb()),
                                ),
                            )
                        }
                    },
                ),
//                axisValueOverrider = AxisValueOverrider.fixed(
//                    minX = 0f, maxX = 24f, minY = 0f, maxY = maxY
//                )
            ),
            startAxis = VerticalAxis.rememberStart(

            ),
            bottomAxis = HorizontalAxis.rememberBottom(
                guideline = null,
//                itemPlacer = HorizontalAxisItemPlacer(
//                    spacing = 12,
//                    shiftExtremeTicks = true
//                )
            ),
//            persistentMarkers = rememberExtraLambda(marker) {
//                marker at Clock.System.now().toFractionalHours(timezone)
//            },
//            marker = marker,
        ),
        modelProducer = modelProducer,
        modifier = modifier.fillMaxWidth(),
        zoomState = rememberVicoZoomState(zoomEnabled = false, initialZoom = Zoom.Content),
    )
}