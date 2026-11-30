package p005g1;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.runtime.d0;
import androidx.compose.ui.graphics.i0;
import j1.a0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.n3;
import p010y.t;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b+\b\u0007\u0018\u00002\u00020\u0001BÏ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0002\u0012\u0006\u0010\u0014\u001a\u00020\u0002\u0012\u0006\u0010\u0015\u001a\u00020\u0002\u0012\u0006\u0010\u0016\u001a\u00020\u0002\u0012\u0006\u0010\u0017\u001a\u00020\u0002\u0012\u0006\u0010\u0018\u001a\u00020\u0002\u0012\u0006\u0010\u0019\u001a\u00020\u0002\u0012\u0006\u0010\u001a\u001a\u00020\u0002\u0012\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0089\u0002\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u00022\b\b\u0002\u0010\u0013\u001a\u00020\u00022\b\b\u0002\u0010\u0014\u001a\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u00022\b\b\u0002\u0010\u0016\u001a\u00020\u00022\b\b\u0002\u0010\u0017\u001a\u00020\u00022\b\b\u0002\u0010\u0018\u001a\u00020\u00022\b\b\u0002\u0010\u0019\u001a\u00020\u00022\b\b\u0002\u0010\u001a\u001a\u00020\u00022\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001f\u0010 J#\u0010#\u001a\u00020\u001b*\u0004\u0018\u00010\u001b2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001b0!H\u0000¢\u0006\u0004\b#\u0010$J5\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00020*2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020%2\u0006\u0010(\u001a\u00020%2\u0006\u0010)\u001a\u00020%H\u0001¢\u0006\u0004\b+\u0010,J-\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00020*2\u0006\u0010'\u001a\u00020%2\u0006\u0010)\u001a\u00020%2\u0006\u0010-\u001a\u00020%H\u0001¢\u0006\u0004\b.\u0010/J-\u00101\u001a\b\u0012\u0004\u0012\u00020\u00020*2\u0006\u00100\u001a\u00020%2\u0006\u0010'\u001a\u00020%2\u0006\u0010)\u001a\u00020%H\u0001¢\u0006\u0004\b1\u0010/J%\u00102\u001a\b\u0012\u0004\u0012\u00020\u00020*2\u0006\u0010'\u001a\u00020%2\u0006\u0010)\u001a\u00020%H\u0001¢\u0006\u0004\b2\u00103J\u001a\u00105\u001a\u00020%2\b\u00104\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b5\u00106J\u000f\u00108\u001a\u000207H\u0016¢\u0006\u0004\b8\u00109R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010;\u001a\u0004\b>\u0010=R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b?\u0010;\u001a\u0004\b@\u0010=R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u0010;\u001a\u0004\bA\u0010=R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010;\u001a\u0004\bB\u0010=R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b<\u0010;\u001a\u0004\bC\u0010=R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bD\u0010;\u001a\u0004\bE\u0010=R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bF\u0010;\u001a\u0004\bG\u0010=R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b@\u0010;\u001a\u0004\bH\u0010=R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bC\u0010;\u001a\u0004\bI\u0010=R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b>\u0010;\u001a\u0004\bJ\u0010=R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bK\u0010;\u001a\u0004\bL\u0010=R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bA\u0010;\u001a\u0004\bM\u0010=R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010;\u001a\u0004\bN\u0010=R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b2\u0010;\u001a\u0004\bO\u0010=R\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b1\u0010;\u001a\u0004\bP\u0010=R\u0017\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bQ\u0010;\u001a\u0004\bR\u0010=R\u0017\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bS\u0010;\u001a\u0004\bT\u0010=R\u0017\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bU\u0010;\u001a\u0004\bV\u0010=R\u0017\u0010\u0016\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bW\u0010;\u001a\u0004\bX\u0010=R\u0017\u0010\u0017\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bY\u0010;\u001a\u0004\bK\u0010=R\u0017\u0010\u0018\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bZ\u0010;\u001a\u0004\b[\u0010=R\u0017\u0010\u0019\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\\\u0010;\u001a\u0004\b]\u0010=R\u0017\u0010\u001a\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b^\u0010;\u001a\u0004\bF\u0010=R\u0017\u0010\u001c\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b_\u0010`\u001a\u0004\bD\u0010a¨\u0006b"}, d2 = {"Lg1/z2;", "", "Landroidx/compose/ui/graphics/i0;", "containerColor", "titleContentColor", "headlineContentColor", "weekdayContentColor", "subheadContentColor", "navigationContentColor", "yearContentColor", "disabledYearContentColor", "currentYearContentColor", "selectedYearContentColor", "disabledSelectedYearContentColor", "selectedYearContainerColor", "disabledSelectedYearContainerColor", "dayContentColor", "disabledDayContentColor", "selectedDayContentColor", "disabledSelectedDayContentColor", "selectedDayContainerColor", "disabledSelectedDayContainerColor", "todayContentColor", "todayDateBorderColor", "dayInSelectionRangeContainerColor", "dayInSelectionRangeContentColor", "dividerColor", "Lg1/he;", "dateTextFieldColors", "<init>", "(JJJJJJJJJJJJJJJJJJJJJJJJLg1/he;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "b", "(JJJJJJJJJJJJJJJJJJJJJJJJLg1/he;)Lg1/z2;", "Lkotlin/Function0;", "block", "n", "(Lg1/he;Lkotlin/jvm/functions/Function0;)Lg1/he;", "", "isToday", "selected", "inRange", "enabled", "Lk1/n3;", "e", "(ZZZZLandroidx/compose/runtime/Composer;I)Lk1/n3;", "animate", "d", "(ZZZLandroidx/compose/runtime/Composer;I)Lk1/n3;", "currentYear", "p", "o", "(ZZLandroidx/compose/runtime/Composer;I)Lk1/n3;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "J", "f", "()J", "k", "c", "i", "m", "getSubheadContentColor-0d7_KjU", "j", "g", "getYearContentColor-0d7_KjU", "h", "getDisabledYearContentColor-0d7_KjU", "getCurrentYearContentColor-0d7_KjU", "getSelectedYearContentColor-0d7_KjU", "getDisabledSelectedYearContentColor-0d7_KjU", "l", "getSelectedYearContainerColor-0d7_KjU", "getDisabledSelectedYearContainerColor-0d7_KjU", "getDayContentColor-0d7_KjU", "getDisabledDayContentColor-0d7_KjU", "getSelectedDayContentColor-0d7_KjU", "q", "getDisabledSelectedDayContentColor-0d7_KjU", "r", "getSelectedDayContainerColor-0d7_KjU", "s", "getDisabledSelectedDayContainerColor-0d7_KjU", "t", "getTodayContentColor-0d7_KjU", "u", "v", "getDayInSelectionRangeContainerColor-0d7_KjU", "w", "getDayInSelectionRangeContentColor-0d7_KjU", "x", "y", "Lg1/he;", "()Lg1/he;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerColors\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,2305:1\n646#2:2306\n635#2:2307\n646#2:2308\n635#2:2309\n646#2:2310\n635#2:2311\n646#2:2312\n635#2:2313\n646#2:2314\n635#2:2315\n646#2:2316\n635#2:2317\n646#2:2318\n635#2:2319\n646#2:2320\n635#2:2321\n646#2:2322\n635#2:2323\n646#2:2324\n635#2:2325\n646#2:2326\n635#2:2327\n646#2:2328\n635#2:2329\n646#2:2330\n635#2:2331\n646#2:2332\n635#2:2333\n646#2:2334\n635#2:2335\n646#2:2336\n635#2:2337\n646#2:2338\n635#2:2339\n646#2:2340\n635#2:2341\n646#2:2342\n635#2:2343\n646#2:2344\n635#2:2345\n646#2:2346\n635#2:2347\n646#2:2348\n635#2:2349\n646#2:2350\n635#2:2351\n646#2:2352\n635#2:2353\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerColors\n*L\n895#1:2306\n895#1:2307\n896#1:2308\n896#1:2309\n897#1:2310\n897#1:2311\n898#1:2312\n898#1:2313\n899#1:2314\n899#1:2315\n900#1:2316\n900#1:2317\n901#1:2318\n901#1:2319\n902#1:2320\n902#1:2321\n903#1:2322\n903#1:2323\n904#1:2324\n904#1:2325\n905#1:2326\n905#1:2327\n906#1:2328\n906#1:2329\n907#1:2330\n907#1:2331\n910#1:2332\n910#1:2333\n911#1:2334\n911#1:2335\n912#1:2336\n912#1:2337\n913#1:2338\n913#1:2339\n914#1:2340\n914#1:2341\n915#1:2342\n915#1:2343\n916#1:2344\n916#1:2345\n917#1:2346\n917#1:2347\n918#1:2348\n918#1:2349\n919#1:2350\n919#1:2351\n920#1:2352\n920#1:2353\n*E\n"})
public final class z2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final long containerColor;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final long titleContentColor;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final long headlineContentColor;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final long weekdayContentColor;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final long subheadContentColor;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final long navigationContentColor;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final long yearContentColor;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final long disabledYearContentColor;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final long currentYearContentColor;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final long selectedYearContentColor;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final long disabledSelectedYearContentColor;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final long selectedYearContainerColor;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final long disabledSelectedYearContainerColor;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final long dayContentColor;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final long disabledDayContentColor;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final long selectedDayContentColor;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final long disabledSelectedDayContentColor;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final long selectedDayContainerColor;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final long disabledSelectedDayContainerColor;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private final long todayContentColor;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final long todayDateBorderColor;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final long dayInSelectionRangeContainerColor;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final long dayInSelectionRangeContentColor;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final long dividerColor;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final he dateTextFieldColors;

    public /* synthetic */ z2(long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, he heVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(j6, j7, j8, j9, j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, j22, j23, j24, j25, j26, j27, j28, j29, heVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final he c(z2 z2Var) {
        return z2Var.dateTextFieldColors;
    }

    public final z2 b(long containerColor, long titleContentColor, long headlineContentColor, long weekdayContentColor, long subheadContentColor, long navigationContentColor, long yearContentColor, long disabledYearContentColor, long currentYearContentColor, long selectedYearContentColor, long disabledSelectedYearContentColor, long selectedYearContainerColor, long disabledSelectedYearContainerColor, long dayContentColor, long disabledDayContentColor, long selectedDayContentColor, long disabledSelectedDayContentColor, long selectedDayContainerColor, long disabledSelectedDayContainerColor, long todayContentColor, long todayDateBorderColor, long dayInSelectionRangeContainerColor, long dayInSelectionRangeContentColor, long dividerColor, he dateTextFieldColors) {
        return new z2(containerColor != 16 ? containerColor : this.containerColor, titleContentColor != 16 ? titleContentColor : this.titleContentColor, headlineContentColor != 16 ? headlineContentColor : this.headlineContentColor, weekdayContentColor != 16 ? weekdayContentColor : this.weekdayContentColor, subheadContentColor != 16 ? subheadContentColor : this.subheadContentColor, navigationContentColor != 16 ? navigationContentColor : this.navigationContentColor, yearContentColor != 16 ? yearContentColor : this.yearContentColor, disabledYearContentColor != 16 ? disabledYearContentColor : this.disabledYearContentColor, currentYearContentColor != 16 ? currentYearContentColor : this.currentYearContentColor, selectedYearContentColor != 16 ? selectedYearContentColor : this.selectedYearContentColor, disabledSelectedYearContentColor != 16 ? disabledSelectedYearContentColor : this.disabledSelectedYearContentColor, selectedYearContainerColor != 16 ? selectedYearContainerColor : this.selectedYearContainerColor, disabledSelectedYearContainerColor != 16 ? disabledSelectedYearContainerColor : this.disabledSelectedYearContainerColor, dayContentColor != 16 ? dayContentColor : this.dayContentColor, disabledDayContentColor != 16 ? disabledDayContentColor : this.disabledDayContentColor, selectedDayContentColor != 16 ? selectedDayContentColor : this.selectedDayContentColor, disabledSelectedDayContentColor != 16 ? disabledSelectedDayContentColor : this.disabledSelectedDayContentColor, selectedDayContainerColor != 16 ? selectedDayContainerColor : this.selectedDayContainerColor, disabledSelectedDayContainerColor != 16 ? disabledSelectedDayContainerColor : this.disabledSelectedDayContainerColor, todayContentColor != 16 ? todayContentColor : this.todayContentColor, todayDateBorderColor != 16 ? todayDateBorderColor : this.todayDateBorderColor, dayInSelectionRangeContainerColor != 16 ? dayInSelectionRangeContainerColor : this.dayInSelectionRangeContainerColor, dayInSelectionRangeContentColor != 16 ? dayInSelectionRangeContentColor : this.dayInSelectionRangeContentColor, dividerColor != 16 ? dividerColor : this.dividerColor, n(dateTextFieldColors, new Function0() { // from class: g1.y2
            public final Object invoke() {
                return z2.c(this.f15448a);
            }
        }), null);
    }

    public final n3<i0> d(boolean z6, boolean z7, boolean z8, Composer composer, int i6) {
        long jH;
        n3<i0> n3VarO;
        if (d.P()) {
            d.Y(-1240482658, i6, -1, "androidx.compose.material3.DatePickerColors.dayContainerColor (DatePicker.kt:976)");
        }
        if (z6) {
            jH = z7 ? this.selectedDayContainerColor : this.disabledSelectedDayContainerColor;
        } else {
            jH = i0.INSTANCE.h();
        }
        long j6 = jH;
        if (z8) {
            composer.v(-1319856736);
            n3VarO = t.b(j6, n9.b(a0.DefaultEffects, composer, 6), null, null, composer, 0, 12);
            composer.t();
        } else {
            composer.v(-1319630064);
            n3VarO = d0.o(i0.l(j6), composer, 0);
            composer.t();
        }
        if (d.P()) {
            d.X();
        }
        return n3VarO;
    }

    public final n3<i0> e(boolean z6, boolean z7, boolean z8, boolean z9, Composer composer, int i6) {
        long j6;
        n3<i0> n3VarB;
        if (d.P()) {
            d.Y(-1233694918, i6, -1, "androidx.compose.material3.DatePickerColors.dayContentColor (DatePicker.kt:940)");
        }
        if (z7 && z9) {
            j6 = this.selectedDayContentColor;
        } else if (z7 && !z9) {
            j6 = this.disabledSelectedDayContentColor;
        } else if (z8 && z9) {
            j6 = this.dayInSelectionRangeContentColor;
        } else if (z8 && !z9) {
            j6 = this.disabledDayContentColor;
        } else if (z6 && z9) {
            j6 = this.todayContentColor;
        } else {
            j6 = z9 ? this.dayContentColor : this.disabledDayContentColor;
        }
        long j7 = j6;
        if (z8) {
            composer.v(-969483020);
            n3VarB = d0.o(i0.l(j7), composer, 0);
            composer.t();
        } else {
            composer.v(-969417610);
            n3VarB = t.b(j7, n9.b(a0.DefaultEffects, composer, 6), null, null, composer, 0, 12);
            composer.t();
        }
        if (d.P()) {
            d.X();
        }
        return n3VarB;
    }

    public boolean equals(Object other) {
        if (!(other instanceof z2)) {
            return false;
        }
        z2 z2Var = (z2) other;
        return i0.r(this.containerColor, z2Var.containerColor) && i0.r(this.titleContentColor, z2Var.titleContentColor) && i0.r(this.headlineContentColor, z2Var.headlineContentColor) && i0.r(this.weekdayContentColor, z2Var.weekdayContentColor) && i0.r(this.subheadContentColor, z2Var.subheadContentColor) && i0.r(this.yearContentColor, z2Var.yearContentColor) && i0.r(this.disabledYearContentColor, z2Var.disabledYearContentColor) && i0.r(this.currentYearContentColor, z2Var.currentYearContentColor) && i0.r(this.selectedYearContentColor, z2Var.selectedYearContentColor) && i0.r(this.disabledSelectedYearContentColor, z2Var.disabledSelectedYearContentColor) && i0.r(this.selectedYearContainerColor, z2Var.selectedYearContainerColor) && i0.r(this.disabledSelectedYearContainerColor, z2Var.disabledSelectedYearContainerColor) && i0.r(this.dayContentColor, z2Var.dayContentColor) && i0.r(this.disabledDayContentColor, z2Var.disabledDayContentColor) && i0.r(this.selectedDayContentColor, z2Var.selectedDayContentColor) && i0.r(this.disabledSelectedDayContentColor, z2Var.disabledSelectedDayContentColor) && i0.r(this.selectedDayContainerColor, z2Var.selectedDayContainerColor) && i0.r(this.disabledSelectedDayContainerColor, z2Var.disabledSelectedDayContainerColor) && i0.r(this.todayContentColor, z2Var.todayContentColor) && i0.r(this.todayDateBorderColor, z2Var.todayDateBorderColor) && i0.r(this.dayInSelectionRangeContainerColor, z2Var.dayInSelectionRangeContainerColor) && i0.r(this.dayInSelectionRangeContentColor, z2Var.dayInSelectionRangeContentColor);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final long getContainerColor() {
        return this.containerColor;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final he getDateTextFieldColors() {
        return this.dateTextFieldColors;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final long getDividerColor() {
        return this.dividerColor;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((i0.x(this.containerColor) * 31) + i0.x(this.titleContentColor)) * 31) + i0.x(this.headlineContentColor)) * 31) + i0.x(this.weekdayContentColor)) * 31) + i0.x(this.subheadContentColor)) * 31) + i0.x(this.yearContentColor)) * 31) + i0.x(this.disabledYearContentColor)) * 31) + i0.x(this.currentYearContentColor)) * 31) + i0.x(this.selectedYearContentColor)) * 31) + i0.x(this.disabledSelectedYearContentColor)) * 31) + i0.x(this.selectedYearContainerColor)) * 31) + i0.x(this.disabledSelectedYearContainerColor)) * 31) + i0.x(this.dayContentColor)) * 31) + i0.x(this.disabledDayContentColor)) * 31) + i0.x(this.selectedDayContentColor)) * 31) + i0.x(this.disabledSelectedDayContentColor)) * 31) + i0.x(this.selectedDayContainerColor)) * 31) + i0.x(this.disabledSelectedDayContainerColor)) * 31) + i0.x(this.todayContentColor)) * 31) + i0.x(this.todayDateBorderColor)) * 31) + i0.x(this.dayInSelectionRangeContainerColor)) * 31) + i0.x(this.dayInSelectionRangeContentColor);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final long getHeadlineContentColor() {
        return this.headlineContentColor;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final long getNavigationContentColor() {
        return this.navigationContentColor;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final long getTitleContentColor() {
        return this.titleContentColor;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final long getTodayDateBorderColor() {
        return this.todayDateBorderColor;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final long getWeekdayContentColor() {
        return this.weekdayContentColor;
    }

    public final he n(he heVar, Function0<he> function0) {
        return heVar == null ? (he) function0.invoke() : heVar;
    }

    public final n3<i0> o(boolean z6, boolean z7, Composer composer, int i6) {
        long jH;
        if (d.P()) {
            d.Y(-1306331107, i6, -1, "androidx.compose.material3.DatePickerColors.yearContainerColor (DatePicker.kt:1030)");
        }
        if (z6) {
            jH = z7 ? this.selectedYearContainerColor : this.disabledSelectedYearContainerColor;
        } else {
            jH = i0.INSTANCE.h();
        }
        n3<i0> n3VarB = t.b(jH, n9.b(a0.DefaultEffects, composer, 6), null, null, composer, 0, 12);
        if (d.P()) {
            d.X();
        }
        return n3VarB;
    }

    public final n3<i0> p(boolean z6, boolean z7, boolean z8, Composer composer, int i6) {
        long j6;
        if (d.P()) {
            d.Y(874111097, i6, -1, "androidx.compose.material3.DatePickerColors.yearContentColor (DatePicker.kt:1006)");
        }
        if (z7 && z8) {
            j6 = this.selectedYearContentColor;
        } else if (z7 && !z8) {
            j6 = this.disabledSelectedYearContentColor;
        } else if (z6 && z8) {
            j6 = this.currentYearContentColor;
        } else {
            j6 = z8 ? this.yearContentColor : this.disabledYearContentColor;
        }
        n3<i0> n3VarB = t.b(j6, n9.b(a0.DefaultEffects, composer, 6), null, null, composer, 0, 12);
        if (d.P()) {
            d.X();
        }
        return n3VarB;
    }

    private z2(long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, he heVar) {
        this.containerColor = j6;
        this.titleContentColor = j7;
        this.headlineContentColor = j8;
        this.weekdayContentColor = j9;
        this.subheadContentColor = j10;
        this.navigationContentColor = j11;
        this.yearContentColor = j12;
        this.disabledYearContentColor = j13;
        this.currentYearContentColor = j14;
        this.selectedYearContentColor = j15;
        this.disabledSelectedYearContentColor = j16;
        this.selectedYearContainerColor = j17;
        this.disabledSelectedYearContainerColor = j18;
        this.dayContentColor = j19;
        this.disabledDayContentColor = j20;
        this.selectedDayContentColor = j21;
        this.disabledSelectedDayContentColor = j22;
        this.selectedDayContainerColor = j23;
        this.disabledSelectedDayContainerColor = j24;
        this.todayContentColor = j25;
        this.todayDateBorderColor = j26;
        this.dayInSelectionRangeContainerColor = j27;
        this.dayInSelectionRangeContentColor = j28;
        this.dividerColor = j29;
        this.dateTextFieldColors = heVar;
    }
}
