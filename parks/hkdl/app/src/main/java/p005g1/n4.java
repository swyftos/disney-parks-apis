package p005g1;

import androidx.compose.animation.d;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.e3;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.j3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.r2;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.grid.LazyGridDslKt;
import androidx.compose.foundation.lazy.grid.LazyGridScope;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.k0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.platform.g1;
import com.baidu.location.LocationConst;
import g3.TextStyle;
import h1.CalendarDate;
import h1.CalendarMonth;
import h1.a2;
import h1.b2;
import h1.l1;
import h1.m1;
import h1.s0;
import h1.v0;
import h1.z1;
import j1.a0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import p002c0.w0;
import p004d3.ScrollAxisRange;
import p008k1.c0;
import p008k1.d3;
import p008k1.h2;
import p008k1.k2;
import p008k1.o1;
import p008k1.q3;
import u1.z;
import u2.d0;
import u3.r;
import z.h0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\f\u001ao\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001aE\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001am\u0010#\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0001¢\u0006\u0004\b#\u0010$\u001a;\u0010(\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010%\u001a\u00020\u00172\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\t0&2\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b(\u0010)\u001a£\u0001\u00104\u001a\u00020\t2\b\u0010*\u001a\u0004\u0018\u00010\u00122\u0006\u0010+\u001a\u00020\u00122\u0006\u0010%\u001a\u00020\u00172#\u0010/\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0012¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(.\u0012\u0004\u0012\u00020\t0&2!\u00101\u001a\u001d\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(0\u0012\u0004\u0012\u00020\t0&2\u0006\u00103\u001a\u0002022\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0003¢\u0006\u0004\b4\u00105\u001a\u008f\u0001\u00106\u001a\u00020\t2\b\u0010*\u001a\u0004\u0018\u00010\u00122\u0006\u0010+\u001a\u00020\u00122!\u0010/\u001a\u001d\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(.\u0012\u0004\u0012\u00020\t0&2!\u00101\u001a\u001d\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(0\u0012\u0004\u0012\u00020\t0&2\u0006\u00103\u001a\u0002022\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b6\u00107\u001aM\u0010<\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0006\u00109\u001a\u0002082\u0006\u0010:\u001a\u0002082\u0006\u0010;\u001a\u00020 2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0001¢\u0006\u0004\b<\u0010=\u001a\u008f\u0001\u0010@\u001a\u00020\t2\u0006\u0010?\u001a\u00020>2\b\u0010*\u001a\u0004\u0018\u00010\u00122!\u0010/\u001a\u001d\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(.\u0012\u0004\u0012\u00020\t0&2!\u00101\u001a\u001d\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(0\u0012\u0004\u0012\u00020\t0&2\u0006\u00103\u001a\u0002022\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b@\u0010A\u001aK\u0010B\u001a\u00020\t2\u0006\u0010?\u001a\u00020>2!\u00101\u001a\u001d\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(0\u0012\u0004\u0012\u00020\t0&2\u0006\u00103\u001a\u0002022\u0006\u0010\u0016\u001a\u00020\u0015H\u0080@¢\u0006\u0004\bB\u0010C\u001a\u001f\u0010D\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u00103\u001a\u000202H\u0001¢\u0006\u0004\bD\u0010E\u001a\u0084\u0001\u0010P\u001a\u00020\t2\u0006\u0010G\u001a\u00020F2!\u0010/\u001a\u001d\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(.\u0012\u0004\u0012\u00020\t0&2\u0006\u0010H\u001a\u00020\u00122\b\u0010I\u001a\u0004\u0018\u00010\u00122\b\u0010J\u001a\u0004\u0018\u00010\u00122\b\u0010L\u001a\u0004\u0018\u00010K2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0007\u001a\u00020\u00062\n\u0010O\u001a\u00060Mj\u0002`NH\u0001¢\u0006\u0004\bP\u0010Q\u001a\u0017\u0010S\u001a\u00020R2\u0006\u0010\u0016\u001a\u00020\u0015H\u0000¢\u0006\u0004\bS\u0010T\u001a9\u0010[\u001a\u0004\u0018\u00010Z2\u0006\u0010U\u001a\u00020\f2\u0006\u0010V\u001a\u00020\f2\u0006\u0010W\u001a\u00020\f2\u0006\u0010X\u001a\u00020\f2\u0006\u0010Y\u001a\u00020\fH\u0003¢\u0006\u0004\b[\u0010\\\u001ae\u0010e\u001a\u00020\t2\u0006\u0010]\u001a\u00020Z2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010^\u001a\u00020\f2\f\u0010_\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010`\u001a\u00020\f2\u0006\u0010a\u001a\u00020\f2\u0006\u0010b\u001a\u00020\f2\u0006\u0010c\u001a\u00020\f2\u0006\u0010d\u001a\u00020Z2\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\be\u0010f\u001ab\u0010i\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u00122!\u0010h\u001a\u001d\u0012\u0013\u0012\u00110R¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(g\u0012\u0004\u0012\u00020\t0&2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u00103\u001a\u0002022\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\bi\u0010j\u001aU\u0010l\u001a\u00020\t2\u0006\u0010]\u001a\u00020Z2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010^\u001a\u00020\f2\u0006\u0010k\u001a\u00020\f2\f\u0010_\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010a\u001a\u00020\f2\u0006\u0010d\u001a\u00020Z2\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\bl\u0010m\u001ai\u0010u\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010n\u001a\u00020\f2\u0006\u0010o\u001a\u00020\f2\u0006\u0010p\u001a\u00020\f2\u0006\u0010q\u001a\u00020Z2\f\u0010r\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010s\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010t\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\bu\u0010v\u001a=\u0010x\u001a\u00020\t2\f\u0010_\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010w\u001a\u00020\f2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0003¢\u0006\u0004\bx\u0010y\u001aA\u0010}\u001a\u00020\t2\f\u0010_\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010{\u001a\u00020z2\u0006\u0010|\u001a\u00020Z2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010a\u001a\u00020\fH\u0003¢\u0006\u0004\b}\u0010~\"\u001e\u0010\u0083\u0001\u001a\u00020 8\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u001f\u0010\u0086\u0001\u001a\u00020 8\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0084\u0001\u0010\u0080\u0001\u001a\u0006\b\u0085\u0001\u0010\u0082\u0001\"\u001f\u0010\u0089\u0001\u001a\u00020 8\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0087\u0001\u0010\u0080\u0001\u001a\u0006\b\u0088\u0001\u0010\u0082\u0001\" \u0010\u008f\u0001\u001a\u00030\u008a\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001\"\u0018\u0010\u0091\u0001\u001a\u00030\u008a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u008c\u0001\"\u0018\u0010\u0093\u0001\u001a\u00030\u008a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u008c\u0001\"\u0017\u0010\u0095\u0001\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0080\u0001¨\u0006\u0096\u0001²\u0006\u000e\u0010p\u001a\u00020\f8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lg1/e5;", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "Landroidx/compose/ui/Modifier;", "modifier", "Lg1/e3;", "dateFormatter", "Lg1/z2;", "colors", "Lkotlin/Function0;", "", "title", "headline", "", "showModeToggle", "Landroidx/compose/ui/focus/k;", "focusRequester", "K", "(Lg1/e5;Landroidx/compose/ui/Modifier;Lg1/e3;Lg1/z2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/focus/k;Landroidx/compose/runtime/Composer;II)V", "", "initialSelectedDateMillis", "initialDisplayedMonthMillis", "Lkotlin/ranges/IntRange;", "yearRange", "Lg1/x5;", "initialDisplayMode", "Lg1/wb;", "selectableDates", "S0", "(Ljava/lang/Long;Ljava/lang/Long;Lkotlin/ranges/IntRange;ILg1/wb;Landroidx/compose/runtime/Composer;II)Lg1/e5;", "modeToggleButton", "Lg3/z2;", "headlineTextStyle", "Lu3/h;", "headerMinHeight", "content", "H", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lg1/z2;Lg3/z2;FLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "displayMode", "Lkotlin/Function1;", "onDisplayModeChange", "Z", "(Landroidx/compose/ui/Modifier;ILkotlin/jvm/functions/Function1;Lg1/z2;Landroidx/compose/runtime/Composer;I)V", "selectedDateMillis", "displayedMonthMillis", "Lkotlin/ParameterName;", "name", "dateInMillis", "onDateSelectionChange", "monthInMillis", "onDisplayedMonthChange", "Lh1/s0;", "calendarModel", "k0", "(Ljava/lang/Long;JILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lh1/s0;Lkotlin/ranges/IntRange;Lg1/e3;Lg1/wb;Lg1/z2;Landroidx/compose/ui/focus/k;Landroidx/compose/runtime/Composer;II)V", "M", "(Ljava/lang/Long;JLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lh1/s0;Lkotlin/ranges/IntRange;Lg1/e3;Lg1/wb;Lg1/z2;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/ui/graphics/i0;", "titleContentColor", "headlineContentColor", "minHeight", "U", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;JJFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/foundation/lazy/LazyListState;", "lazyListState", "b0", "(Landroidx/compose/foundation/lazy/LazyListState;Ljava/lang/Long;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lh1/s0;Lkotlin/ranges/IntRange;Lg1/e3;Lg1/wb;Lg1/z2;Landroidx/compose/runtime/Composer;I)V", "U0", "(Landroidx/compose/foundation/lazy/LazyListState;Lkotlin/jvm/functions/Function1;Lh1/s0;Lkotlin/ranges/IntRange;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "t0", "(Lg1/z2;Lh1/s0;Landroidx/compose/runtime/Composer;I)V", "Lh1/w0;", "month", "todayMillis", "startDateMillis", "endDateMillis", "Lg1/xb;", "rangeSelectionInfo", "Ljava/util/Locale;", "Landroidx/compose/material3/CalendarLocale;", "locale", "f0", "(Lh1/w0;Lkotlin/jvm/functions/Function1;JLjava/lang/Long;Ljava/lang/Long;Lg1/xb;Lg1/e3;Lg1/wb;Lg1/z2;Ljava/util/Locale;Landroidx/compose/runtime/Composer;I)V", "", "R0", "(Lkotlin/ranges/IntRange;)I", "rangeSelectionEnabled", "isToday", "isStartDate", "isEndDate", "isInRange", "", "N0", "(ZZZZZLandroidx/compose/runtime/Composer;I)Ljava/lang/String;", "text", "selected", "onClick", "animateChecked", "enabled", "today", "inRange", "description", "W", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function0;ZZZZLjava/lang/String;Lg1/z2;Landroidx/compose/runtime/Composer;I)V", "year", "onYearSelected", "z0", "(Landroidx/compose/ui/Modifier;JLkotlin/jvm/functions/Function1;Lg1/wb;Lh1/s0;Lkotlin/ranges/IntRange;Lg1/z2;Landroidx/compose/runtime/Composer;I)V", "currentYear", "w0", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;ZZLkotlin/jvm/functions/Function0;ZLjava/lang/String;Lg1/z2;Landroidx/compose/runtime/Composer;I)V", "nextAvailable", "previousAvailable", "yearPickerVisible", "yearPickerText", "onNextClicked", "onPreviousClicked", "onYearPickerButtonClicked", "i0", "(Landroidx/compose/ui/Modifier;ZZZLjava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lg1/z2;Landroidx/compose/runtime/Composer;I)V", "expanded", "B0", "(Lkotlin/jvm/functions/Function0;ZLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Lj2/d;", "icon", "contentDescription", "d0", "(Lkotlin/jvm/functions/Function0;Lj2/d;Ljava/lang/String;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/Composer;II)V", "a", "F", "Q0", "()F", "RecommendedSizeForAccessibility", "b", "getMonthYearHeight", "MonthYearHeight", "c", "O0", "DatePickerHorizontalPadding", "Landroidx/compose/foundation/layout/r2;", "d", "Landroidx/compose/foundation/layout/r2;", "P0", "()Landroidx/compose/foundation/layout/r2;", "DatePickerModeTogglePadding", "e", "DatePickerTitlePadding", "f", "DatePickerHeadlinePadding", "g", "YearsVerticalPadding", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 9 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 10 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 11 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 12 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 13 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 14 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 15 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 16 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n+ 17 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,2305:1\n1282#2,6:2306\n1282#2,6:2312\n1282#2,6:2318\n1282#2,6:2324\n1282#2,6:2330\n1282#2,6:2380\n1282#2,6:2386\n1282#2,6:2392\n1282#2,3:2405\n1285#2,3:2409\n1282#2,6:2412\n1282#2,6:2456\n1282#2,6:2462\n1282#2,6:2468\n1282#2,6:2601\n1282#2,6:2607\n1282#2,6:2650\n1282#2,6:2703\n1282#2,6:2781\n1282#2,6:2787\n1282#2,6:2793\n1282#2,6:2811\n1282#2,6:2817\n1282#2,6:2823\n87#3:2336\n84#3,9:2337\n94#3:2376\n87#3:2418\n83#3,10:2419\n87#3:2512\n84#3,9:2513\n94#3:2552\n94#3:2560\n87#3:2561\n85#3,8:2562\n94#3:2600\n87#3:2710\n85#3,8:2711\n94#3:2806\n79#4,6:2346\n86#4,3:2361\n89#4,2:2370\n93#4:2375\n79#4,6:2429\n86#4,3:2444\n89#4,2:2453\n79#4,6:2485\n86#4,3:2500\n89#4,2:2509\n79#4,6:2522\n86#4,3:2537\n89#4,2:2546\n93#4:2551\n93#4:2555\n93#4:2559\n79#4,6:2570\n86#4,3:2585\n89#4,2:2594\n93#4:2599\n79#4,6:2619\n86#4,3:2634\n89#4,2:2643\n79#4,6:2667\n86#4,3:2682\n89#4,2:2691\n93#4:2696\n93#4:2701\n79#4,6:2719\n86#4,3:2734\n89#4,2:2743\n79#4,6:2752\n86#4,3:2767\n89#4,2:2776\n93#4:2801\n93#4:2805\n79#4,6:2835\n86#4,3:2850\n89#4,2:2859\n93#4:2864\n347#5,9:2352\n356#5,3:2372\n347#5,9:2435\n356#5:2455\n347#5,9:2491\n356#5:2511\n347#5,9:2528\n356#5,3:2548\n357#5,2:2553\n357#5,2:2557\n347#5,9:2576\n356#5,3:2596\n347#5,9:2625\n356#5:2645\n347#5,9:2673\n356#5,3:2693\n357#5,2:2699\n347#5,9:2725\n356#5:2745\n347#5,9:2758\n356#5:2778\n357#5,2:2799\n357#5,2:2803\n347#5,9:2841\n356#5,3:2861\n4206#6,6:2364\n4206#6,6:2447\n4206#6,6:2503\n4206#6,6:2540\n4206#6,6:2588\n4206#6,6:2637\n4206#6,6:2685\n4206#6,6:2737\n4206#6,6:2770\n4206#6,6:2853\n75#7:2377\n75#7:2656\n75#7:2657\n75#7:2779\n75#7:2780\n75#7:2866\n1#8:2378\n113#9:2379\n113#9:2870\n113#9:2871\n113#9:2872\n113#9:2873\n113#9:2874\n113#9:2875\n113#9:2876\n607#10:2398\n604#10,6:2399\n605#11:2408\n70#12:2474\n66#12,10:2475\n77#12:2556\n70#12:2658\n68#12,8:2659\n77#12:2697\n99#13,6:2613\n106#13:2702\n99#13,6:2746\n106#13:2802\n99#13,6:2829\n106#13:2865\n34#14,4:2646\n39#14:2698\n68#15:2709\n159#16:2807\n162#16:2808\n171#16:2809\n117#16:2810\n85#17:2867\n117#17,2:2868\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt\n*L\n171#1:2306,6\n190#1:2312,6\n193#1:2318,6\n376#1:2324,6\n1357#1:2330,6\n1460#1:2380,6\n1466#1:2386,6\n1544#1:2392,6\n1556#1:2405,3\n1556#1:2409,3\n1557#1:2412,6\n1569#1:2456,6\n1581#1:2462,6\n1593#1:2468,6\n1715#1:2601,6\n1753#1:2607,6\n1805#1:2650,6\n1848#1:2703,6\n1900#1:2781,6\n1929#1:2787,6\n1935#1:2793,6\n2013#1:2811,6\n2131#1:2817,6\n2149#1:2823,6\n1353#1:2336\n1353#1:2337,9\n1353#1:2376\n1558#1:2418\n1558#1:2419,10\n1598#1:2512\n1598#1:2513,9\n1598#1:2552\n1558#1:2560\n1686#1:2561\n1686#1:2562,8\n1686#1:2600\n1857#1:2710\n1857#1:2711,8\n1857#1:2806\n1353#1:2346,6\n1353#1:2361,3\n1353#1:2370,2\n1353#1:2375\n1558#1:2429,6\n1558#1:2444,3\n1558#1:2453,2\n1597#1:2485,6\n1597#1:2500,3\n1597#1:2509,2\n1598#1:2522,6\n1598#1:2537,3\n1598#1:2546,2\n1598#1:2551\n1597#1:2555\n1558#1:2559\n1686#1:2570,6\n1686#1:2585,3\n1686#1:2594,2\n1686#1:2599\n1796#1:2619,6\n1796#1:2634,3\n1796#1:2643,2\n1803#1:2667,6\n1803#1:2682,3\n1803#1:2691,2\n1803#1:2696\n1796#1:2701\n1857#1:2719,6\n1857#1:2734,3\n1857#1:2743,2\n1864#1:2752,6\n1864#1:2767,3\n1864#1:2776,2\n1864#1:2801\n1857#1:2805\n2193#1:2835,6\n2193#1:2850,3\n2193#1:2859,2\n2193#1:2864\n1353#1:2352,9\n1353#1:2372,3\n1558#1:2435,9\n1558#1:2455\n1597#1:2491,9\n1597#1:2511\n1598#1:2528,9\n1598#1:2548,3\n1597#1:2553,2\n1558#1:2557,2\n1686#1:2576,9\n1686#1:2596,3\n1796#1:2625,9\n1796#1:2645\n1803#1:2673,9\n1803#1:2693,3\n1796#1:2699,2\n1857#1:2725,9\n1857#1:2745\n1864#1:2758,9\n1864#1:2778\n1864#1:2799,2\n1857#1:2803,2\n2193#1:2841,9\n2193#1:2861,3\n1353#1:2364,6\n1558#1:2447,6\n1597#1:2503,6\n1598#1:2540,6\n1686#1:2588,6\n1796#1:2637,6\n1803#1:2685,6\n1857#1:2737,6\n1864#1:2770,6\n2193#1:2853,6\n1447#1:2377\n1815#1:2656\n1816#1:2657\n1887#1:2779\n1888#1:2780\n2253#1:2866\n1447#1:2379\n2293#1:2870\n2294#1:2871\n2295#1:2872\n2296#1:2873\n2298#1:2874\n2299#1:2875\n2301#1:2876\n1556#1:2398\n1556#1:2399,6\n1556#1:2408\n1597#1:2474\n1597#1:2475,10\n1597#1:2556\n1803#1:2658\n1803#1:2659,8\n1803#1:2697\n1796#1:2613,6\n1796#1:2702\n1864#1:2746,6\n1864#1:2802\n2193#1:2829,6\n2193#1:2865\n1802#1:2646,4\n1802#1:2698\n1859#1:2709\n1978#1:2807\n1980#1:2808\n1982#1:2809\n1987#1:2810\n1557#1:2867\n1557#1:2868,2\n*E\n"})
public final class n4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f14107a = u3.h.h(48);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f14108b = u3.h.h(56);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f14109c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final r2 f14110d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final r2 f14111e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final r2 f14112f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f14113g;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$DateEntryContainer$2$1\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,2305:1\n87#2:2306\n84#2,9:2307\n94#2:2383\n79#3,6:2316\n86#3,3:2331\n89#3,2:2340\n79#3,6:2349\n86#3,3:2364\n89#3,2:2373\n93#3:2378\n93#3:2382\n347#4,9:2322\n356#4:2342\n347#4,9:2355\n356#4,3:2375\n357#4,2:2380\n4206#5,6:2334\n4206#5,6:2367\n99#6,6:2343\n106#6:2379\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$DateEntryContainer$2$1\n*L\n1372#1:2306\n1372#1:2307,9\n1372#1:2383\n1372#1:2316,6\n1372#1:2331,3\n1372#1:2340,2\n1379#1:2349,6\n1379#1:2364,3\n1379#1:2373,2\n1379#1:2378\n1372#1:2382\n1372#1:2322,9\n1372#1:2342\n1379#1:2355,9\n1379#1:2375,3\n1372#1:2380,2\n1372#1:2334,6\n1379#1:2367,6\n1379#1:2343,6\n1379#1:2379\n*E\n"})
    static final class a implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f14114a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f14115b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f14116c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z2 f14117d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ TextStyle f14118e;

        /* JADX INFO: renamed from: g1.n4$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$DateEntryContainer$2$1$1$1$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,2305:1\n70#2:2306\n67#2,9:2307\n77#2:2346\n79#3,6:2316\n86#3,3:2331\n89#3,2:2340\n93#3:2345\n347#4,9:2322\n356#4,3:2342\n4206#5,6:2334\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$DateEntryContainer$2$1$1$1$1\n*L\n1386#1:2306\n1386#1:2307,9\n1386#1:2346\n1386#1:2316,6\n1386#1:2331,3\n1386#1:2340,2\n1386#1:2345\n1386#1:2322,9\n1386#1:2342,3\n1386#1:2334,6\n*E\n"})
        static final class C0193a implements Function2<Composer, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ e3 f14119a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function2<Composer, Integer, Unit> f14120b;

            /* JADX WARN: Multi-variable type inference failed */
            C0193a(e3 e3Var, Function2<? super Composer, ? super Integer, Unit> function2) {
                this.f14119a = e3Var;
                this.f14120b = function2;
            }

            public final void a(Composer composer, int i6) {
                if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                    composer.r();
                    return;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-738208900, i6, -1, "androidx.compose.material3.DateEntryContainer.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DatePicker.kt:1385)");
                }
                Modifier modifierC = e3.c(this.f14119a, Modifier.INSTANCE, 1.0f, false, 2, null);
                Function2<Composer, Integer, Unit> function2 = this.f14120b;
                d0 d0VarI = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), false);
                int iA = p008k1.g.a(composer, 0);
                c0 c0VarI = composer.i();
                Modifier modifierE = androidx.compose.ui.c.e(composer, modifierC);
                w2.g.Companion companion = w2.g.INSTANCE;
                Function0<w2.g> function0A = companion.a();
                if (composer.E() == null) {
                    p008k1.g.d();
                }
                composer.n();
                if (composer.getInserting()) {
                    composer.V(function0A);
                } else {
                    composer.j();
                }
                Composer composerA = q3.a(composer);
                q3.b(composerA, d0VarI, companion.e());
                q3.b(composerA, c0VarI, companion.g());
                Function2<w2.g, Integer, Unit> function2B = companion.b();
                if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                }
                q3.b(composerA, modifierE, companion.f());
                androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.f3649a;
                function2.invoke(composer, 0);
                composer.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        a(Function2<? super Composer, ? super Integer, Unit> function2, Function2<? super Composer, ? super Integer, Unit> function3, Function2<? super Composer, ? super Integer, Unit> function4, z2 z2Var, TextStyle textStyle) {
            this.f14114a = function2;
            this.f14115b = function3;
            this.f14116c = function4;
            this.f14117d = z2Var;
            this.f14118e = textStyle;
        }

        public final void a(Composer composer, int i6) {
            androidx.compose.foundation.layout.i.e eVarJ;
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1658370654, i6, -1, "androidx.compose.material3.DateEntryContainer.<anonymous>.<anonymous> (DatePicker.kt:1371)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierH = g3.h(companion, 0.0f, 1, null);
            Function2<Composer, Integer, Unit> function2 = this.f14114a;
            Function2<Composer, Integer, Unit> function3 = this.f14115b;
            Function2<Composer, Integer, Unit> function4 = this.f14116c;
            z2 z2Var = this.f14117d;
            TextStyle textStyle = this.f14118e;
            androidx.compose.foundation.layout.i iVar = androidx.compose.foundation.layout.i.f3440a;
            androidx.compose.foundation.layout.i.m mVarK = iVar.k();
            y1.e.Companion companion2 = y1.e.INSTANCE;
            d0 d0VarA = b0.a(mVarK, companion2.k(), composer, 0);
            int iA = p008k1.g.a(composer, 0);
            c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, modifierH);
            w2.g.Companion companion3 = w2.g.INSTANCE;
            Function0<w2.g> function0A = companion3.a();
            if (composer.E() == null) {
                p008k1.g.d();
            }
            composer.n();
            if (composer.getInserting()) {
                composer.V(function0A);
            } else {
                composer.j();
            }
            Composer composerA = q3.a(composer);
            q3.b(composerA, d0VarA, companion3.e());
            q3.b(composerA, c0VarI, companion3.g());
            Function2<w2.g, Integer, Unit> function2B = companion3.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE, companion3.f());
            f0 f0Var = f0.f3379a;
            if (function2 == null || function3 == null) {
                eVarJ = function2 != null ? iVar.j() : iVar.f();
            } else {
                eVarJ = iVar.h();
            }
            Modifier modifierH2 = g3.h(companion, 0.0f, 1, null);
            d0 d0VarB = b3.b(eVarJ, companion2.i(), composer, 48);
            int iA2 = p008k1.g.a(composer, 0);
            c0 c0VarI2 = composer.i();
            Modifier modifierE2 = androidx.compose.ui.c.e(composer, modifierH2);
            Function0<w2.g> function0A2 = companion3.a();
            if (composer.E() == null) {
                p008k1.g.d();
            }
            composer.n();
            if (composer.getInserting()) {
                composer.V(function0A2);
            } else {
                composer.j();
            }
            Composer composerA2 = q3.a(composer);
            q3.b(composerA2, d0VarB, companion3.e());
            q3.b(composerA2, c0VarI2, companion3.g());
            Function2<w2.g, Integer, Unit> function2B2 = companion3.b();
            if (composerA2.getInserting() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iA2))) {
                composerA2.I(Integer.valueOf(iA2));
                composerA2.e(Integer.valueOf(iA2), function2B2);
            }
            q3.b(composerA2, modifierE2, companion3.f());
            f3 f3Var = f3.f3382a;
            if (function2 != null) {
                composer.v(-516028300);
                af.e(textStyle, s1.v.e(-738208900, true, new C0193a(f3Var, function2), composer, 54), composer, 48);
                composer.t();
            } else {
                composer.v(-515838022);
                composer.t();
            }
            if (function3 == null) {
                composer.v(-515799087);
            } else {
                composer.v(260455984);
                function3.invoke(composer, 0);
            }
            composer.t();
            composer.l();
            if (function4 == null && function2 == null && function3 == null) {
                composer.v(-250277930);
                composer.t();
            } else {
                composer.v(-250360576);
                b6.c(null, 0.0f, z2Var.getDividerColor(), composer, 0, 3);
                composer.t();
            }
            composer.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e5 f14121a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z2 f14122b;

        b(e5 e5Var, z2 z2Var) {
            this.f14121a = e5Var;
            this.f14122b = z2Var;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1655706771, i6, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
            }
            d3.f12943a.g(this.f14121a.g(), o2.l(Modifier.INSTANCE, n4.f14111e), this.f14122b.getTitleContentColor(), composer, 3120, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e5 f14123a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e3 f14124b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z2 f14125c;

        c(e5 e5Var, e3 e3Var, z2 z2Var) {
            this.f14123a = e5Var;
            this.f14124b = e3Var;
            this.f14125c = z2Var;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1439279037, i6, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:180)");
            }
            d3.f12943a.d(this.f14123a.d(), this.f14123a.g(), this.f14124b, o2.l(Modifier.INSTANCE, n4.f14112f), this.f14125c.getHeadlineContentColor(), composer, 199680, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$DatePicker$5\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,2305:1\n1282#2,6:2306\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$DatePicker$5\n*L\n210#1:2306,6\n*E\n"})
    static final class d implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e5 f14126a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z2 f14127b;

        d(e5 e5Var, z2 z2Var) {
            this.f14126a = e5Var;
            this.f14127b = z2Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(e5 e5Var, x5 x5Var) {
            e5Var.f(x5Var.getValue());
            return Unit.INSTANCE;
        }

        public final void b(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1483431603, i6, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:206)");
            }
            Modifier modifierL = o2.l(Modifier.INSTANCE, n4.P0());
            int iG = this.f14126a.g();
            boolean zChanged = composer.changed(this.f14126a);
            final e5 e5Var = this.f14126a;
            Object objO = composer.O();
            if (zChanged || objO == Composer.INSTANCE.a()) {
                objO = new Function1() { // from class: g1.o4
                    public final Object invoke(Object obj) {
                        return n4.d.c(e5Var, (x5) obj);
                    }
                };
                composer.I(objO);
            }
            n4.Z(modifierL, iG, (Function1) objO, this.f14127b, composer, 6);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$DatePicker$6\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,2305:1\n1282#2,6:2306\n1282#2,6:2312\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$DatePicker$6\n*L\n225#1:2306,6\n226#1:2312,6\n*E\n"})
    static final class e implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e5 f14128a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ s0 f14129b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ e3 f14130c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z2 f14131d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.focus.k f14132e;

        e(e5 e5Var, s0 s0Var, e3 e3Var, z2 z2Var, androidx.compose.ui.focus.k kVar) {
            this.f14128a = e5Var;
            this.f14129b = s0Var;
            this.f14130c = e3Var;
            this.f14131d = z2Var;
            this.f14132e = kVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(e5 e5Var, Long l6) {
            e5Var.a(l6);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit e(e5 e5Var, long j6) {
            e5Var.b(j6);
            return Unit.INSTANCE;
        }

        public final void c(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1346903698, i6, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:220)");
            }
            Long lD = this.f14128a.d();
            long jH = this.f14128a.h();
            int iG = this.f14128a.g();
            boolean zChanged = composer.changed(this.f14128a);
            final e5 e5Var = this.f14128a;
            Object objO = composer.O();
            if (zChanged || objO == Composer.INSTANCE.a()) {
                objO = new Function1() { // from class: g1.p4
                    public final Object invoke(Object obj) {
                        return n4.e.d(e5Var, (Long) obj);
                    }
                };
                composer.I(objO);
            }
            Function1 function1 = (Function1) objO;
            boolean zChanged2 = composer.changed(this.f14128a);
            final e5 e5Var2 = this.f14128a;
            Object objO2 = composer.O();
            if (zChanged2 || objO2 == Composer.INSTANCE.a()) {
                objO2 = new Function1() { // from class: g1.q4
                    public final Object invoke(Object obj) {
                        return n4.e.e(e5Var2, ((Long) obj).longValue());
                    }
                };
                composer.I(objO2);
            }
            n4.k0(lD, jH, iG, function1, (Function1) objO2, this.f14129b, this.f14128a.e(), this.f14130c, this.f14128a.c(), this.f14131d, this.f14132e, composer, 0, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            c((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.DatePickerKt$DatePickerContent$1$1", f = "DatePicker.kt", i = {}, l = {1552}, m = "invokeSuspend", n = {}, s = {})
    static final class f extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f14133j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ LazyListState f14134k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ int f14135l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(LazyListState lazyListState, int i6, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f14134k = lazyListState;
            this.f14135l = i6;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f14134k, this.f14135l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f14133j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                if (!this.f14134k.isScrollInProgress()) {
                    int firstVisibleItemIndex = this.f14134k.getFirstVisibleItemIndex();
                    int i7 = this.f14135l;
                    if (firstVisibleItemIndex != i7) {
                        LazyListState lazyListState = this.f14134k;
                        this.f14133j = 1;
                        if (LazyListState.scrollToItem$default(lazyListState, i7, 0, this, 2, null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.DatePickerKt$DatePickerContent$2$1$1$1", f = "DatePicker.kt", i = {}, l = {1572}, m = "invokeSuspend", n = {}, s = {})
    static final class g extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f14136j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ LazyListState f14137k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(LazyListState lazyListState, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f14137k = lazyListState;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f14137k, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f14136j;
            try {
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    LazyListState lazyListState = this.f14137k;
                    int firstVisibleItemIndex = lazyListState.getFirstVisibleItemIndex() + 1;
                    this.f14136j = 1;
                    if (LazyListState.animateScrollToItem$default(lazyListState, firstVisibleItemIndex, 0, this, 2, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            } catch (IllegalArgumentException unused) {
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.DatePickerKt$DatePickerContent$2$2$1$1", f = "DatePicker.kt", i = {}, l = {1584}, m = "invokeSuspend", n = {}, s = {})
    static final class h extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f14138j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ LazyListState f14139k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(LazyListState lazyListState, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f14139k = lazyListState;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.f14139k, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f14138j;
            try {
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    LazyListState lazyListState = this.f14139k;
                    int firstVisibleItemIndex = lazyListState.getFirstVisibleItemIndex() - 1;
                    this.f14138j = 1;
                    if (LazyListState.animateScrollToItem$default(lazyListState, firstVisibleItemIndex, 0, this, 2, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            } catch (IllegalArgumentException unused) {
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$DatePickerContent$2$4$2\n+ 2 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,2305:1\n93#2:2306\n1282#3,6:2307\n1282#3,6:2352\n87#4:2313\n84#4,9:2314\n94#4:2361\n79#5,6:2323\n86#5,3:2338\n89#5,2:2347\n93#5:2360\n347#6,9:2329\n356#6:2349\n357#6,2:2358\n4206#7,6:2341\n68#8:2350\n52#8:2351\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$DatePickerContent$2$4$2\n*L\n1633#1:2306\n1634#1:2307,6\n1646#1:2352,6\n1634#1:2313\n1634#1:2314,9\n1634#1:2361\n1634#1:2323,6\n1634#1:2338,3\n1634#1:2347,2\n1634#1:2360\n1634#1:2329,9\n1634#1:2349\n1634#1:2358,2\n1634#1:2341,6\n1641#1:2350\n1641#1:2351\n*E\n"})
    static final class i implements Function3<p010y.e, Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f14140a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o1<Boolean> f14141b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p0 f14142c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ LazyListState f14143d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ IntRange f14144e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ CalendarMonth f14145f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ wb f14146g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ s0 f14147h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ z2 f14148i;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material3.DatePickerKt$DatePickerContent$2$4$2$2$1$1$1", f = "DatePicker.kt", i = {}, l = {1653}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f14149j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ LazyListState f14150k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ int f14151l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            final /* synthetic */ IntRange f14152m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            final /* synthetic */ CalendarMonth f14153n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(LazyListState lazyListState, int i6, IntRange intRange, CalendarMonth calendarMonth, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f14150k = lazyListState;
                this.f14151l = i6;
                this.f14152m = intRange;
                this.f14153n = calendarMonth;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f14150k, this.f14151l, this.f14152m, this.f14153n, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f14149j;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    LazyListState lazyListState = this.f14150k;
                    int first = (((this.f14151l - this.f14152m.getFirst()) * 12) + this.f14153n.getMonth()) - 1;
                    this.f14149j = 1;
                    if (LazyListState.scrollToItem$default(lazyListState, first, 0, this, 2, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        i(long j6, o1<Boolean> o1Var, p0 p0Var, LazyListState lazyListState, IntRange intRange, CalendarMonth calendarMonth, wb wbVar, s0 s0Var, z2 z2Var) {
            this.f14140a = j6;
            this.f14141b = o1Var;
            this.f14142c = p0Var;
            this.f14143d = lazyListState;
            this.f14144e = intRange;
            this.f14145f = calendarMonth;
            this.f14146g = wbVar;
            this.f14147h = s0Var;
            this.f14148i = z2Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(String str, p004d3.f0 f0Var) {
            p004d3.d0.k0(f0Var, str);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit e(p0 p0Var, o1 o1Var, LazyListState lazyListState, IntRange intRange, CalendarMonth calendarMonth, int i6) {
            n4.P(o1Var, !n4.O(o1Var));
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new a(lazyListState, i6, intRange, calendarMonth, null), 3, (Object) null);
            return Unit.INSTANCE;
        }

        public final void c(p010y.e eVar, Composer composer, int i6) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1193716082, i6, -1, "androidx.compose.material3.DatePickerContent.<anonymous>.<anonymous>.<anonymous> (DatePicker.kt:1632)");
            }
            a2.Companion companion = a2.INSTANCE;
            final String strB = b2.b(a2.a(ra.f14712z), composer, 0);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            boolean zChanged = composer.changed(strB);
            Object objO = composer.O();
            if (zChanged || objO == Composer.INSTANCE.a()) {
                objO = new Function1() { // from class: g1.r4
                    public final Object invoke(Object obj) {
                        return n4.i.d(strB, (p004d3.f0) obj);
                    }
                };
                composer.I(objO);
            }
            Modifier modifierF = p004d3.u.f(companion2, false, (Function1) objO, 1, null);
            long j6 = this.f14140a;
            final o1<Boolean> o1Var = this.f14141b;
            final p0 p0Var = this.f14142c;
            final LazyListState lazyListState = this.f14143d;
            final IntRange intRange = this.f14144e;
            final CalendarMonth calendarMonth = this.f14145f;
            wb wbVar = this.f14146g;
            s0 s0Var = this.f14147h;
            z2 z2Var = this.f14148i;
            d0 d0VarA = b0.a(androidx.compose.foundation.layout.i.f3440a.k(), y1.e.INSTANCE.k(), composer, 0);
            int iA = p008k1.g.a(composer, 0);
            c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, modifierF);
            w2.g.Companion companion3 = w2.g.INSTANCE;
            Function0<w2.g> function0A = companion3.a();
            if (composer.E() == null) {
                p008k1.g.d();
            }
            composer.n();
            if (composer.getInserting()) {
                composer.V(function0A);
            } else {
                composer.j();
            }
            Composer composerA = q3.a(composer);
            q3.b(composerA, d0VarA, companion3.e());
            q3.b(composerA, c0VarI, companion3.g());
            Function2<w2.g, Integer, Unit> function2B = companion3.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE, companion3.f());
            f0 f0Var = f0.f3379a;
            Modifier modifierP = o2.p(g3.l(companion2, u3.h.h(u3.h.h(n4.Q0() * 7) - y5.f15450a.b())), n4.O0(), 0.0f, 2, null);
            boolean zChanged2 = composer.changed(o1Var) | composer.R(p0Var) | composer.changed(lazyListState) | composer.R(intRange) | composer.changed(calendarMonth);
            Object objO2 = composer.O();
            if (zChanged2 || objO2 == Composer.INSTANCE.a()) {
                Object obj = new Function1() { // from class: g1.s4
                    public final Object invoke(Object obj2) {
                        return n4.i.e(p0Var, o1Var, lazyListState, intRange, calendarMonth, ((Integer) obj2).intValue());
                    }
                };
                composer.I(obj);
                objO2 = obj;
            }
            n4.z0(modifierP, j6, (Function1) objO2, wbVar, s0Var, intRange, z2Var, composer, 6);
            b6.c(null, 0.0f, z2Var.getDividerColor(), composer, 0, 3);
            composer.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            c((p010y.e) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$DatePickerHeader$1$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,2305:1\n70#2:2306\n66#2,10:2307\n77#2:2347\n79#3,6:2317\n86#3,3:2332\n89#3,2:2341\n93#3:2346\n347#4,9:2323\n356#4,3:2343\n4206#5,6:2335\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$DatePickerHeader$1$1\n*L\n1693#1:2306\n1693#1:2307,10\n1693#1:2347\n1693#1:2317,6\n1693#1:2332,3\n1693#1:2341,2\n1693#1:2346\n1693#1:2323,9\n1693#1:2343,3\n1693#1:2335,6\n*E\n"})
    static final class j implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f14154a;

        /* JADX WARN: Multi-variable type inference failed */
        j(Function2<? super Composer, ? super Integer, Unit> function2) {
            this.f14154a = function2;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1344395458, i6, -1, "androidx.compose.material3.DatePickerHeader.<anonymous>.<anonymous> (DatePicker.kt:1692)");
            }
            y1.e eVarD = y1.e.INSTANCE.d();
            Function2<Composer, Integer, Unit> function2 = this.f14154a;
            Modifier.Companion companion = Modifier.INSTANCE;
            d0 d0VarI = androidx.compose.foundation.layout.p.i(eVarD, false);
            int iA = p008k1.g.a(composer, 0);
            c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, companion);
            w2.g.Companion companion2 = w2.g.INSTANCE;
            Function0<w2.g> function0A = companion2.a();
            if (composer.E() == null) {
                p008k1.g.d();
            }
            composer.n();
            if (composer.getInserting()) {
                composer.V(function0A);
            } else {
                composer.j();
            }
            Composer composerA = q3.a(composer);
            q3.b(composerA, d0VarI, companion2.e());
            q3.b(composerA, c0VarI, companion2.g());
            Function2<w2.g, Integer, Unit> function2B = companion2.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE, companion2.f());
            androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.f3649a;
            function2.invoke(composer, 0);
            composer.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$Day$2\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,2305:1\n70#2:2306\n68#2,8:2307\n77#2:2351\n79#3,6:2315\n86#3,3:2330\n89#3,2:2339\n93#3:2350\n347#4,9:2321\n356#4:2341\n357#4,2:2348\n4206#5,6:2333\n1282#6,6:2342\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$Day$2\n*L\n2033#1:2306\n2033#1:2307,8\n2033#1:2351\n2033#1:2315,6\n2033#1:2330,3\n2033#1:2339,2\n2033#1:2350\n2033#1:2321,9\n2033#1:2341\n2033#1:2348,2\n2033#1:2333,6\n2044#1:2342,6\n*E\n"})
    static final class k implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f14155a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z2 f14156b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f14157c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f14158d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f14159e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f14160f;

        k(String str, z2 z2Var, boolean z6, boolean z7, boolean z8, boolean z9) {
            this.f14155a = str;
            this.f14156b = z2Var;
            this.f14157c = z6;
            this.f14158d = z7;
            this.f14159e = z8;
            this.f14160f = z9;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(p004d3.f0 f0Var) {
            return Unit.INSTANCE;
        }

        public final void b(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1126347158, i6, -1, "androidx.compose.material3.Day.<anonymous> (DatePicker.kt:2032)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            j1.o oVar = j1.o.f17976a;
            Modifier modifierN = g3.n(companion, oVar.e(), oVar.c());
            y1.e eVarE = y1.e.INSTANCE.e();
            String str = this.f14155a;
            z2 z2Var = this.f14156b;
            boolean z6 = this.f14157c;
            boolean z7 = this.f14158d;
            boolean z8 = this.f14159e;
            boolean z9 = this.f14160f;
            d0 d0VarI = androidx.compose.foundation.layout.p.i(eVarE, false);
            int iA = p008k1.g.a(composer, 0);
            c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, modifierN);
            w2.g.Companion companion2 = w2.g.INSTANCE;
            Function0<w2.g> function0A = companion2.a();
            if (composer.E() == null) {
                p008k1.g.d();
            }
            composer.n();
            if (composer.getInserting()) {
                composer.V(function0A);
            } else {
                composer.j();
            }
            Composer composerA = q3.a(composer);
            q3.b(composerA, d0VarI, companion2.e());
            q3.b(composerA, c0VarI, companion2.g());
            Function2<w2.g, Integer, Unit> function2B = companion2.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE, companion2.f());
            androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.f3649a;
            Object objO = composer.O();
            if (objO == Composer.INSTANCE.a()) {
                objO = new Function1() { // from class: g1.t4
                    public final Object invoke(Object obj) {
                        return n4.k.c((p004d3.f0) obj);
                    }
                };
                composer.I(objO);
            }
            af.g(str, p004d3.u.c(companion, (Function1) objO), z2Var.e(z6, z7, z8, z9, composer, 0).getValue().getValue(), null, 0L, null, null, null, 0L, null, r3.j.h(r3.j.INSTANCE.a()), 0L, 0, false, 0, 0, null, null, composer, 0, 0, 261112);
            composer.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$DisplayModeToggleButton$1\n+ 2 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,2305:1\n153#2:2306\n150#2:2313\n1282#3,6:2307\n1282#3,6:2314\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$DisplayModeToggleButton$1\n*L\n1414#1:2306\n1421#1:2313\n1411#1:2307,6\n1418#1:2314,6\n*E\n"})
    static final class l implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f14161a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<x5, Unit> f14162b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Modifier f14163c;

        /* JADX WARN: Multi-variable type inference failed */
        l(int i6, Function1<? super x5, Unit> function1, Modifier modifier) {
            this.f14161a = i6;
            this.f14162b = function1;
            this.f14163c = modifier;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(Function1 function1) {
            function1.invoke(x5.c(x5.INSTANCE.a()));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit e(Function1 function1) {
            function1.invoke(x5.c(x5.INSTANCE.b()));
            return Unit.INSTANCE;
        }

        public final void c(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1734512197, i6, -1, "androidx.compose.material3.DisplayModeToggleButton.<anonymous> (DatePicker.kt:1408)");
            }
            if (x5.f(this.f14161a, x5.INSTANCE.b())) {
                composer.v(-101264927);
                j2.d dVarD = m1.f16244a.d();
                a2.Companion companion = a2.INSTANCE;
                String strB = b2.b(a2.a(ra.f14706t), composer, 0);
                boolean zChanged = composer.changed(this.f14162b);
                final Function1<x5, Unit> function1 = this.f14162b;
                Object objO = composer.O();
                if (zChanged || objO == Composer.INSTANCE.a()) {
                    objO = new Function0() { // from class: g1.u4
                        public final Object invoke() {
                            return n4.l.d(function1);
                        }
                    };
                    composer.I(objO);
                }
                n4.d0((Function0) objO, dVarD, strB, this.f14163c, false, composer, 0, 16);
                composer.t();
            } else {
                composer.v(-100967048);
                j2.d dVarC = m1.f16244a.c();
                a2.Companion companion2 = a2.INSTANCE;
                String strB2 = b2.b(a2.a(ra.f14704r), composer, 0);
                boolean zChanged2 = composer.changed(this.f14162b);
                final Function1<x5, Unit> function2 = this.f14162b;
                Object objO2 = composer.O();
                if (zChanged2 || objO2 == Composer.INSTANCE.a()) {
                    objO2 = new Function0() { // from class: g1.v4
                        public final Object invoke() {
                            return n4.l.e(function2);
                        }
                    };
                    composer.I(objO2);
                }
                n4.d0((Function0) objO2, dVarC, strB2, this.f14163c, false, composer, 0, 16);
                composer.t();
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            c((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$HorizontalMonthsList$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,2305:1\n1282#2,6:2306\n1282#2,6:2312\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$HorizontalMonthsList$1\n*L\n1727#1:2306,6\n1732#1:2312,6\n*E\n"})
    static final class m implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ LazyListState f14164a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ IntRange f14165b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ s0 f14166c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ CalendarMonth f14167d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function1<Long, Unit> f14168e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ CalendarDate f14169f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Long f14170g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ e3 f14171h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ wb f14172i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ z2 f14173j;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$HorizontalMonthsList$1$2$1$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,2305:1\n70#2:2306\n67#2,9:2307\n77#2:2346\n79#3,6:2316\n86#3,3:2331\n89#3,2:2340\n93#3:2345\n347#4,9:2322\n356#4,3:2342\n4206#5,6:2334\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$HorizontalMonthsList$1$2$1$1\n*L\n1735#1:2306\n1735#1:2307,9\n1735#1:2346\n1735#1:2316,6\n1735#1:2331,3\n1735#1:2340,2\n1735#1:2345\n1735#1:2322,9\n1735#1:2342,3\n1735#1:2334,6\n*E\n"})
        static final class a implements Function4<h0.h, Integer, Composer, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ s0 f14174a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ CalendarMonth f14175b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Function1<Long, Unit> f14176c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ CalendarDate f14177d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ Long f14178e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ e3 f14179f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ wb f14180g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ z2 f14181h;

            /* JADX WARN: Multi-variable type inference failed */
            a(s0 s0Var, CalendarMonth calendarMonth, Function1<? super Long, Unit> function1, CalendarDate calendarDate, Long l6, e3 e3Var, wb wbVar, z2 z2Var) {
                this.f14174a = s0Var;
                this.f14175b = calendarMonth;
                this.f14176c = function1;
                this.f14177d = calendarDate;
                this.f14178e = l6;
                this.f14179f = e3Var;
                this.f14180g = wbVar;
                this.f14181h = z2Var;
            }

            public final void a(h0.h hVar, int i6, Composer composer, int i7) {
                int i8;
                if ((i7 & 6) == 0) {
                    i8 = i7 | (composer.changed(hVar) ? 4 : 2);
                } else {
                    i8 = i7;
                }
                if ((i7 & 48) == 0) {
                    i8 |= composer.z(i6) ? 32 : 16;
                }
                if (!composer.g((i8 & 147) != 146, i8 & 1)) {
                    composer.r();
                    return;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(72599078, i8, -1, "androidx.compose.material3.HorizontalMonthsList.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DatePicker.kt:1733)");
                }
                CalendarMonth calendarMonthM = this.f14174a.m(this.f14175b, i6);
                Modifier modifierA = h0.h.a(hVar, Modifier.INSTANCE, 0.0f, 1, null);
                Function1<Long, Unit> function1 = this.f14176c;
                CalendarDate calendarDate = this.f14177d;
                Long l6 = this.f14178e;
                e3 e3Var = this.f14179f;
                wb wbVar = this.f14180g;
                z2 z2Var = this.f14181h;
                s0 s0Var = this.f14174a;
                d0 d0VarI = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), false);
                int iA = p008k1.g.a(composer, 0);
                c0 c0VarI = composer.i();
                Modifier modifierE = androidx.compose.ui.c.e(composer, modifierA);
                w2.g.Companion companion = w2.g.INSTANCE;
                Function0<w2.g> function0A = companion.a();
                if (composer.E() == null) {
                    p008k1.g.d();
                }
                composer.n();
                if (composer.getInserting()) {
                    composer.V(function0A);
                } else {
                    composer.j();
                }
                Composer composerA = q3.a(composer);
                q3.b(composerA, d0VarI, companion.e());
                q3.b(composerA, c0VarI, companion.g());
                Function2<w2.g, Integer, Unit> function2B = companion.b();
                if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                }
                q3.b(composerA, modifierE, companion.f());
                androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.f3649a;
                n4.f0(calendarMonthM, function1, calendarDate.getUtcTimeMillis(), l6, null, null, e3Var, wbVar, z2Var, s0Var.getLocale(), composer, 221184);
                composer.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                a((h0.h) obj, ((Number) obj2).intValue(), (Composer) obj3, ((Number) obj4).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        m(LazyListState lazyListState, IntRange intRange, s0 s0Var, CalendarMonth calendarMonth, Function1<? super Long, Unit> function1, CalendarDate calendarDate, Long l6, e3 e3Var, wb wbVar, z2 z2Var) {
            this.f14164a = lazyListState;
            this.f14165b = intRange;
            this.f14166c = s0Var;
            this.f14167d = calendarMonth;
            this.f14168e = function1;
            this.f14169f = calendarDate;
            this.f14170g = l6;
            this.f14171h = e3Var;
            this.f14172i = wbVar;
            this.f14173j = z2Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit f(p004d3.f0 f0Var) {
            p004d3.d0.h0(f0Var, new ScrollAxisRange(new Function0() { // from class: g1.y4
                public final Object invoke() {
                    return Float.valueOf(n4.m.g());
                }
            }, new Function0() { // from class: g1.z4
                public final Object invoke() {
                    return Float.valueOf(n4.m.h());
                }
            }, false, 4, null));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final float g() {
            return 0.0f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final float h() {
            return 0.0f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit i(IntRange intRange, s0 s0Var, CalendarMonth calendarMonth, Function1 function1, CalendarDate calendarDate, Long l6, e3 e3Var, wb wbVar, z2 z2Var, LazyListScope lazyListScope) {
            LazyListScope.items$default(lazyListScope, n4.R0(intRange), null, null, s1.v.c(72599078, true, new a(s0Var, calendarMonth, function1, calendarDate, l6, e3Var, wbVar, z2Var)), 6, null);
            return Unit.INSTANCE;
        }

        public final void e(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1504086906, i6, -1, "androidx.compose.material3.HorizontalMonthsList.<anonymous> (DatePicker.kt:1721)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Object objO = composer.O();
            Composer.Companion companion2 = Composer.INSTANCE;
            if (objO == companion2.a()) {
                objO = new Function1() { // from class: g1.w4
                    public final Object invoke(Object obj) {
                        return n4.m.f((p004d3.f0) obj);
                    }
                };
                composer.I(objO);
            }
            Modifier modifierF = p004d3.u.f(companion, false, (Function1) objO, 1, null);
            LazyListState lazyListState = this.f14164a;
            w0 w0VarP = d3.f12943a.p(lazyListState, null, composer, 384, 2);
            boolean zR = composer.R(this.f14165b) | composer.R(this.f14166c) | composer.changed(this.f14167d) | composer.changed(this.f14168e) | composer.changed(this.f14169f) | composer.changed(this.f14170g) | composer.R(this.f14171h) | composer.changed(this.f14172i) | composer.changed(this.f14173j);
            final IntRange intRange = this.f14165b;
            final s0 s0Var = this.f14166c;
            final CalendarMonth calendarMonth = this.f14167d;
            final Function1<Long, Unit> function1 = this.f14168e;
            final CalendarDate calendarDate = this.f14169f;
            final Long l6 = this.f14170g;
            final e3 e3Var = this.f14171h;
            final wb wbVar = this.f14172i;
            final z2 z2Var = this.f14173j;
            Object objO2 = composer.O();
            if (zR || objO2 == companion2.a()) {
                objO2 = new Function1() { // from class: g1.x4
                    public final Object invoke(Object obj) {
                        return n4.m.i(intRange, s0Var, calendarMonth, function1, calendarDate, l6, e3Var, wbVar, z2Var, (LazyListScope) obj);
                    }
                };
                composer.I(objO2);
            }
            LazyDslKt.LazyRow(modifierF, lazyListState, null, false, null, null, w0VarP, false, null, (Function1) objO2, composer, 0, 444);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            e((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.DatePickerKt$HorizontalMonthsList$2$1", f = "DatePicker.kt", i = {}, l = {1754}, m = "invokeSuspend", n = {}, s = {})
    static final class n extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f14182j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ LazyListState f14183k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Function1<Long, Unit> f14184l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ s0 f14185m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ IntRange f14186n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        n(LazyListState lazyListState, Function1<? super Long, Unit> function1, s0 s0Var, IntRange intRange, Continuation<? super n> continuation) {
            super(2, continuation);
            this.f14183k = lazyListState;
            this.f14184l = function1;
            this.f14185m = s0Var;
            this.f14186n = intRange;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new n(this.f14183k, this.f14184l, this.f14185m, this.f14186n, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f14182j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                LazyListState lazyListState = this.f14183k;
                Function1<Long, Unit> function1 = this.f14184l;
                s0 s0Var = this.f14185m;
                IntRange intRange = this.f14186n;
                this.f14182j = 1;
                if (n4.U0(lazyListState, function1, s0Var, intRange, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class o implements Function3<mh, Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f14187a;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a implements Function2<Composer, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f14188a;

            a(String str) {
                this.f14188a = str;
            }

            public final void a(Composer composer, int i6) {
                if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                    composer.r();
                    return;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1905952188, i6, -1, "androidx.compose.material3.IconButtonWithTooltip.<anonymous>.<anonymous> (DatePicker.kt:2283)");
                }
                af.g(this.f14188a, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        o(String str) {
            this.f14187a = str;
        }

        public final void a(mh mhVar, Composer composer, int i6) {
            int i7;
            if ((i6 & 6) == 0) {
                i7 = i6 | ((i6 & 8) == 0 ? composer.changed(mhVar) : composer.R(mhVar) ? 4 : 2);
            } else {
                i7 = i6;
            }
            if (!composer.g((i7 & 19) != 18, i7 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-456272562, i7, -1, "androidx.compose.material3.IconButtonWithTooltip.<anonymous> (DatePicker.kt:2283)");
            }
            jh.g(mhVar, null, null, 0.0f, null, 0L, 0L, 0.0f, 0.0f, s1.v.e(1905952188, true, new a(this.f14187a), composer, 54), composer, (i7 & 14) | 805306368, 255);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((mh) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class p implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f14189a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Modifier f14190b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f14191c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ j2.d f14192d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f14193e;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a implements Function2<Composer, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ j2.d f14194a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f14195b;

            a(j2.d dVar, String str) {
                this.f14194a = dVar;
                this.f14195b = str;
            }

            public final void a(Composer composer, int i6) {
                if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                    composer.r();
                    return;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1301085432, i6, -1, "androidx.compose.material3.IconButtonWithTooltip.<anonymous>.<anonymous> (DatePicker.kt:2287)");
                }
                k7.e(this.f14194a, this.f14195b, null, 0L, composer, 0, 12);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        p(Function0<Unit> function0, Modifier modifier, boolean z6, j2.d dVar, String str) {
            this.f14189a = function0;
            this.f14190b = modifier;
            this.f14191c = z6;
            this.f14192d = dVar;
            this.f14193e = str;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1124908186, i6, -1, "androidx.compose.material3.IconButtonWithTooltip.<anonymous> (DatePicker.kt:2286)");
            }
            C0336g7.c(this.f14189a, this.f14190b, this.f14191c, null, null, null, s1.v.e(-1301085432, true, new a(this.f14192d, this.f14193e), composer, 54), composer, 1572864, 56);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$MonthsNavigation$1$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,2305:1\n1282#2,6:2306\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$MonthsNavigation$1$1\n*L\n2208#1:2306,6\n*E\n"})
    static final class q implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f14196a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z2 f14197b;

        q(String str, z2 z2Var) {
            this.f14196a = str;
            this.f14197b = z2Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(String str, p004d3.f0 f0Var) {
            p004d3.d0.j0(f0Var, p004d3.g.INSTANCE.b());
            p004d3.d0.d0(f0Var, str);
            return Unit.INSTANCE;
        }

        public final void b(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(619076006, i6, -1, "androidx.compose.material3.MonthsNavigation.<anonymous>.<anonymous> (DatePicker.kt:2204)");
            }
            String str = this.f14196a;
            Modifier.Companion companion = Modifier.INSTANCE;
            boolean zChanged = composer.changed(str);
            final String str2 = this.f14196a;
            Object objO = composer.O();
            if (zChanged || objO == Composer.INSTANCE.a()) {
                objO = new Function1() { // from class: g1.a5
                    public final Object invoke(Object obj) {
                        return n4.q.c(str2, (p004d3.f0) obj);
                    }
                };
                composer.I(objO);
            }
            af.g(str, p004d3.u.f(companion, false, (Function1) objO, 1, null), this.f14197b.getNavigationContentColor(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262136);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$MonthsNavigation$1$2\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n*L\n1#1,2305:1\n99#2:2306\n95#2,10:2307\n106#2:2349\n79#3,6:2317\n86#3,3:2332\n89#3,2:2341\n93#3:2348\n347#4,9:2323\n356#4:2343\n357#4,2:2346\n4206#5,6:2335\n105#6:2344\n102#6:2345\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$MonthsNavigation$1$2\n*L\n2221#1:2306\n2221#1:2307,10\n2221#1:2349\n2221#1:2317,6\n2221#1:2332,3\n2221#1:2341,2\n2221#1:2348\n2221#1:2323,9\n2221#1:2343\n2221#1:2346,2\n2221#1:2335,6\n2226#1:2344\n2233#1:2345\n*E\n"})
    static final class r implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f14198a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f14199b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f14200c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f14201d;

        r(Function0<Unit> function0, boolean z6, Function0<Unit> function1, boolean z7) {
            this.f14198a = function0;
            this.f14199b = z6;
            this.f14200c = function1;
            this.f14201d = z7;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-128317193, i6, -1, "androidx.compose.material3.MonthsNavigation.<anonymous>.<anonymous> (DatePicker.kt:2220)");
            }
            Function0<Unit> function0 = this.f14198a;
            boolean z6 = this.f14199b;
            Function0<Unit> function1 = this.f14200c;
            boolean z7 = this.f14201d;
            Modifier.Companion companion = Modifier.INSTANCE;
            d0 d0VarB = b3.b(androidx.compose.foundation.layout.i.f3440a.j(), y1.e.INSTANCE.l(), composer, 0);
            int iA = p008k1.g.a(composer, 0);
            c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, companion);
            w2.g.Companion companion2 = w2.g.INSTANCE;
            Function0<w2.g> function0A = companion2.a();
            if (composer.E() == null) {
                p008k1.g.d();
            }
            composer.n();
            if (composer.getInserting()) {
                composer.V(function0A);
            } else {
                composer.j();
            }
            Composer composerA = q3.a(composer);
            q3.b(composerA, d0VarB, companion2.e());
            q3.b(composerA, c0VarI, companion2.g());
            Function2<w2.g, Integer, Unit> function2B = companion2.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE, companion2.f());
            f3 f3Var = f3.f3382a;
            l1 l1Var = l1.f16226a;
            j2.d dVarA = l1Var.a();
            a2.Companion companion3 = a2.INSTANCE;
            n4.d0(function0, dVarA, b2.b(a2.a(ra.f14708v), composer, 0), null, z6, composer, 0, 8);
            n4.d0(function1, l1Var.b(), b2.b(a2.a(ra.f14707u), composer, 0), null, z7, composer, 0, 8);
            composer.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class s implements Function4<p010y.b, x5, Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Long f14202a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f14203b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function1<Long, Unit> f14204c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function1<Long, Unit> f14205d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ s0 f14206e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ IntRange f14207f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ e3 f14208g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ wb f14209h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ z2 f14210i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.focus.k f14211j;

        /* JADX WARN: Multi-variable type inference failed */
        s(Long l6, long j6, Function1<? super Long, Unit> function1, Function1<? super Long, Unit> function2, s0 s0Var, IntRange intRange, e3 e3Var, wb wbVar, z2 z2Var, androidx.compose.ui.focus.k kVar) {
            this.f14202a = l6;
            this.f14203b = j6;
            this.f14204c = function1;
            this.f14205d = function2;
            this.f14206e = s0Var;
            this.f14207f = intRange;
            this.f14208g = e3Var;
            this.f14209h = wbVar;
            this.f14210i = z2Var;
            this.f14211j = kVar;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void a(p010y.b bVar, int i6, Composer composer, int i7) throws NoWhenBranchMatchedException {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1838500091, i7, -1, "androidx.compose.material3.SwitchableDateEntryContent.<anonymous> (DatePicker.kt:1498)");
            }
            x5.Companion companion = x5.INSTANCE;
            if (x5.f(i6, companion.b())) {
                composer.v(1567031954);
                n4.M(this.f14202a, this.f14203b, this.f14204c, this.f14205d, this.f14206e, this.f14207f, this.f14208g, this.f14209h, this.f14210i, composer, 0);
                composer.t();
            } else if (x5.f(i6, companion.a())) {
                composer.v(1567050592);
                v2.g(this.f14202a, this.f14204c, this.f14206e, this.f14207f, this.f14208g, this.f14209h, this.f14210i, this.f14211j, composer, 0);
                composer.t();
            } else {
                composer.v(1334373351);
                composer.t();
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) throws NoWhenBranchMatchedException {
            a((p010y.b) obj, ((x5) obj2).getValue(), (Composer) obj3, ((Number) obj4).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$Year$2\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,2305:1\n70#2:2306\n68#2,8:2307\n77#2:2351\n79#3,6:2315\n86#3,3:2330\n89#3,2:2339\n93#3:2350\n347#4,9:2321\n356#4:2341\n357#4,2:2348\n4206#5,6:2333\n1282#6,6:2342\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$Year$2\n*L\n2158#1:2306\n2158#1:2307,8\n2158#1:2351\n2158#1:2315,6\n2158#1:2330,3\n2158#1:2339,2\n2158#1:2350\n2158#1:2321,9\n2158#1:2341\n2158#1:2348,2\n2158#1:2333,6\n2162#1:2342,6\n*E\n"})
    static final class t implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f14212a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z2 f14213b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f14214c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f14215d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f14216e;

        t(String str, z2 z2Var, boolean z6, boolean z7, boolean z8) {
            this.f14212a = str;
            this.f14213b = z2Var;
            this.f14214c = z6;
            this.f14215d = z7;
            this.f14216e = z8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(p004d3.f0 f0Var) {
            return Unit.INSTANCE;
        }

        public final void b(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-564400443, i6, -1, "androidx.compose.material3.Year.<anonymous> (DatePicker.kt:2157)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierH = g3.h(companion, 0.0f, 1, null);
            y1.e eVarE = y1.e.INSTANCE.e();
            String str = this.f14212a;
            z2 z2Var = this.f14213b;
            boolean z6 = this.f14214c;
            boolean z7 = this.f14215d;
            boolean z8 = this.f14216e;
            d0 d0VarI = androidx.compose.foundation.layout.p.i(eVarE, false);
            int iA = p008k1.g.a(composer, 0);
            c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, modifierH);
            w2.g.Companion companion2 = w2.g.INSTANCE;
            Function0<w2.g> function0A = companion2.a();
            if (composer.E() == null) {
                p008k1.g.d();
            }
            composer.n();
            if (composer.getInserting()) {
                composer.V(function0A);
            } else {
                composer.j();
            }
            Composer composerA = q3.a(composer);
            q3.b(composerA, d0VarI, companion2.e());
            q3.b(composerA, c0VarI, companion2.g());
            Function2<w2.g, Integer, Unit> function2B = companion2.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE, companion2.f());
            androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.f3649a;
            Object objO = composer.O();
            if (objO == Composer.INSTANCE.a()) {
                objO = new Function1() { // from class: g1.b5
                    public final Object invoke(Object obj) {
                        return n4.t.c((p004d3.f0) obj);
                    }
                };
                composer.I(objO);
            }
            af.g(str, p004d3.u.c(companion, (Function1) objO), z2Var.p(z6, z7, z8, composer, 0).getValue().getValue(), null, 0L, null, null, null, 0L, null, r3.j.h(r3.j.INSTANCE.a()), 0L, 0, false, 0, 0, null, null, composer, 0, 0, 261112);
            composer.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$YearPicker$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,2305:1\n1282#2,6:2306\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$YearPicker$1\n*L\n2087#1:2306,6\n*E\n"})
    static final class u implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ s0 f14217a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f14218b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ IntRange f14219c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Modifier f14220d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z2 f14221e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function1<Integer, Unit> f14222f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ wb f14223g;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$YearPicker$1$1$1$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n+ 4 DatePicker.jvm.kt\nandroidx/compose/material3/DatePicker_jvmKt\n*L\n1#1,2305:1\n1282#2,6:2306\n108#3:2312\n29#4:2313\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$YearPicker$1$1$1$1\n*L\n2100#1:2306,6\n2104#1:2312\n2103#1:2313\n*E\n"})
        static final class a implements Function4<i0.d0, Integer, Composer, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ IntRange f14224a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ s0 f14225b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ int f14226c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ int f14227d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ Function1<Integer, Unit> f14228e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ wb f14229f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ z2 f14230g;

            /* JADX WARN: Multi-variable type inference failed */
            a(IntRange intRange, s0 s0Var, int i6, int i7, Function1<? super Integer, Unit> function1, wb wbVar, z2 z2Var) {
                this.f14224a = intRange;
                this.f14225b = s0Var;
                this.f14226c = i6;
                this.f14227d = i7;
                this.f14228e = function1;
                this.f14229f = wbVar;
                this.f14230g = z2Var;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit c(Function1 function1, int i6) {
                function1.invoke(Integer.valueOf(i6));
                return Unit.INSTANCE;
            }

            public final void b(i0.d0 d0Var, int i6, Composer composer, int i7) {
                int i8;
                if ((i7 & 48) == 0) {
                    i8 = i7 | (composer.z(i6) ? 32 : 16);
                } else {
                    i8 = i7;
                }
                if (!composer.g((i8 & 145) != 144, i8 & 1)) {
                    composer.r();
                    return;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(674613074, i8, -1, "androidx.compose.material3.YearPicker.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DatePicker.kt:2088)");
                }
                final int first = i6 + this.f14224a.getFirst();
                String strC = b1.c(first, 0, 0, false, this.f14225b.getLocale(), 7, null);
                Modifier.Companion companion = Modifier.INSTANCE;
                j1.o oVar = j1.o.f17976a;
                Modifier modifierN = g3.n(companion, oVar.v(), oVar.u());
                boolean z6 = first == this.f14226c;
                boolean z7 = first == this.f14227d;
                boolean zChanged = composer.changed(this.f14228e) | composer.z(first);
                final Function1<Integer, Unit> function1 = this.f14228e;
                Object objO = composer.O();
                if (zChanged || objO == Composer.INSTANCE.a()) {
                    objO = new Function0() { // from class: g1.d5
                        public final Object invoke() {
                            return n4.u.a.c(function1, first);
                        }
                    };
                    composer.I(objO);
                }
                boolean zB = this.f14229f.b(first);
                a2.Companion companion2 = a2.INSTANCE;
                String str = String.format(b2.b(a2.a(ra.f14702p), composer, 0), Arrays.copyOf(new Object[]{strC}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                n4.w0(strC, modifierN, z6, z7, (Function0) objO, zB, str, this.f14230g, composer, 48);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                b((i0.d0) obj, ((Number) obj2).intValue(), (Composer) obj3, ((Number) obj4).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        u(s0 s0Var, long j6, IntRange intRange, Modifier modifier, z2 z2Var, Function1<? super Integer, Unit> function1, wb wbVar) {
            this.f14217a = s0Var;
            this.f14218b = j6;
            this.f14219c = intRange;
            this.f14220d = modifier;
            this.f14221e = z2Var;
            this.f14222f = function1;
            this.f14223g = wbVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(IntRange intRange, s0 s0Var, int i6, int i7, Function1 function1, wb wbVar, z2 z2Var, LazyGridScope lazyGridScope) {
            LazyGridScope.items$default(lazyGridScope, CollectionsKt.count(intRange), null, null, null, s1.v.c(674613074, true, new a(intRange, s0Var, i6, i7, function1, wbVar, z2Var)), 14, null);
            return Unit.INSTANCE;
        }

        public final void b(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1301915789, i6, -1, "androidx.compose.material3.YearPicker.<anonymous> (DatePicker.kt:2070)");
            }
            s0 s0Var = this.f14217a;
            final int year = s0Var.i(s0Var.j()).getYear();
            final int year2 = this.f14217a.h(this.f14218b).getYear();
            LazyGridState lazyGridStateG = androidx.compose.foundation.lazy.grid.b.g(Math.max(0, (year2 - this.f14219c.getFirst()) - 3), 0, composer, 0, 2);
            i0.b.a aVar = new i0.b.a(3);
            Modifier modifierD = androidx.compose.foundation.h.d(this.f14220d, this.f14221e.getContainerColor(), null, 2, null);
            androidx.compose.foundation.layout.i iVar = androidx.compose.foundation.layout.i.f3440a;
            androidx.compose.foundation.layout.i.f fVarI = iVar.i();
            androidx.compose.foundation.layout.i.f fVarR = iVar.r(n4.f14113g);
            boolean zR = composer.R(this.f14219c) | composer.R(this.f14217a) | composer.z(year2) | composer.z(year) | composer.changed(this.f14222f) | composer.changed(this.f14223g) | composer.changed(this.f14221e);
            final IntRange intRange = this.f14219c;
            final s0 s0Var2 = this.f14217a;
            final Function1<Integer, Unit> function1 = this.f14222f;
            final wb wbVar = this.f14223g;
            final z2 z2Var = this.f14221e;
            Object objO = composer.O();
            if (zR || objO == Composer.INSTANCE.a()) {
                Function1 function2 = new Function1() { // from class: g1.c5
                    public final Object invoke(Object obj) {
                        return n4.u.c(intRange, s0Var2, year2, year, function1, wbVar, z2Var, (LazyGridScope) obj);
                    }
                };
                composer.I(function2);
                objO = function2;
            }
            LazyGridDslKt.LazyVerticalGrid(aVar, modifierD, lazyGridStateG, null, false, fVarR, fVarI, null, false, null, (Function1) objO, composer, 1769472, 0, 920);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$YearPickerMenuButton$1\n+ 2 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n*L\n1#1,2305:1\n99#2:2306\n96#2:2307\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$YearPickerMenuButton$1\n*L\n2263#1:2306\n2265#1:2307\n*E\n"})
    static final class v implements Function3<e3, Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f14231a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f14232b;

        /* JADX WARN: Multi-variable type inference failed */
        v(Function2<? super Composer, ? super Integer, Unit> function2, boolean z6) {
            this.f14231a = function2;
            this.f14232b = z6;
        }

        public final void a(e3 e3Var, Composer composer, int i6) {
            String strB;
            if (!composer.g((i6 & 17) != 16, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1899489890, i6, -1, "androidx.compose.material3.YearPickerMenuButton.<anonymous> (DatePicker.kt:2256)");
            }
            this.f14231a.invoke(composer, 0);
            Modifier.Companion companion = Modifier.INSTANCE;
            j3.a(g3.r(companion, s0.f14739a.l()), composer, 6);
            j2.d dVarA = m1.f16244a.a();
            if (this.f14232b) {
                composer.v(1509384391);
                a2.Companion companion2 = a2.INSTANCE;
                strB = b2.b(a2.a(ra.f14705s), composer, 0);
                composer.t();
            } else {
                composer.v(1509478662);
                a2.Companion companion3 = a2.INSTANCE;
                strB = b2.b(a2.a(ra.f14709w), composer, 0);
                composer.t();
            }
            k7.e(dVarA, strB, c2.k.a(companion, this.f14232b ? 180.0f : 0.0f), 0L, composer, 0, 8);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((e3) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class w<T> implements ln0.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ LazyListState f14233a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<Long, Unit> f14234b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ s0 f14235c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ IntRange f14236d;

        /* JADX WARN: Multi-variable type inference failed */
        w(LazyListState lazyListState, Function1<? super Long, Unit> function1, s0 s0Var, IntRange intRange) {
            this.f14233a = lazyListState;
            this.f14234b = function1;
            this.f14235c = s0Var;
            this.f14236d = intRange;
        }

        public final Object a(int i6, Continuation<? super Unit> continuation) {
            int firstVisibleItemIndex = this.f14233a.getFirstVisibleItemIndex() / 12;
            this.f14234b.invoke(Boxing.boxLong(this.f14235c.g(this.f14236d.getFirst() + firstVisibleItemIndex, (this.f14233a.getFirstVisibleItemIndex() % 12) + 1).getStartUtcTimeMillis()));
            return Unit.INSTANCE;
        }

        public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return a(((Number) obj).intValue(), continuation);
        }
    }

    static {
        float f6 = 12;
        f14109c = u3.h.h(f6);
        f14110d = o2.i(0.0f, 0.0f, u3.h.h(f6), u3.h.h(f6), 3, null);
        float f7 = 24;
        float f8 = 16;
        f14111e = o2.i(u3.h.h(f7), u3.h.h(f8), u3.h.h(f6), 0.0f, 8, null);
        f14112f = o2.i(u3.h.h(f7), 0.0f, u3.h.h(f6), u3.h.h(f6), 2, null);
        f14113g = u3.h.h(f8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A0(Modifier modifier, long j6, Function1 function1, wb wbVar, s0 s0Var, IntRange intRange, z2 z2Var, int i6, Composer composer, int i7) {
        z0(modifier, j6, function1, wbVar, s0Var, intRange, z2Var, composer, k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0063  */
    /* JADX WARN: Code duplicated, block: B:37:0x0066  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x0070  */
    /* JADX WARN: Code duplicated, block: B:42:0x0073  */
    /* JADX WARN: Code duplicated, block: B:46:0x007d  */
    /* JADX WARN: Code duplicated, block: B:47:0x007f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0088 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x008a  */
    /* JADX WARN: Code duplicated, block: B:52:0x008f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0097  */
    /* JADX WARN: Code duplicated, block: B:58:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:60:0x0100  */
    /* JADX WARN: Code duplicated, block: B:63:0x010a  */
    /* JADX WARN: Code duplicated, block: B:65:? A[RETURN, SYNTHETIC] */
    private static final void B0(final Function0<Unit> function0, final boolean z6, Modifier modifier, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i6, final int i7) {
        Function0<Unit> function1;
        int i8;
        Modifier modifier2;
        int i9;
        boolean z7;
        final Modifier modifier3;
        d3 d3VarF;
        Modifier modifier4;
        Composer composerD = composer.D(-709923073);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
            function1 = function0;
        } else if ((i6 & 6) == 0) {
            function1 = function0;
            i8 = (composerD.R(function1) ? 4 : 2) | i6;
        } else {
            function1 = function0;
            i8 = i6;
        }
        if ((i7 & 2) != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= composerD.w(z6) ? 32 : 16;
        }
        int i10 = i7 & 4;
        if (i10 == 0) {
            if ((i6 & 384) == 0) {
                modifier2 = modifier;
                i8 |= composerD.changed(modifier2) ? 256 : 128;
            }
            if ((i7 & 8) != 0) {
                i8 |= 3072;
            } else if ((i6 & 3072) == 0) {
                if (composerD.R(function2)) {
                    i9 = 2048;
                } else {
                    i9 = 1024;
                }
                i8 |= i9;
            }
            if ((i8 & 1171) != 1170) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (composerD.g(z7, i8 & 1)) {
                if (i10 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-709923073, i8, -1, "androidx.compose.material3.YearPickerMenuButton (DatePicker.kt:2247)");
                }
                modifier2 = modifier4;
                C0341z0.m(function1, modifier2, false, n0.h.g(), s0.f14739a.w(0L, ((i0) composerD.p(n2.a())).getValue(), 0L, 0L, composerD, 24576, 13), null, null, null, null, s1.v.e(1899489890, true, new v(function2, z6), composerD, 54), composerD, (i8 & 14) | 807075840 | ((i8 >> 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 388);
                composerD = composerD;
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            } else {
                composerD.r();
            }
            modifier3 = modifier2;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.w3
                    public final Object invoke(Object obj, Object obj2) {
                        return n4.C0(function0, z6, modifier3, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        modifier2 = modifier;
        if ((i7 & 8) != 0) {
            i8 |= 3072;
        } else if ((i6 & 3072) == 0) {
            if (composerD.R(function2)) {
                i9 = 2048;
            } else {
                i9 = 1024;
            }
            i8 |= i9;
        }
        if ((i8 & 1171) != 1170) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (composerD.g(z7, i8 & 1)) {
            if (i10 != 0) {
                modifier4 = Modifier.INSTANCE;
            } else {
                modifier4 = modifier2;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-709923073, i8, -1, "androidx.compose.material3.YearPickerMenuButton (DatePicker.kt:2247)");
            }
            modifier2 = modifier4;
            C0341z0.m(function1, modifier2, false, n0.h.g(), s0.f14739a.w(0L, ((i0) composerD.p(n2.a())).getValue(), 0L, 0L, composerD, 24576, 13), null, null, null, null, s1.v.e(1899489890, true, new v(function2, z6), composerD, 54), composerD, (i8 & 14) | 807075840 | ((i8 >> 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 388);
            composerD = composerD;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        modifier3 = modifier2;
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.w3
                public final Object invoke(Object obj, Object obj2) {
                    return n4.C0(function0, z6, modifier3, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C0(Function0 function0, boolean z6, Modifier modifier, Function2 function2, int i6, int i7, Composer composer, int i8) {
        B0(function0, z6, modifier, function2, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    public static final void H(final Modifier modifier, final Function2<? super Composer, ? super Integer, Unit> function2, final Function2<? super Composer, ? super Integer, Unit> function3, final Function2<? super Composer, ? super Integer, Unit> function4, final z2 z2Var, final TextStyle textStyle, final float f6, final Function2<? super Composer, ? super Integer, Unit> function5, Composer composer, final int i6) {
        int i7;
        Function2<? super Composer, ? super Integer, Unit> function6;
        Function2<? super Composer, ? super Integer, Unit> function7;
        Function2<? super Composer, ? super Integer, Unit> function8;
        z2 z2Var2;
        TextStyle textStyle2;
        Composer composer2;
        Composer composerD = composer.D(1539132883);
        if ((i6 & 6) == 0) {
            i7 = (composerD.changed(modifier) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            function6 = function2;
            i7 |= composerD.R(function6) ? 32 : 16;
        } else {
            function6 = function2;
        }
        if ((i6 & 384) == 0) {
            function7 = function3;
            i7 |= composerD.R(function7) ? 256 : 128;
        } else {
            function7 = function3;
        }
        if ((i6 & 3072) == 0) {
            function8 = function4;
            i7 |= composerD.R(function8) ? 2048 : 1024;
        } else {
            function8 = function4;
        }
        if ((i6 & 24576) == 0) {
            z2Var2 = z2Var;
            i7 |= composerD.changed(z2Var2) ? 16384 : 8192;
        } else {
            z2Var2 = z2Var;
        }
        if ((196608 & i6) == 0) {
            textStyle2 = textStyle;
            i7 |= composerD.changed(textStyle2) ? 131072 : 65536;
        } else {
            textStyle2 = textStyle;
        }
        if ((1572864 & i6) == 0) {
            i7 |= composerD.x(f6) ? 1048576 : 524288;
        }
        if ((12582912 & i6) == 0) {
            i7 |= composerD.R(function5) ? 8388608 : 4194304;
        }
        if (composerD.g((4793491 & i7) != 4793490, i7 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1539132883, i7, -1, "androidx.compose.material3.DateEntryContainer (DatePicker.kt:1351)");
            }
            int i8 = i7;
            Modifier modifierV = g3.v(modifier, j1.o.f17976a.b(), 0.0f, 0.0f, 0.0f, 14, null);
            Object objO = composerD.O();
            if (objO == Composer.INSTANCE.a()) {
                objO = new Function1() { // from class: g1.c4
                    public final Object invoke(Object obj) {
                        return n4.J((p004d3.f0) obj);
                    }
                };
                composerD.I(objO);
            }
            Modifier modifierD = androidx.compose.foundation.h.d(p004d3.u.f(modifierV, false, (Function1) objO, 1, null), z2Var2.getContainerColor(), null, 2, null);
            d0 d0VarA = b0.a(androidx.compose.foundation.layout.i.f3440a.k(), y1.e.INSTANCE.k(), composerD, 0);
            int iA = p008k1.g.a(composerD, 0);
            c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierD);
            w2.g.Companion companion = w2.g.INSTANCE;
            Function0<w2.g> function0A = companion.a();
            if (composerD.E() == null) {
                p008k1.g.d();
            }
            composerD.n();
            if (composerD.getInserting()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarA, companion.e());
            q3.b(composerA, c0VarI, companion.g());
            Function2<w2.g, Integer, Unit> function2B = companion.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE, companion.f());
            f0 f0Var = f0.f3379a;
            U(Modifier.INSTANCE, function2, z2Var2.getTitleContentColor(), z2Var2.getHeadlineContentColor(), f6, s1.v.e(-1658370654, true, new a(function7, function8, function6, z2Var2, textStyle2), composerD, 54), composerD, (i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 196614 | (57344 & (i8 >> 6)));
            composer2 = composerD;
            function5.invoke(composer2, Integer.valueOf((i8 >> 21) & 14));
            composer2.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer2 = composerD;
            composer2.r();
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.g4
                public final Object invoke(Object obj, Object obj2) {
                    return n4.I(modifier, function2, function3, function4, z2Var, textStyle, f6, function5, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit I(Modifier modifier, Function2 function2, Function2 function3, Function2 function4, z2 z2Var, TextStyle textStyle, float f6, Function2 function5, int i6, Composer composer, int i7) {
        H(modifier, function2, function3, function4, z2Var, textStyle, f6, function5, composer, k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit J(p004d3.f0 f0Var) {
        p004d3.d0.b0(f0Var, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:108:0x012d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:109:0x012f  */
    /* JADX WARN: Code duplicated, block: B:112:0x0136  */
    /* JADX WARN: Code duplicated, block: B:114:0x0142  */
    /* JADX WARN: Code duplicated, block: B:116:0x015a  */
    /* JADX WARN: Code duplicated, block: B:119:0x0160  */
    /* JADX WARN: Code duplicated, block: B:120:0x0169  */
    /* JADX WARN: Code duplicated, block: B:122:0x016c  */
    /* JADX WARN: Code duplicated, block: B:123:0x0181  */
    /* JADX WARN: Code duplicated, block: B:125:0x0186  */
    /* JADX WARN: Code duplicated, block: B:126:0x0193  */
    /* JADX WARN: Code duplicated, block: B:128:0x0196  */
    /* JADX WARN: Code duplicated, block: B:130:0x0199  */
    /* JADX WARN: Code duplicated, block: B:132:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:134:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:137:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:140:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:142:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:144:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:146:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:150:0x0205  */
    /* JADX WARN: Code duplicated, block: B:152:0x0221  */
    /* JADX WARN: Code duplicated, block: B:155:0x027e  */
    /* JADX WARN: Code duplicated, block: B:158:0x0289  */
    /* JADX WARN: Code duplicated, block: B:161:0x029d  */
    /* JADX WARN: Code duplicated, block: B:163:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0047  */
    /* JADX WARN: Code duplicated, block: B:28:0x004b  */
    /* JADX WARN: Code duplicated, block: B:30:0x004f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0054  */
    /* JADX WARN: Code duplicated, block: B:33:0x005a  */
    /* JADX WARN: Code duplicated, block: B:34:0x005d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0064  */
    /* JADX WARN: Code duplicated, block: B:40:0x0068  */
    /* JADX WARN: Code duplicated, block: B:42:0x0070  */
    /* JADX WARN: Code duplicated, block: B:43:0x0073  */
    /* JADX WARN: Code duplicated, block: B:46:0x0079  */
    /* JADX WARN: Code duplicated, block: B:49:0x007f  */
    /* JADX WARN: Code duplicated, block: B:51:0x0084  */
    /* JADX WARN: Code duplicated, block: B:53:0x0088  */
    /* JADX WARN: Code duplicated, block: B:55:0x0090  */
    /* JADX WARN: Code duplicated, block: B:56:0x0093  */
    /* JADX WARN: Code duplicated, block: B:60:0x009c  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:71:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:73:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:75:0x00be  */
    /* JADX WARN: Code duplicated, block: B:77:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:78:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:82:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:83:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:85:0x00de  */
    /* JADX WARN: Code duplicated, block: B:87:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:88:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:92:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:93:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:96:0x0104  */
    /* JADX WARN: Code duplicated, block: B:98:0x010c  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void K(final e5 e5Var, Modifier modifier, e3 e3Var, z2 z2Var, Function2<? super Composer, ? super Integer, Unit> function2, Function2<? super Composer, ? super Integer, Unit> function3, boolean z6, androidx.compose.ui.focus.k kVar, Composer composer, final int i6, final int i7) throws NoWhenBranchMatchedException {
        int i8;
        Modifier modifier2;
        z2 z2Var2;
        int i9;
        Function2<? super Composer, ? super Integer, Unit> function2E;
        int i10;
        int i11;
        Function2<? super Composer, ? super Integer, Unit> function4;
        int i12;
        int i13;
        boolean z7;
        int i14;
        int i15;
        int i16;
        boolean z8;
        Composer composer2;
        final e3 e3Var2;
        final androidx.compose.ui.focus.k kVar2;
        final Modifier modifier3;
        final z2 z2Var3;
        final Function2<? super Composer, ? super Integer, Unit> function5;
        final boolean z9;
        final Function2<? super Composer, ? super Integer, Unit> function6;
        d3 d3VarF;
        e3 e3Var3;
        z2 z2VarI;
        boolean z10;
        int i17;
        Function2<? super Composer, ? super Integer, Unit> function2E2;
        Function2<? super Composer, ? super Integer, Unit> function7;
        boolean z11;
        z2 z2Var4;
        Modifier modifier4;
        int i18;
        androidx.compose.ui.focus.k kVar3;
        Object objO;
        Object objO2;
        boolean zChanged;
        Object objO3;
        s0 s0VarA;
        s1.b bVarE;
        int i19;
        boolean zR;
        Composer composerD = composer.D(1105472031);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (composerD.changed(e5Var) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i20 = i7 & 2;
        if (i20 == 0) {
            if ((i6 & 48) == 0) {
                modifier2 = modifier;
                i8 |= composerD.changed(modifier2) ? 32 : 16;
            }
            if ((i6 & 384) == 0) {
                if ((i7 & 4) != 0) {
                    i19 = 128;
                } else {
                    if ((i6 & 512) == 0) {
                        zR = composerD.changed(e3Var);
                    } else {
                        zR = composerD.R(e3Var);
                    }
                    if (zR) {
                        i19 = 256;
                    } else {
                        i19 = 128;
                    }
                }
                i8 |= i19;
            }
            if ((i6 & 3072) == 0) {
                if ((i7 & 8) == 0) {
                    z2Var2 = z2Var;
                    int i21 = composerD.changed(z2Var2) ? 2048 : 1024;
                    i8 |= i21;
                } else {
                    z2Var2 = z2Var;
                }
                i8 |= i21;
            } else {
                z2Var2 = z2Var;
            }
            i9 = i7 & 16;
            if (i9 != 0) {
                if ((i6 & 24576) == 0) {
                    function2E = function2;
                    if (composerD.R(function2E)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i8 |= i10;
                }
                i11 = i7 & 32;
                if (i11 != 0) {
                    if ((196608 & i6) == 0) {
                        function4 = function3;
                        if (composerD.R(function4)) {
                            i12 = 131072;
                        } else {
                            i12 = 65536;
                        }
                        i8 |= i12;
                    }
                    i13 = i7 & 64;
                    if (i13 != 0) {
                        if ((1572864 & i6) == 0) {
                            z7 = z6;
                            if (composerD.w(z7)) {
                                i14 = 1048576;
                            } else {
                                i14 = 524288;
                            }
                            i8 |= i14;
                        }
                        i15 = i7 & 128;
                        if (i15 != 0) {
                            i8 |= 12582912;
                        } else if ((i6 & 12582912) == 0) {
                            if (composerD.changed(kVar)) {
                                i16 = 8388608;
                            } else {
                                i16 = 4194304;
                            }
                            i8 |= i16;
                        }
                        if ((i8 & 4793491) != 4793490) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (composerD.g(z8, i8 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0 || composerD.s()) {
                                if (i20 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if ((i7 & 4) != 0) {
                                    objO2 = composerD.O();
                                    if (objO2 == Composer.INSTANCE.a()) {
                                        objO2 = d3.l(d3.f12943a, null, null, null, 7, null);
                                        composerD.I(objO2);
                                    }
                                    e3Var3 = (e3) objO2;
                                    i8 &= -897;
                                } else {
                                    e3Var3 = e3Var;
                                }
                                if ((i7 & 8) != 0) {
                                    z2VarI = d3.f12943a.i(composerD, 6);
                                    i8 &= -7169;
                                } else {
                                    z2VarI = z2Var2;
                                }
                                if (i9 != 0) {
                                    z10 = true;
                                    function2E = s1.v.e(1655706771, true, new b(e5Var, z2VarI), composerD, 54);
                                    i17 = 54;
                                } else {
                                    z10 = true;
                                    i17 = 54;
                                }
                                if (i11 != 0) {
                                    function2E2 = s1.v.e(1439279037, z10, new c(e5Var, e3Var3, z2VarI), composerD, i17);
                                } else {
                                    function2E2 = function4;
                                }
                                if (i13 != 0) {
                                    z7 = true;
                                }
                                if (i15 != 0) {
                                    objO = composerD.O();
                                    if (objO == Composer.INSTANCE.a()) {
                                        objO = new androidx.compose.ui.focus.k();
                                        composerD.I(objO);
                                    }
                                    int i22 = i8;
                                    kVar3 = (androidx.compose.ui.focus.k) objO;
                                    z11 = z7;
                                    z2Var4 = z2VarI;
                                    i18 = i22;
                                    function4 = function2E2;
                                    function7 = function2E;
                                    modifier4 = modifier2;
                                } else {
                                    function4 = function2E2;
                                    function7 = function2E;
                                    z11 = z7;
                                    z2Var4 = z2VarI;
                                    modifier4 = modifier2;
                                    i18 = i8;
                                    kVar3 = kVar;
                                }
                            } else {
                                composerD.r();
                                if ((i7 & 4) != 0) {
                                    i8 &= -897;
                                }
                                if ((i7 & 8) != 0) {
                                    i8 &= -7169;
                                }
                                e3Var3 = e3Var;
                                i18 = i8;
                                function7 = function2E;
                                z11 = z7;
                                kVar3 = kVar;
                                modifier4 = modifier2;
                                z2Var4 = z2Var2;
                            }
                            composerD.J();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(1105472031, i18, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:190)");
                            }
                            zChanged = composerD.changed(e5Var.getLocale());
                            objO3 = composerD.O();
                            if (zChanged || objO3 == Composer.INSTANCE.a()) {
                                if (e5Var instanceof i0) {
                                    s0VarA = ((i0) e5Var).getCalendarModel();
                                } else {
                                    s0VarA = v0.a(e5Var.getLocale());
                                }
                                objO3 = s0VarA;
                                composerD.I(objO3);
                            }
                            s0 s0Var = (s0) objO3;
                            if (z11) {
                                composerD.v(-690551113);
                                bVarE = s1.v.e(-1483431603, true, new d(e5Var, z2Var4), composerD, 54);
                                composerD.t();
                            } else {
                                composerD.v(-690163489);
                                composerD.t();
                                bVarE = null;
                            }
                            s1.b bVar = bVarE;
                            j1.o oVar = j1.o.f17976a;
                            TextStyle textStyleE = zh.e(oVar.o(), composerD, 6);
                            float fM = oVar.m();
                            androidx.compose.ui.focus.k kVar4 = kVar3;
                            e eVar = new e(e5Var, s0Var, e3Var3, z2Var4, kVar4);
                            e3 e3Var4 = e3Var3;
                            int i23 = i18 >> 9;
                            composer2 = composerD;
                            H(modifier4, function7, function4, bVar, z2Var4, textStyleE, fM, s1.v.e(-1346903698, true, eVar, composerD, 54), composer2, ((i18 >> 3) & 14) | 14155776 | (i23 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i23 & 896) | ((i18 << 3) & 57344));
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            e3Var2 = e3Var4;
                            kVar2 = kVar4;
                            z9 = z11;
                            modifier3 = modifier4;
                            function5 = function7;
                            z2Var3 = z2Var4;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            e3Var2 = e3Var;
                            kVar2 = kVar;
                            modifier3 = modifier2;
                            z2Var3 = z2Var2;
                            function5 = function2E;
                            z9 = z7;
                        }
                        function6 = function4;
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.g3
                                public final Object invoke(Object obj, Object obj2) {
                                    return n4.L(e5Var, modifier3, e3Var2, z2Var3, function5, function6, z9, kVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 1572864;
                    z7 = z6;
                    i15 = i7 & 128;
                    if (i15 != 0) {
                        i8 |= 12582912;
                    } else if ((i6 & 12582912) == 0) {
                        if (composerD.changed(kVar)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i8 |= i16;
                    }
                    if ((i8 & 4793491) != 4793490) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i8 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i20 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if ((i7 & 4) != 0) {
                                objO2 = composerD.O();
                                if (objO2 == Composer.INSTANCE.a()) {
                                    objO2 = d3.l(d3.f12943a, null, null, null, 7, null);
                                    composerD.I(objO2);
                                }
                                e3Var3 = (e3) objO2;
                                i8 &= -897;
                            } else {
                                e3Var3 = e3Var;
                            }
                            if ((i7 & 8) != 0) {
                                z2VarI = d3.f12943a.i(composerD, 6);
                                i8 &= -7169;
                            } else {
                                z2VarI = z2Var2;
                            }
                            if (i9 != 0) {
                                z10 = true;
                                function2E = s1.v.e(1655706771, true, new b(e5Var, z2VarI), composerD, 54);
                                i17 = 54;
                            } else {
                                z10 = true;
                                i17 = 54;
                            }
                            if (i11 != 0) {
                                function2E2 = s1.v.e(1439279037, z10, new c(e5Var, e3Var3, z2VarI), composerD, i17);
                            } else {
                                function2E2 = function4;
                            }
                            if (i13 != 0) {
                                z7 = true;
                            }
                            if (i15 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.INSTANCE.a()) {
                                    objO = new androidx.compose.ui.focus.k();
                                    composerD.I(objO);
                                }
                                int i24 = i8;
                                kVar3 = (androidx.compose.ui.focus.k) objO;
                                z11 = z7;
                                z2Var4 = z2VarI;
                                i18 = i24;
                                function4 = function2E2;
                                function7 = function2E;
                                modifier4 = modifier2;
                            } else {
                                function4 = function2E2;
                                function7 = function2E;
                                z11 = z7;
                                z2Var4 = z2VarI;
                                modifier4 = modifier2;
                                i18 = i8;
                                kVar3 = kVar;
                            }
                        } else {
                            if (i20 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if ((i7 & 4) != 0) {
                                objO2 = composerD.O();
                                if (objO2 == Composer.INSTANCE.a()) {
                                    objO2 = d3.l(d3.f12943a, null, null, null, 7, null);
                                    composerD.I(objO2);
                                }
                                e3Var3 = (e3) objO2;
                                i8 &= -897;
                            } else {
                                e3Var3 = e3Var;
                            }
                            if ((i7 & 8) != 0) {
                                z2VarI = d3.f12943a.i(composerD, 6);
                                i8 &= -7169;
                            } else {
                                z2VarI = z2Var2;
                            }
                            if (i9 != 0) {
                                z10 = true;
                                function2E = s1.v.e(1655706771, true, new b(e5Var, z2VarI), composerD, 54);
                                i17 = 54;
                            } else {
                                z10 = true;
                                i17 = 54;
                            }
                            if (i11 != 0) {
                                function2E2 = s1.v.e(1439279037, z10, new c(e5Var, e3Var3, z2VarI), composerD, i17);
                            } else {
                                function2E2 = function4;
                            }
                            if (i13 != 0) {
                                z7 = true;
                            }
                            if (i15 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.INSTANCE.a()) {
                                    objO = new androidx.compose.ui.focus.k();
                                    composerD.I(objO);
                                }
                                int i25 = i8;
                                kVar3 = (androidx.compose.ui.focus.k) objO;
                                z11 = z7;
                                z2Var4 = z2VarI;
                                i18 = i25;
                                function4 = function2E2;
                                function7 = function2E;
                                modifier4 = modifier2;
                            } else {
                                function4 = function2E2;
                                function7 = function2E;
                                z11 = z7;
                                z2Var4 = z2VarI;
                                modifier4 = modifier2;
                                i18 = i8;
                                kVar3 = kVar;
                            }
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1105472031, i18, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:190)");
                        }
                        zChanged = composerD.changed(e5Var.getLocale());
                        objO3 = composerD.O();
                        if (zChanged) {
                            if (e5Var instanceof i0) {
                                s0VarA = ((i0) e5Var).getCalendarModel();
                            } else {
                                s0VarA = v0.a(e5Var.getLocale());
                            }
                            objO3 = s0VarA;
                            composerD.I(objO3);
                        } else {
                            if (e5Var instanceof i0) {
                                s0VarA = ((i0) e5Var).getCalendarModel();
                            } else {
                                s0VarA = v0.a(e5Var.getLocale());
                            }
                            objO3 = s0VarA;
                            composerD.I(objO3);
                        }
                        s0 s0Var2 = (s0) objO3;
                        if (z11) {
                            composerD.v(-690551113);
                            bVarE = s1.v.e(-1483431603, true, new d(e5Var, z2Var4), composerD, 54);
                            composerD.t();
                        } else {
                            composerD.v(-690163489);
                            composerD.t();
                            bVarE = null;
                        }
                        s1.b bVar2 = bVarE;
                        j1.o oVar2 = j1.o.f17976a;
                        TextStyle textStyleE2 = zh.e(oVar2.o(), composerD, 6);
                        float fM2 = oVar2.m();
                        androidx.compose.ui.focus.k kVar5 = kVar3;
                        e eVar2 = new e(e5Var, s0Var2, e3Var3, z2Var4, kVar5);
                        e3 e3Var5 = e3Var3;
                        int i26 = i18 >> 9;
                        composer2 = composerD;
                        H(modifier4, function7, function4, bVar2, z2Var4, textStyleE2, fM2, s1.v.e(-1346903698, true, eVar2, composerD, 54), composer2, ((i18 >> 3) & 14) | 14155776 | (i26 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i26 & 896) | ((i18 << 3) & 57344));
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        e3Var2 = e3Var5;
                        kVar2 = kVar5;
                        z9 = z11;
                        modifier3 = modifier4;
                        function5 = function7;
                        z2Var3 = z2Var4;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        e3Var2 = e3Var;
                        kVar2 = kVar;
                        modifier3 = modifier2;
                        z2Var3 = z2Var2;
                        function5 = function2E;
                        z9 = z7;
                    }
                    function6 = function4;
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.g3
                            public final Object invoke(Object obj, Object obj2) {
                                return n4.L(e5Var, modifier3, e3Var2, z2Var3, function5, function6, z9, kVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 196608;
                function4 = function3;
                i13 = i7 & 64;
                if (i13 != 0) {
                    if ((1572864 & i6) == 0) {
                        z7 = z6;
                        if (composerD.w(z7)) {
                            i14 = 1048576;
                        } else {
                            i14 = 524288;
                        }
                        i8 |= i14;
                    }
                    i15 = i7 & 128;
                    if (i15 != 0) {
                        i8 |= 12582912;
                    } else if ((i6 & 12582912) == 0) {
                        if (composerD.changed(kVar)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i8 |= i16;
                    }
                    if ((i8 & 4793491) != 4793490) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i8 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i20 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if ((i7 & 4) != 0) {
                                objO2 = composerD.O();
                                if (objO2 == Composer.INSTANCE.a()) {
                                    objO2 = d3.l(d3.f12943a, null, null, null, 7, null);
                                    composerD.I(objO2);
                                }
                                e3Var3 = (e3) objO2;
                                i8 &= -897;
                            } else {
                                e3Var3 = e3Var;
                            }
                            if ((i7 & 8) != 0) {
                                z2VarI = d3.f12943a.i(composerD, 6);
                                i8 &= -7169;
                            } else {
                                z2VarI = z2Var2;
                            }
                            if (i9 != 0) {
                                z10 = true;
                                function2E = s1.v.e(1655706771, true, new b(e5Var, z2VarI), composerD, 54);
                                i17 = 54;
                            } else {
                                z10 = true;
                                i17 = 54;
                            }
                            if (i11 != 0) {
                                function2E2 = s1.v.e(1439279037, z10, new c(e5Var, e3Var3, z2VarI), composerD, i17);
                            } else {
                                function2E2 = function4;
                            }
                            if (i13 != 0) {
                                z7 = true;
                            }
                            if (i15 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.INSTANCE.a()) {
                                    objO = new androidx.compose.ui.focus.k();
                                    composerD.I(objO);
                                }
                                int i27 = i8;
                                kVar3 = (androidx.compose.ui.focus.k) objO;
                                z11 = z7;
                                z2Var4 = z2VarI;
                                i18 = i27;
                                function4 = function2E2;
                                function7 = function2E;
                                modifier4 = modifier2;
                            } else {
                                function4 = function2E2;
                                function7 = function2E;
                                z11 = z7;
                                z2Var4 = z2VarI;
                                modifier4 = modifier2;
                                i18 = i8;
                                kVar3 = kVar;
                            }
                        } else {
                            if (i20 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if ((i7 & 4) != 0) {
                                objO2 = composerD.O();
                                if (objO2 == Composer.INSTANCE.a()) {
                                    objO2 = d3.l(d3.f12943a, null, null, null, 7, null);
                                    composerD.I(objO2);
                                }
                                e3Var3 = (e3) objO2;
                                i8 &= -897;
                            } else {
                                e3Var3 = e3Var;
                            }
                            if ((i7 & 8) != 0) {
                                z2VarI = d3.f12943a.i(composerD, 6);
                                i8 &= -7169;
                            } else {
                                z2VarI = z2Var2;
                            }
                            if (i9 != 0) {
                                z10 = true;
                                function2E = s1.v.e(1655706771, true, new b(e5Var, z2VarI), composerD, 54);
                                i17 = 54;
                            } else {
                                z10 = true;
                                i17 = 54;
                            }
                            if (i11 != 0) {
                                function2E2 = s1.v.e(1439279037, z10, new c(e5Var, e3Var3, z2VarI), composerD, i17);
                            } else {
                                function2E2 = function4;
                            }
                            if (i13 != 0) {
                                z7 = true;
                            }
                            if (i15 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.INSTANCE.a()) {
                                    objO = new androidx.compose.ui.focus.k();
                                    composerD.I(objO);
                                }
                                int i28 = i8;
                                kVar3 = (androidx.compose.ui.focus.k) objO;
                                z11 = z7;
                                z2Var4 = z2VarI;
                                i18 = i28;
                                function4 = function2E2;
                                function7 = function2E;
                                modifier4 = modifier2;
                            } else {
                                function4 = function2E2;
                                function7 = function2E;
                                z11 = z7;
                                z2Var4 = z2VarI;
                                modifier4 = modifier2;
                                i18 = i8;
                                kVar3 = kVar;
                            }
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1105472031, i18, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:190)");
                        }
                        zChanged = composerD.changed(e5Var.getLocale());
                        objO3 = composerD.O();
                        if (zChanged) {
                            if (e5Var instanceof i0) {
                                s0VarA = ((i0) e5Var).getCalendarModel();
                            } else {
                                s0VarA = v0.a(e5Var.getLocale());
                            }
                            objO3 = s0VarA;
                            composerD.I(objO3);
                        } else {
                            if (e5Var instanceof i0) {
                                s0VarA = ((i0) e5Var).getCalendarModel();
                            } else {
                                s0VarA = v0.a(e5Var.getLocale());
                            }
                            objO3 = s0VarA;
                            composerD.I(objO3);
                        }
                        s0 s0Var3 = (s0) objO3;
                        if (z11) {
                            composerD.v(-690551113);
                            bVarE = s1.v.e(-1483431603, true, new d(e5Var, z2Var4), composerD, 54);
                            composerD.t();
                        } else {
                            composerD.v(-690163489);
                            composerD.t();
                            bVarE = null;
                        }
                        s1.b bVar3 = bVarE;
                        j1.o oVar3 = j1.o.f17976a;
                        TextStyle textStyleE3 = zh.e(oVar3.o(), composerD, 6);
                        float fM3 = oVar3.m();
                        androidx.compose.ui.focus.k kVar6 = kVar3;
                        e eVar3 = new e(e5Var, s0Var3, e3Var3, z2Var4, kVar6);
                        e3 e3Var6 = e3Var3;
                        int i29 = i18 >> 9;
                        composer2 = composerD;
                        H(modifier4, function7, function4, bVar3, z2Var4, textStyleE3, fM3, s1.v.e(-1346903698, true, eVar3, composerD, 54), composer2, ((i18 >> 3) & 14) | 14155776 | (i29 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i29 & 896) | ((i18 << 3) & 57344));
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        e3Var2 = e3Var6;
                        kVar2 = kVar6;
                        z9 = z11;
                        modifier3 = modifier4;
                        function5 = function7;
                        z2Var3 = z2Var4;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        e3Var2 = e3Var;
                        kVar2 = kVar;
                        modifier3 = modifier2;
                        z2Var3 = z2Var2;
                        function5 = function2E;
                        z9 = z7;
                    }
                    function6 = function4;
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.g3
                            public final Object invoke(Object obj, Object obj2) {
                                return n4.L(e5Var, modifier3, e3Var2, z2Var3, function5, function6, z9, kVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 1572864;
                z7 = z6;
                i15 = i7 & 128;
                if (i15 != 0) {
                    i8 |= 12582912;
                } else if ((i6 & 12582912) == 0) {
                    if (composerD.changed(kVar)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i8 |= i16;
                }
                if ((i8 & 4793491) != 4793490) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i8 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i7 & 4) != 0) {
                            objO2 = composerD.O();
                            if (objO2 == Composer.INSTANCE.a()) {
                                objO2 = d3.l(d3.f12943a, null, null, null, 7, null);
                                composerD.I(objO2);
                            }
                            e3Var3 = (e3) objO2;
                            i8 &= -897;
                        } else {
                            e3Var3 = e3Var;
                        }
                        if ((i7 & 8) != 0) {
                            z2VarI = d3.f12943a.i(composerD, 6);
                            i8 &= -7169;
                        } else {
                            z2VarI = z2Var2;
                        }
                        if (i9 != 0) {
                            z10 = true;
                            function2E = s1.v.e(1655706771, true, new b(e5Var, z2VarI), composerD, 54);
                            i17 = 54;
                        } else {
                            z10 = true;
                            i17 = 54;
                        }
                        if (i11 != 0) {
                            function2E2 = s1.v.e(1439279037, z10, new c(e5Var, e3Var3, z2VarI), composerD, i17);
                        } else {
                            function2E2 = function4;
                        }
                        if (i13 != 0) {
                            z7 = true;
                        }
                        if (i15 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = new androidx.compose.ui.focus.k();
                                composerD.I(objO);
                            }
                            int i210 = i8;
                            kVar3 = (androidx.compose.ui.focus.k) objO;
                            z11 = z7;
                            z2Var4 = z2VarI;
                            i18 = i210;
                            function4 = function2E2;
                            function7 = function2E;
                            modifier4 = modifier2;
                        } else {
                            function4 = function2E2;
                            function7 = function2E;
                            z11 = z7;
                            z2Var4 = z2VarI;
                            modifier4 = modifier2;
                            i18 = i8;
                            kVar3 = kVar;
                        }
                    } else {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i7 & 4) != 0) {
                            objO2 = composerD.O();
                            if (objO2 == Composer.INSTANCE.a()) {
                                objO2 = d3.l(d3.f12943a, null, null, null, 7, null);
                                composerD.I(objO2);
                            }
                            e3Var3 = (e3) objO2;
                            i8 &= -897;
                        } else {
                            e3Var3 = e3Var;
                        }
                        if ((i7 & 8) != 0) {
                            z2VarI = d3.f12943a.i(composerD, 6);
                            i8 &= -7169;
                        } else {
                            z2VarI = z2Var2;
                        }
                        if (i9 != 0) {
                            z10 = true;
                            function2E = s1.v.e(1655706771, true, new b(e5Var, z2VarI), composerD, 54);
                            i17 = 54;
                        } else {
                            z10 = true;
                            i17 = 54;
                        }
                        if (i11 != 0) {
                            function2E2 = s1.v.e(1439279037, z10, new c(e5Var, e3Var3, z2VarI), composerD, i17);
                        } else {
                            function2E2 = function4;
                        }
                        if (i13 != 0) {
                            z7 = true;
                        }
                        if (i15 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = new androidx.compose.ui.focus.k();
                                composerD.I(objO);
                            }
                            int i211 = i8;
                            kVar3 = (androidx.compose.ui.focus.k) objO;
                            z11 = z7;
                            z2Var4 = z2VarI;
                            i18 = i211;
                            function4 = function2E2;
                            function7 = function2E;
                            modifier4 = modifier2;
                        } else {
                            function4 = function2E2;
                            function7 = function2E;
                            z11 = z7;
                            z2Var4 = z2VarI;
                            modifier4 = modifier2;
                            i18 = i8;
                            kVar3 = kVar;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1105472031, i18, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:190)");
                    }
                    zChanged = composerD.changed(e5Var.getLocale());
                    objO3 = composerD.O();
                    if (zChanged) {
                        if (e5Var instanceof i0) {
                            s0VarA = ((i0) e5Var).getCalendarModel();
                        } else {
                            s0VarA = v0.a(e5Var.getLocale());
                        }
                        objO3 = s0VarA;
                        composerD.I(objO3);
                    } else {
                        if (e5Var instanceof i0) {
                            s0VarA = ((i0) e5Var).getCalendarModel();
                        } else {
                            s0VarA = v0.a(e5Var.getLocale());
                        }
                        objO3 = s0VarA;
                        composerD.I(objO3);
                    }
                    s0 s0Var4 = (s0) objO3;
                    if (z11) {
                        composerD.v(-690551113);
                        bVarE = s1.v.e(-1483431603, true, new d(e5Var, z2Var4), composerD, 54);
                        composerD.t();
                    } else {
                        composerD.v(-690163489);
                        composerD.t();
                        bVarE = null;
                    }
                    s1.b bVar4 = bVarE;
                    j1.o oVar4 = j1.o.f17976a;
                    TextStyle textStyleE4 = zh.e(oVar4.o(), composerD, 6);
                    float fM4 = oVar4.m();
                    androidx.compose.ui.focus.k kVar7 = kVar3;
                    e eVar4 = new e(e5Var, s0Var4, e3Var3, z2Var4, kVar7);
                    e3 e3Var7 = e3Var3;
                    int i212 = i18 >> 9;
                    composer2 = composerD;
                    H(modifier4, function7, function4, bVar4, z2Var4, textStyleE4, fM4, s1.v.e(-1346903698, true, eVar4, composerD, 54), composer2, ((i18 >> 3) & 14) | 14155776 | (i212 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i212 & 896) | ((i18 << 3) & 57344));
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    e3Var2 = e3Var7;
                    kVar2 = kVar7;
                    z9 = z11;
                    modifier3 = modifier4;
                    function5 = function7;
                    z2Var3 = z2Var4;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    e3Var2 = e3Var;
                    kVar2 = kVar;
                    modifier3 = modifier2;
                    z2Var3 = z2Var2;
                    function5 = function2E;
                    z9 = z7;
                }
                function6 = function4;
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.g3
                        public final Object invoke(Object obj, Object obj2) {
                            return n4.L(e5Var, modifier3, e3Var2, z2Var3, function5, function6, z9, kVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 24576;
            function2E = function2;
            i11 = i7 & 32;
            if (i11 != 0) {
                if ((196608 & i6) == 0) {
                    function4 = function3;
                    if (composerD.R(function4)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i8 |= i12;
                }
                i13 = i7 & 64;
                if (i13 != 0) {
                    if ((1572864 & i6) == 0) {
                        z7 = z6;
                        if (composerD.w(z7)) {
                            i14 = 1048576;
                        } else {
                            i14 = 524288;
                        }
                        i8 |= i14;
                    }
                    i15 = i7 & 128;
                    if (i15 != 0) {
                        i8 |= 12582912;
                    } else if ((i6 & 12582912) == 0) {
                        if (composerD.changed(kVar)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i8 |= i16;
                    }
                    if ((i8 & 4793491) != 4793490) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i8 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i20 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if ((i7 & 4) != 0) {
                                objO2 = composerD.O();
                                if (objO2 == Composer.INSTANCE.a()) {
                                    objO2 = d3.l(d3.f12943a, null, null, null, 7, null);
                                    composerD.I(objO2);
                                }
                                e3Var3 = (e3) objO2;
                                i8 &= -897;
                            } else {
                                e3Var3 = e3Var;
                            }
                            if ((i7 & 8) != 0) {
                                z2VarI = d3.f12943a.i(composerD, 6);
                                i8 &= -7169;
                            } else {
                                z2VarI = z2Var2;
                            }
                            if (i9 != 0) {
                                z10 = true;
                                function2E = s1.v.e(1655706771, true, new b(e5Var, z2VarI), composerD, 54);
                                i17 = 54;
                            } else {
                                z10 = true;
                                i17 = 54;
                            }
                            if (i11 != 0) {
                                function2E2 = s1.v.e(1439279037, z10, new c(e5Var, e3Var3, z2VarI), composerD, i17);
                            } else {
                                function2E2 = function4;
                            }
                            if (i13 != 0) {
                                z7 = true;
                            }
                            if (i15 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.INSTANCE.a()) {
                                    objO = new androidx.compose.ui.focus.k();
                                    composerD.I(objO);
                                }
                                int i213 = i8;
                                kVar3 = (androidx.compose.ui.focus.k) objO;
                                z11 = z7;
                                z2Var4 = z2VarI;
                                i18 = i213;
                                function4 = function2E2;
                                function7 = function2E;
                                modifier4 = modifier2;
                            } else {
                                function4 = function2E2;
                                function7 = function2E;
                                z11 = z7;
                                z2Var4 = z2VarI;
                                modifier4 = modifier2;
                                i18 = i8;
                                kVar3 = kVar;
                            }
                        } else {
                            if (i20 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if ((i7 & 4) != 0) {
                                objO2 = composerD.O();
                                if (objO2 == Composer.INSTANCE.a()) {
                                    objO2 = d3.l(d3.f12943a, null, null, null, 7, null);
                                    composerD.I(objO2);
                                }
                                e3Var3 = (e3) objO2;
                                i8 &= -897;
                            } else {
                                e3Var3 = e3Var;
                            }
                            if ((i7 & 8) != 0) {
                                z2VarI = d3.f12943a.i(composerD, 6);
                                i8 &= -7169;
                            } else {
                                z2VarI = z2Var2;
                            }
                            if (i9 != 0) {
                                z10 = true;
                                function2E = s1.v.e(1655706771, true, new b(e5Var, z2VarI), composerD, 54);
                                i17 = 54;
                            } else {
                                z10 = true;
                                i17 = 54;
                            }
                            if (i11 != 0) {
                                function2E2 = s1.v.e(1439279037, z10, new c(e5Var, e3Var3, z2VarI), composerD, i17);
                            } else {
                                function2E2 = function4;
                            }
                            if (i13 != 0) {
                                z7 = true;
                            }
                            if (i15 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.INSTANCE.a()) {
                                    objO = new androidx.compose.ui.focus.k();
                                    composerD.I(objO);
                                }
                                int i214 = i8;
                                kVar3 = (androidx.compose.ui.focus.k) objO;
                                z11 = z7;
                                z2Var4 = z2VarI;
                                i18 = i214;
                                function4 = function2E2;
                                function7 = function2E;
                                modifier4 = modifier2;
                            } else {
                                function4 = function2E2;
                                function7 = function2E;
                                z11 = z7;
                                z2Var4 = z2VarI;
                                modifier4 = modifier2;
                                i18 = i8;
                                kVar3 = kVar;
                            }
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1105472031, i18, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:190)");
                        }
                        zChanged = composerD.changed(e5Var.getLocale());
                        objO3 = composerD.O();
                        if (zChanged) {
                            if (e5Var instanceof i0) {
                                s0VarA = ((i0) e5Var).getCalendarModel();
                            } else {
                                s0VarA = v0.a(e5Var.getLocale());
                            }
                            objO3 = s0VarA;
                            composerD.I(objO3);
                        } else {
                            if (e5Var instanceof i0) {
                                s0VarA = ((i0) e5Var).getCalendarModel();
                            } else {
                                s0VarA = v0.a(e5Var.getLocale());
                            }
                            objO3 = s0VarA;
                            composerD.I(objO3);
                        }
                        s0 s0Var5 = (s0) objO3;
                        if (z11) {
                            composerD.v(-690551113);
                            bVarE = s1.v.e(-1483431603, true, new d(e5Var, z2Var4), composerD, 54);
                            composerD.t();
                        } else {
                            composerD.v(-690163489);
                            composerD.t();
                            bVarE = null;
                        }
                        s1.b bVar5 = bVarE;
                        j1.o oVar5 = j1.o.f17976a;
                        TextStyle textStyleE5 = zh.e(oVar5.o(), composerD, 6);
                        float fM5 = oVar5.m();
                        androidx.compose.ui.focus.k kVar8 = kVar3;
                        e eVar5 = new e(e5Var, s0Var5, e3Var3, z2Var4, kVar8);
                        e3 e3Var8 = e3Var3;
                        int i215 = i18 >> 9;
                        composer2 = composerD;
                        H(modifier4, function7, function4, bVar5, z2Var4, textStyleE5, fM5, s1.v.e(-1346903698, true, eVar5, composerD, 54), composer2, ((i18 >> 3) & 14) | 14155776 | (i215 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i215 & 896) | ((i18 << 3) & 57344));
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        e3Var2 = e3Var8;
                        kVar2 = kVar8;
                        z9 = z11;
                        modifier3 = modifier4;
                        function5 = function7;
                        z2Var3 = z2Var4;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        e3Var2 = e3Var;
                        kVar2 = kVar;
                        modifier3 = modifier2;
                        z2Var3 = z2Var2;
                        function5 = function2E;
                        z9 = z7;
                    }
                    function6 = function4;
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.g3
                            public final Object invoke(Object obj, Object obj2) {
                                return n4.L(e5Var, modifier3, e3Var2, z2Var3, function5, function6, z9, kVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 1572864;
                z7 = z6;
                i15 = i7 & 128;
                if (i15 != 0) {
                    i8 |= 12582912;
                } else if ((i6 & 12582912) == 0) {
                    if (composerD.changed(kVar)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i8 |= i16;
                }
                if ((i8 & 4793491) != 4793490) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i8 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i7 & 4) != 0) {
                            objO2 = composerD.O();
                            if (objO2 == Composer.INSTANCE.a()) {
                                objO2 = d3.l(d3.f12943a, null, null, null, 7, null);
                                composerD.I(objO2);
                            }
                            e3Var3 = (e3) objO2;
                            i8 &= -897;
                        } else {
                            e3Var3 = e3Var;
                        }
                        if ((i7 & 8) != 0) {
                            z2VarI = d3.f12943a.i(composerD, 6);
                            i8 &= -7169;
                        } else {
                            z2VarI = z2Var2;
                        }
                        if (i9 != 0) {
                            z10 = true;
                            function2E = s1.v.e(1655706771, true, new b(e5Var, z2VarI), composerD, 54);
                            i17 = 54;
                        } else {
                            z10 = true;
                            i17 = 54;
                        }
                        if (i11 != 0) {
                            function2E2 = s1.v.e(1439279037, z10, new c(e5Var, e3Var3, z2VarI), composerD, i17);
                        } else {
                            function2E2 = function4;
                        }
                        if (i13 != 0) {
                            z7 = true;
                        }
                        if (i15 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = new androidx.compose.ui.focus.k();
                                composerD.I(objO);
                            }
                            int i216 = i8;
                            kVar3 = (androidx.compose.ui.focus.k) objO;
                            z11 = z7;
                            z2Var4 = z2VarI;
                            i18 = i216;
                            function4 = function2E2;
                            function7 = function2E;
                            modifier4 = modifier2;
                        } else {
                            function4 = function2E2;
                            function7 = function2E;
                            z11 = z7;
                            z2Var4 = z2VarI;
                            modifier4 = modifier2;
                            i18 = i8;
                            kVar3 = kVar;
                        }
                    } else {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i7 & 4) != 0) {
                            objO2 = composerD.O();
                            if (objO2 == Composer.INSTANCE.a()) {
                                objO2 = d3.l(d3.f12943a, null, null, null, 7, null);
                                composerD.I(objO2);
                            }
                            e3Var3 = (e3) objO2;
                            i8 &= -897;
                        } else {
                            e3Var3 = e3Var;
                        }
                        if ((i7 & 8) != 0) {
                            z2VarI = d3.f12943a.i(composerD, 6);
                            i8 &= -7169;
                        } else {
                            z2VarI = z2Var2;
                        }
                        if (i9 != 0) {
                            z10 = true;
                            function2E = s1.v.e(1655706771, true, new b(e5Var, z2VarI), composerD, 54);
                            i17 = 54;
                        } else {
                            z10 = true;
                            i17 = 54;
                        }
                        if (i11 != 0) {
                            function2E2 = s1.v.e(1439279037, z10, new c(e5Var, e3Var3, z2VarI), composerD, i17);
                        } else {
                            function2E2 = function4;
                        }
                        if (i13 != 0) {
                            z7 = true;
                        }
                        if (i15 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = new androidx.compose.ui.focus.k();
                                composerD.I(objO);
                            }
                            int i217 = i8;
                            kVar3 = (androidx.compose.ui.focus.k) objO;
                            z11 = z7;
                            z2Var4 = z2VarI;
                            i18 = i217;
                            function4 = function2E2;
                            function7 = function2E;
                            modifier4 = modifier2;
                        } else {
                            function4 = function2E2;
                            function7 = function2E;
                            z11 = z7;
                            z2Var4 = z2VarI;
                            modifier4 = modifier2;
                            i18 = i8;
                            kVar3 = kVar;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1105472031, i18, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:190)");
                    }
                    zChanged = composerD.changed(e5Var.getLocale());
                    objO3 = composerD.O();
                    if (zChanged) {
                        if (e5Var instanceof i0) {
                            s0VarA = ((i0) e5Var).getCalendarModel();
                        } else {
                            s0VarA = v0.a(e5Var.getLocale());
                        }
                        objO3 = s0VarA;
                        composerD.I(objO3);
                    } else {
                        if (e5Var instanceof i0) {
                            s0VarA = ((i0) e5Var).getCalendarModel();
                        } else {
                            s0VarA = v0.a(e5Var.getLocale());
                        }
                        objO3 = s0VarA;
                        composerD.I(objO3);
                    }
                    s0 s0Var6 = (s0) objO3;
                    if (z11) {
                        composerD.v(-690551113);
                        bVarE = s1.v.e(-1483431603, true, new d(e5Var, z2Var4), composerD, 54);
                        composerD.t();
                    } else {
                        composerD.v(-690163489);
                        composerD.t();
                        bVarE = null;
                    }
                    s1.b bVar6 = bVarE;
                    j1.o oVar6 = j1.o.f17976a;
                    TextStyle textStyleE6 = zh.e(oVar6.o(), composerD, 6);
                    float fM6 = oVar6.m();
                    androidx.compose.ui.focus.k kVar9 = kVar3;
                    e eVar6 = new e(e5Var, s0Var6, e3Var3, z2Var4, kVar9);
                    e3 e3Var9 = e3Var3;
                    int i218 = i18 >> 9;
                    composer2 = composerD;
                    H(modifier4, function7, function4, bVar6, z2Var4, textStyleE6, fM6, s1.v.e(-1346903698, true, eVar6, composerD, 54), composer2, ((i18 >> 3) & 14) | 14155776 | (i218 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i218 & 896) | ((i18 << 3) & 57344));
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    e3Var2 = e3Var9;
                    kVar2 = kVar9;
                    z9 = z11;
                    modifier3 = modifier4;
                    function5 = function7;
                    z2Var3 = z2Var4;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    e3Var2 = e3Var;
                    kVar2 = kVar;
                    modifier3 = modifier2;
                    z2Var3 = z2Var2;
                    function5 = function2E;
                    z9 = z7;
                }
                function6 = function4;
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.g3
                        public final Object invoke(Object obj, Object obj2) {
                            return n4.L(e5Var, modifier3, e3Var2, z2Var3, function5, function6, z9, kVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 196608;
            function4 = function3;
            i13 = i7 & 64;
            if (i13 != 0) {
                if ((1572864 & i6) == 0) {
                    z7 = z6;
                    if (composerD.w(z7)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i8 |= i14;
                }
                i15 = i7 & 128;
                if (i15 != 0) {
                    i8 |= 12582912;
                } else if ((i6 & 12582912) == 0) {
                    if (composerD.changed(kVar)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i8 |= i16;
                }
                if ((i8 & 4793491) != 4793490) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i8 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i7 & 4) != 0) {
                            objO2 = composerD.O();
                            if (objO2 == Composer.INSTANCE.a()) {
                                objO2 = d3.l(d3.f12943a, null, null, null, 7, null);
                                composerD.I(objO2);
                            }
                            e3Var3 = (e3) objO2;
                            i8 &= -897;
                        } else {
                            e3Var3 = e3Var;
                        }
                        if ((i7 & 8) != 0) {
                            z2VarI = d3.f12943a.i(composerD, 6);
                            i8 &= -7169;
                        } else {
                            z2VarI = z2Var2;
                        }
                        if (i9 != 0) {
                            z10 = true;
                            function2E = s1.v.e(1655706771, true, new b(e5Var, z2VarI), composerD, 54);
                            i17 = 54;
                        } else {
                            z10 = true;
                            i17 = 54;
                        }
                        if (i11 != 0) {
                            function2E2 = s1.v.e(1439279037, z10, new c(e5Var, e3Var3, z2VarI), composerD, i17);
                        } else {
                            function2E2 = function4;
                        }
                        if (i13 != 0) {
                            z7 = true;
                        }
                        if (i15 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = new androidx.compose.ui.focus.k();
                                composerD.I(objO);
                            }
                            int i219 = i8;
                            kVar3 = (androidx.compose.ui.focus.k) objO;
                            z11 = z7;
                            z2Var4 = z2VarI;
                            i18 = i219;
                            function4 = function2E2;
                            function7 = function2E;
                            modifier4 = modifier2;
                        } else {
                            function4 = function2E2;
                            function7 = function2E;
                            z11 = z7;
                            z2Var4 = z2VarI;
                            modifier4 = modifier2;
                            i18 = i8;
                            kVar3 = kVar;
                        }
                    } else {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i7 & 4) != 0) {
                            objO2 = composerD.O();
                            if (objO2 == Composer.INSTANCE.a()) {
                                objO2 = d3.l(d3.f12943a, null, null, null, 7, null);
                                composerD.I(objO2);
                            }
                            e3Var3 = (e3) objO2;
                            i8 &= -897;
                        } else {
                            e3Var3 = e3Var;
                        }
                        if ((i7 & 8) != 0) {
                            z2VarI = d3.f12943a.i(composerD, 6);
                            i8 &= -7169;
                        } else {
                            z2VarI = z2Var2;
                        }
                        if (i9 != 0) {
                            z10 = true;
                            function2E = s1.v.e(1655706771, true, new b(e5Var, z2VarI), composerD, 54);
                            i17 = 54;
                        } else {
                            z10 = true;
                            i17 = 54;
                        }
                        if (i11 != 0) {
                            function2E2 = s1.v.e(1439279037, z10, new c(e5Var, e3Var3, z2VarI), composerD, i17);
                        } else {
                            function2E2 = function4;
                        }
                        if (i13 != 0) {
                            z7 = true;
                        }
                        if (i15 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = new androidx.compose.ui.focus.k();
                                composerD.I(objO);
                            }
                            int i2110 = i8;
                            kVar3 = (androidx.compose.ui.focus.k) objO;
                            z11 = z7;
                            z2Var4 = z2VarI;
                            i18 = i2110;
                            function4 = function2E2;
                            function7 = function2E;
                            modifier4 = modifier2;
                        } else {
                            function4 = function2E2;
                            function7 = function2E;
                            z11 = z7;
                            z2Var4 = z2VarI;
                            modifier4 = modifier2;
                            i18 = i8;
                            kVar3 = kVar;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1105472031, i18, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:190)");
                    }
                    zChanged = composerD.changed(e5Var.getLocale());
                    objO3 = composerD.O();
                    if (zChanged) {
                        if (e5Var instanceof i0) {
                            s0VarA = ((i0) e5Var).getCalendarModel();
                        } else {
                            s0VarA = v0.a(e5Var.getLocale());
                        }
                        objO3 = s0VarA;
                        composerD.I(objO3);
                    } else {
                        if (e5Var instanceof i0) {
                            s0VarA = ((i0) e5Var).getCalendarModel();
                        } else {
                            s0VarA = v0.a(e5Var.getLocale());
                        }
                        objO3 = s0VarA;
                        composerD.I(objO3);
                    }
                    s0 s0Var7 = (s0) objO3;
                    if (z11) {
                        composerD.v(-690551113);
                        bVarE = s1.v.e(-1483431603, true, new d(e5Var, z2Var4), composerD, 54);
                        composerD.t();
                    } else {
                        composerD.v(-690163489);
                        composerD.t();
                        bVarE = null;
                    }
                    s1.b bVar7 = bVarE;
                    j1.o oVar7 = j1.o.f17976a;
                    TextStyle textStyleE7 = zh.e(oVar7.o(), composerD, 6);
                    float fM7 = oVar7.m();
                    androidx.compose.ui.focus.k kVar10 = kVar3;
                    e eVar7 = new e(e5Var, s0Var7, e3Var3, z2Var4, kVar10);
                    e3 e3Var10 = e3Var3;
                    int i2111 = i18 >> 9;
                    composer2 = composerD;
                    H(modifier4, function7, function4, bVar7, z2Var4, textStyleE7, fM7, s1.v.e(-1346903698, true, eVar7, composerD, 54), composer2, ((i18 >> 3) & 14) | 14155776 | (i2111 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i2111 & 896) | ((i18 << 3) & 57344));
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    e3Var2 = e3Var10;
                    kVar2 = kVar10;
                    z9 = z11;
                    modifier3 = modifier4;
                    function5 = function7;
                    z2Var3 = z2Var4;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    e3Var2 = e3Var;
                    kVar2 = kVar;
                    modifier3 = modifier2;
                    z2Var3 = z2Var2;
                    function5 = function2E;
                    z9 = z7;
                }
                function6 = function4;
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.g3
                        public final Object invoke(Object obj, Object obj2) {
                            return n4.L(e5Var, modifier3, e3Var2, z2Var3, function5, function6, z9, kVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 1572864;
            z7 = z6;
            i15 = i7 & 128;
            if (i15 != 0) {
                i8 |= 12582912;
            } else if ((i6 & 12582912) == 0) {
                if (composerD.changed(kVar)) {
                    i16 = 8388608;
                } else {
                    i16 = 4194304;
                }
                i8 |= i16;
            }
            if ((i8 & 4793491) != 4793490) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i8 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i20 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i7 & 4) != 0) {
                        objO2 = composerD.O();
                        if (objO2 == Composer.INSTANCE.a()) {
                            objO2 = d3.l(d3.f12943a, null, null, null, 7, null);
                            composerD.I(objO2);
                        }
                        e3Var3 = (e3) objO2;
                        i8 &= -897;
                    } else {
                        e3Var3 = e3Var;
                    }
                    if ((i7 & 8) != 0) {
                        z2VarI = d3.f12943a.i(composerD, 6);
                        i8 &= -7169;
                    } else {
                        z2VarI = z2Var2;
                    }
                    if (i9 != 0) {
                        z10 = true;
                        function2E = s1.v.e(1655706771, true, new b(e5Var, z2VarI), composerD, 54);
                        i17 = 54;
                    } else {
                        z10 = true;
                        i17 = 54;
                    }
                    if (i11 != 0) {
                        function2E2 = s1.v.e(1439279037, z10, new c(e5Var, e3Var3, z2VarI), composerD, i17);
                    } else {
                        function2E2 = function4;
                    }
                    if (i13 != 0) {
                        z7 = true;
                    }
                    if (i15 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = new androidx.compose.ui.focus.k();
                            composerD.I(objO);
                        }
                        int i2112 = i8;
                        kVar3 = (androidx.compose.ui.focus.k) objO;
                        z11 = z7;
                        z2Var4 = z2VarI;
                        i18 = i2112;
                        function4 = function2E2;
                        function7 = function2E;
                        modifier4 = modifier2;
                    } else {
                        function4 = function2E2;
                        function7 = function2E;
                        z11 = z7;
                        z2Var4 = z2VarI;
                        modifier4 = modifier2;
                        i18 = i8;
                        kVar3 = kVar;
                    }
                } else {
                    if (i20 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i7 & 4) != 0) {
                        objO2 = composerD.O();
                        if (objO2 == Composer.INSTANCE.a()) {
                            objO2 = d3.l(d3.f12943a, null, null, null, 7, null);
                            composerD.I(objO2);
                        }
                        e3Var3 = (e3) objO2;
                        i8 &= -897;
                    } else {
                        e3Var3 = e3Var;
                    }
                    if ((i7 & 8) != 0) {
                        z2VarI = d3.f12943a.i(composerD, 6);
                        i8 &= -7169;
                    } else {
                        z2VarI = z2Var2;
                    }
                    if (i9 != 0) {
                        z10 = true;
                        function2E = s1.v.e(1655706771, true, new b(e5Var, z2VarI), composerD, 54);
                        i17 = 54;
                    } else {
                        z10 = true;
                        i17 = 54;
                    }
                    if (i11 != 0) {
                        function2E2 = s1.v.e(1439279037, z10, new c(e5Var, e3Var3, z2VarI), composerD, i17);
                    } else {
                        function2E2 = function4;
                    }
                    if (i13 != 0) {
                        z7 = true;
                    }
                    if (i15 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = new androidx.compose.ui.focus.k();
                            composerD.I(objO);
                        }
                        int i2113 = i8;
                        kVar3 = (androidx.compose.ui.focus.k) objO;
                        z11 = z7;
                        z2Var4 = z2VarI;
                        i18 = i2113;
                        function4 = function2E2;
                        function7 = function2E;
                        modifier4 = modifier2;
                    } else {
                        function4 = function2E2;
                        function7 = function2E;
                        z11 = z7;
                        z2Var4 = z2VarI;
                        modifier4 = modifier2;
                        i18 = i8;
                        kVar3 = kVar;
                    }
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1105472031, i18, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:190)");
                }
                zChanged = composerD.changed(e5Var.getLocale());
                objO3 = composerD.O();
                if (zChanged) {
                    if (e5Var instanceof i0) {
                        s0VarA = ((i0) e5Var).getCalendarModel();
                    } else {
                        s0VarA = v0.a(e5Var.getLocale());
                    }
                    objO3 = s0VarA;
                    composerD.I(objO3);
                } else {
                    if (e5Var instanceof i0) {
                        s0VarA = ((i0) e5Var).getCalendarModel();
                    } else {
                        s0VarA = v0.a(e5Var.getLocale());
                    }
                    objO3 = s0VarA;
                    composerD.I(objO3);
                }
                s0 s0Var8 = (s0) objO3;
                if (z11) {
                    composerD.v(-690551113);
                    bVarE = s1.v.e(-1483431603, true, new d(e5Var, z2Var4), composerD, 54);
                    composerD.t();
                } else {
                    composerD.v(-690163489);
                    composerD.t();
                    bVarE = null;
                }
                s1.b bVar8 = bVarE;
                j1.o oVar8 = j1.o.f17976a;
                TextStyle textStyleE8 = zh.e(oVar8.o(), composerD, 6);
                float fM8 = oVar8.m();
                androidx.compose.ui.focus.k kVar11 = kVar3;
                e eVar8 = new e(e5Var, s0Var8, e3Var3, z2Var4, kVar11);
                e3 e3Var11 = e3Var3;
                int i2114 = i18 >> 9;
                composer2 = composerD;
                H(modifier4, function7, function4, bVar8, z2Var4, textStyleE8, fM8, s1.v.e(-1346903698, true, eVar8, composerD, 54), composer2, ((i18 >> 3) & 14) | 14155776 | (i2114 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i2114 & 896) | ((i18 << 3) & 57344));
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                e3Var2 = e3Var11;
                kVar2 = kVar11;
                z9 = z11;
                modifier3 = modifier4;
                function5 = function7;
                z2Var3 = z2Var4;
            } else {
                composer2 = composerD;
                composer2.r();
                e3Var2 = e3Var;
                kVar2 = kVar;
                modifier3 = modifier2;
                z2Var3 = z2Var2;
                function5 = function2E;
                z9 = z7;
            }
            function6 = function4;
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.g3
                    public final Object invoke(Object obj, Object obj2) {
                        return n4.L(e5Var, modifier3, e3Var2, z2Var3, function5, function6, z9, kVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 48;
        modifier2 = modifier;
        if ((i6 & 384) == 0) {
            if ((i7 & 4) != 0) {
                i19 = 128;
            } else {
                if ((i6 & 512) == 0) {
                    zR = composerD.changed(e3Var);
                } else {
                    zR = composerD.R(e3Var);
                }
                if (zR) {
                    i19 = 256;
                } else {
                    i19 = 128;
                }
            }
            i8 |= i19;
        }
        if ((i6 & 3072) == 0) {
            if ((i7 & 8) == 0) {
                z2Var2 = z2Var;
                if (composerD.changed(z2Var2)) {
                }
                i8 |= i21;
            } else {
                z2Var2 = z2Var;
            }
            i8 |= i21;
        } else {
            z2Var2 = z2Var;
        }
        i9 = i7 & 16;
        if (i9 != 0) {
            if ((i6 & 24576) == 0) {
                function2E = function2;
                if (composerD.R(function2E)) {
                    i10 = 16384;
                } else {
                    i10 = 8192;
                }
                i8 |= i10;
            }
            i11 = i7 & 32;
            if (i11 != 0) {
                if ((196608 & i6) == 0) {
                    function4 = function3;
                    if (composerD.R(function4)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i8 |= i12;
                }
                i13 = i7 & 64;
                if (i13 != 0) {
                    if ((1572864 & i6) == 0) {
                        z7 = z6;
                        if (composerD.w(z7)) {
                            i14 = 1048576;
                        } else {
                            i14 = 524288;
                        }
                        i8 |= i14;
                    }
                    i15 = i7 & 128;
                    if (i15 != 0) {
                        i8 |= 12582912;
                    } else if ((i6 & 12582912) == 0) {
                        if (composerD.changed(kVar)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i8 |= i16;
                    }
                    if ((i8 & 4793491) != 4793490) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i8 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i20 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if ((i7 & 4) != 0) {
                                objO2 = composerD.O();
                                if (objO2 == Composer.INSTANCE.a()) {
                                    objO2 = d3.l(d3.f12943a, null, null, null, 7, null);
                                    composerD.I(objO2);
                                }
                                e3Var3 = (e3) objO2;
                                i8 &= -897;
                            } else {
                                e3Var3 = e3Var;
                            }
                            if ((i7 & 8) != 0) {
                                z2VarI = d3.f12943a.i(composerD, 6);
                                i8 &= -7169;
                            } else {
                                z2VarI = z2Var2;
                            }
                            if (i9 != 0) {
                                z10 = true;
                                function2E = s1.v.e(1655706771, true, new b(e5Var, z2VarI), composerD, 54);
                                i17 = 54;
                            } else {
                                z10 = true;
                                i17 = 54;
                            }
                            if (i11 != 0) {
                                function2E2 = s1.v.e(1439279037, z10, new c(e5Var, e3Var3, z2VarI), composerD, i17);
                            } else {
                                function2E2 = function4;
                            }
                            if (i13 != 0) {
                                z7 = true;
                            }
                            if (i15 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.INSTANCE.a()) {
                                    objO = new androidx.compose.ui.focus.k();
                                    composerD.I(objO);
                                }
                                int i2115 = i8;
                                kVar3 = (androidx.compose.ui.focus.k) objO;
                                z11 = z7;
                                z2Var4 = z2VarI;
                                i18 = i2115;
                                function4 = function2E2;
                                function7 = function2E;
                                modifier4 = modifier2;
                            } else {
                                function4 = function2E2;
                                function7 = function2E;
                                z11 = z7;
                                z2Var4 = z2VarI;
                                modifier4 = modifier2;
                                i18 = i8;
                                kVar3 = kVar;
                            }
                        } else {
                            if (i20 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if ((i7 & 4) != 0) {
                                objO2 = composerD.O();
                                if (objO2 == Composer.INSTANCE.a()) {
                                    objO2 = d3.l(d3.f12943a, null, null, null, 7, null);
                                    composerD.I(objO2);
                                }
                                e3Var3 = (e3) objO2;
                                i8 &= -897;
                            } else {
                                e3Var3 = e3Var;
                            }
                            if ((i7 & 8) != 0) {
                                z2VarI = d3.f12943a.i(composerD, 6);
                                i8 &= -7169;
                            } else {
                                z2VarI = z2Var2;
                            }
                            if (i9 != 0) {
                                z10 = true;
                                function2E = s1.v.e(1655706771, true, new b(e5Var, z2VarI), composerD, 54);
                                i17 = 54;
                            } else {
                                z10 = true;
                                i17 = 54;
                            }
                            if (i11 != 0) {
                                function2E2 = s1.v.e(1439279037, z10, new c(e5Var, e3Var3, z2VarI), composerD, i17);
                            } else {
                                function2E2 = function4;
                            }
                            if (i13 != 0) {
                                z7 = true;
                            }
                            if (i15 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.INSTANCE.a()) {
                                    objO = new androidx.compose.ui.focus.k();
                                    composerD.I(objO);
                                }
                                int i2116 = i8;
                                kVar3 = (androidx.compose.ui.focus.k) objO;
                                z11 = z7;
                                z2Var4 = z2VarI;
                                i18 = i2116;
                                function4 = function2E2;
                                function7 = function2E;
                                modifier4 = modifier2;
                            } else {
                                function4 = function2E2;
                                function7 = function2E;
                                z11 = z7;
                                z2Var4 = z2VarI;
                                modifier4 = modifier2;
                                i18 = i8;
                                kVar3 = kVar;
                            }
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1105472031, i18, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:190)");
                        }
                        zChanged = composerD.changed(e5Var.getLocale());
                        objO3 = composerD.O();
                        if (zChanged) {
                            if (e5Var instanceof i0) {
                                s0VarA = ((i0) e5Var).getCalendarModel();
                            } else {
                                s0VarA = v0.a(e5Var.getLocale());
                            }
                            objO3 = s0VarA;
                            composerD.I(objO3);
                        } else {
                            if (e5Var instanceof i0) {
                                s0VarA = ((i0) e5Var).getCalendarModel();
                            } else {
                                s0VarA = v0.a(e5Var.getLocale());
                            }
                            objO3 = s0VarA;
                            composerD.I(objO3);
                        }
                        s0 s0Var9 = (s0) objO3;
                        if (z11) {
                            composerD.v(-690551113);
                            bVarE = s1.v.e(-1483431603, true, new d(e5Var, z2Var4), composerD, 54);
                            composerD.t();
                        } else {
                            composerD.v(-690163489);
                            composerD.t();
                            bVarE = null;
                        }
                        s1.b bVar9 = bVarE;
                        j1.o oVar9 = j1.o.f17976a;
                        TextStyle textStyleE9 = zh.e(oVar9.o(), composerD, 6);
                        float fM9 = oVar9.m();
                        androidx.compose.ui.focus.k kVar12 = kVar3;
                        e eVar9 = new e(e5Var, s0Var9, e3Var3, z2Var4, kVar12);
                        e3 e3Var12 = e3Var3;
                        int i2117 = i18 >> 9;
                        composer2 = composerD;
                        H(modifier4, function7, function4, bVar9, z2Var4, textStyleE9, fM9, s1.v.e(-1346903698, true, eVar9, composerD, 54), composer2, ((i18 >> 3) & 14) | 14155776 | (i2117 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i2117 & 896) | ((i18 << 3) & 57344));
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        e3Var2 = e3Var12;
                        kVar2 = kVar12;
                        z9 = z11;
                        modifier3 = modifier4;
                        function5 = function7;
                        z2Var3 = z2Var4;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        e3Var2 = e3Var;
                        kVar2 = kVar;
                        modifier3 = modifier2;
                        z2Var3 = z2Var2;
                        function5 = function2E;
                        z9 = z7;
                    }
                    function6 = function4;
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.g3
                            public final Object invoke(Object obj, Object obj2) {
                                return n4.L(e5Var, modifier3, e3Var2, z2Var3, function5, function6, z9, kVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 1572864;
                z7 = z6;
                i15 = i7 & 128;
                if (i15 != 0) {
                    i8 |= 12582912;
                } else if ((i6 & 12582912) == 0) {
                    if (composerD.changed(kVar)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i8 |= i16;
                }
                if ((i8 & 4793491) != 4793490) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i8 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i7 & 4) != 0) {
                            objO2 = composerD.O();
                            if (objO2 == Composer.INSTANCE.a()) {
                                objO2 = d3.l(d3.f12943a, null, null, null, 7, null);
                                composerD.I(objO2);
                            }
                            e3Var3 = (e3) objO2;
                            i8 &= -897;
                        } else {
                            e3Var3 = e3Var;
                        }
                        if ((i7 & 8) != 0) {
                            z2VarI = d3.f12943a.i(composerD, 6);
                            i8 &= -7169;
                        } else {
                            z2VarI = z2Var2;
                        }
                        if (i9 != 0) {
                            z10 = true;
                            function2E = s1.v.e(1655706771, true, new b(e5Var, z2VarI), composerD, 54);
                            i17 = 54;
                        } else {
                            z10 = true;
                            i17 = 54;
                        }
                        if (i11 != 0) {
                            function2E2 = s1.v.e(1439279037, z10, new c(e5Var, e3Var3, z2VarI), composerD, i17);
                        } else {
                            function2E2 = function4;
                        }
                        if (i13 != 0) {
                            z7 = true;
                        }
                        if (i15 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = new androidx.compose.ui.focus.k();
                                composerD.I(objO);
                            }
                            int i2118 = i8;
                            kVar3 = (androidx.compose.ui.focus.k) objO;
                            z11 = z7;
                            z2Var4 = z2VarI;
                            i18 = i2118;
                            function4 = function2E2;
                            function7 = function2E;
                            modifier4 = modifier2;
                        } else {
                            function4 = function2E2;
                            function7 = function2E;
                            z11 = z7;
                            z2Var4 = z2VarI;
                            modifier4 = modifier2;
                            i18 = i8;
                            kVar3 = kVar;
                        }
                    } else {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i7 & 4) != 0) {
                            objO2 = composerD.O();
                            if (objO2 == Composer.INSTANCE.a()) {
                                objO2 = d3.l(d3.f12943a, null, null, null, 7, null);
                                composerD.I(objO2);
                            }
                            e3Var3 = (e3) objO2;
                            i8 &= -897;
                        } else {
                            e3Var3 = e3Var;
                        }
                        if ((i7 & 8) != 0) {
                            z2VarI = d3.f12943a.i(composerD, 6);
                            i8 &= -7169;
                        } else {
                            z2VarI = z2Var2;
                        }
                        if (i9 != 0) {
                            z10 = true;
                            function2E = s1.v.e(1655706771, true, new b(e5Var, z2VarI), composerD, 54);
                            i17 = 54;
                        } else {
                            z10 = true;
                            i17 = 54;
                        }
                        if (i11 != 0) {
                            function2E2 = s1.v.e(1439279037, z10, new c(e5Var, e3Var3, z2VarI), composerD, i17);
                        } else {
                            function2E2 = function4;
                        }
                        if (i13 != 0) {
                            z7 = true;
                        }
                        if (i15 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = new androidx.compose.ui.focus.k();
                                composerD.I(objO);
                            }
                            int i2119 = i8;
                            kVar3 = (androidx.compose.ui.focus.k) objO;
                            z11 = z7;
                            z2Var4 = z2VarI;
                            i18 = i2119;
                            function4 = function2E2;
                            function7 = function2E;
                            modifier4 = modifier2;
                        } else {
                            function4 = function2E2;
                            function7 = function2E;
                            z11 = z7;
                            z2Var4 = z2VarI;
                            modifier4 = modifier2;
                            i18 = i8;
                            kVar3 = kVar;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1105472031, i18, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:190)");
                    }
                    zChanged = composerD.changed(e5Var.getLocale());
                    objO3 = composerD.O();
                    if (zChanged) {
                        if (e5Var instanceof i0) {
                            s0VarA = ((i0) e5Var).getCalendarModel();
                        } else {
                            s0VarA = v0.a(e5Var.getLocale());
                        }
                        objO3 = s0VarA;
                        composerD.I(objO3);
                    } else {
                        if (e5Var instanceof i0) {
                            s0VarA = ((i0) e5Var).getCalendarModel();
                        } else {
                            s0VarA = v0.a(e5Var.getLocale());
                        }
                        objO3 = s0VarA;
                        composerD.I(objO3);
                    }
                    s0 s0Var10 = (s0) objO3;
                    if (z11) {
                        composerD.v(-690551113);
                        bVarE = s1.v.e(-1483431603, true, new d(e5Var, z2Var4), composerD, 54);
                        composerD.t();
                    } else {
                        composerD.v(-690163489);
                        composerD.t();
                        bVarE = null;
                    }
                    s1.b bVar10 = bVarE;
                    j1.o oVar10 = j1.o.f17976a;
                    TextStyle textStyleE10 = zh.e(oVar10.o(), composerD, 6);
                    float fM10 = oVar10.m();
                    androidx.compose.ui.focus.k kVar13 = kVar3;
                    e eVar10 = new e(e5Var, s0Var10, e3Var3, z2Var4, kVar13);
                    e3 e3Var13 = e3Var3;
                    int i21110 = i18 >> 9;
                    composer2 = composerD;
                    H(modifier4, function7, function4, bVar10, z2Var4, textStyleE10, fM10, s1.v.e(-1346903698, true, eVar10, composerD, 54), composer2, ((i18 >> 3) & 14) | 14155776 | (i21110 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21110 & 896) | ((i18 << 3) & 57344));
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    e3Var2 = e3Var13;
                    kVar2 = kVar13;
                    z9 = z11;
                    modifier3 = modifier4;
                    function5 = function7;
                    z2Var3 = z2Var4;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    e3Var2 = e3Var;
                    kVar2 = kVar;
                    modifier3 = modifier2;
                    z2Var3 = z2Var2;
                    function5 = function2E;
                    z9 = z7;
                }
                function6 = function4;
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.g3
                        public final Object invoke(Object obj, Object obj2) {
                            return n4.L(e5Var, modifier3, e3Var2, z2Var3, function5, function6, z9, kVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 196608;
            function4 = function3;
            i13 = i7 & 64;
            if (i13 != 0) {
                if ((1572864 & i6) == 0) {
                    z7 = z6;
                    if (composerD.w(z7)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i8 |= i14;
                }
                i15 = i7 & 128;
                if (i15 != 0) {
                    i8 |= 12582912;
                } else if ((i6 & 12582912) == 0) {
                    if (composerD.changed(kVar)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i8 |= i16;
                }
                if ((i8 & 4793491) != 4793490) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i8 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i7 & 4) != 0) {
                            objO2 = composerD.O();
                            if (objO2 == Composer.INSTANCE.a()) {
                                objO2 = d3.l(d3.f12943a, null, null, null, 7, null);
                                composerD.I(objO2);
                            }
                            e3Var3 = (e3) objO2;
                            i8 &= -897;
                        } else {
                            e3Var3 = e3Var;
                        }
                        if ((i7 & 8) != 0) {
                            z2VarI = d3.f12943a.i(composerD, 6);
                            i8 &= -7169;
                        } else {
                            z2VarI = z2Var2;
                        }
                        if (i9 != 0) {
                            z10 = true;
                            function2E = s1.v.e(1655706771, true, new b(e5Var, z2VarI), composerD, 54);
                            i17 = 54;
                        } else {
                            z10 = true;
                            i17 = 54;
                        }
                        if (i11 != 0) {
                            function2E2 = s1.v.e(1439279037, z10, new c(e5Var, e3Var3, z2VarI), composerD, i17);
                        } else {
                            function2E2 = function4;
                        }
                        if (i13 != 0) {
                            z7 = true;
                        }
                        if (i15 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = new androidx.compose.ui.focus.k();
                                composerD.I(objO);
                            }
                            int i21111 = i8;
                            kVar3 = (androidx.compose.ui.focus.k) objO;
                            z11 = z7;
                            z2Var4 = z2VarI;
                            i18 = i21111;
                            function4 = function2E2;
                            function7 = function2E;
                            modifier4 = modifier2;
                        } else {
                            function4 = function2E2;
                            function7 = function2E;
                            z11 = z7;
                            z2Var4 = z2VarI;
                            modifier4 = modifier2;
                            i18 = i8;
                            kVar3 = kVar;
                        }
                    } else {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i7 & 4) != 0) {
                            objO2 = composerD.O();
                            if (objO2 == Composer.INSTANCE.a()) {
                                objO2 = d3.l(d3.f12943a, null, null, null, 7, null);
                                composerD.I(objO2);
                            }
                            e3Var3 = (e3) objO2;
                            i8 &= -897;
                        } else {
                            e3Var3 = e3Var;
                        }
                        if ((i7 & 8) != 0) {
                            z2VarI = d3.f12943a.i(composerD, 6);
                            i8 &= -7169;
                        } else {
                            z2VarI = z2Var2;
                        }
                        if (i9 != 0) {
                            z10 = true;
                            function2E = s1.v.e(1655706771, true, new b(e5Var, z2VarI), composerD, 54);
                            i17 = 54;
                        } else {
                            z10 = true;
                            i17 = 54;
                        }
                        if (i11 != 0) {
                            function2E2 = s1.v.e(1439279037, z10, new c(e5Var, e3Var3, z2VarI), composerD, i17);
                        } else {
                            function2E2 = function4;
                        }
                        if (i13 != 0) {
                            z7 = true;
                        }
                        if (i15 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = new androidx.compose.ui.focus.k();
                                composerD.I(objO);
                            }
                            int i21112 = i8;
                            kVar3 = (androidx.compose.ui.focus.k) objO;
                            z11 = z7;
                            z2Var4 = z2VarI;
                            i18 = i21112;
                            function4 = function2E2;
                            function7 = function2E;
                            modifier4 = modifier2;
                        } else {
                            function4 = function2E2;
                            function7 = function2E;
                            z11 = z7;
                            z2Var4 = z2VarI;
                            modifier4 = modifier2;
                            i18 = i8;
                            kVar3 = kVar;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1105472031, i18, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:190)");
                    }
                    zChanged = composerD.changed(e5Var.getLocale());
                    objO3 = composerD.O();
                    if (zChanged) {
                        if (e5Var instanceof i0) {
                            s0VarA = ((i0) e5Var).getCalendarModel();
                        } else {
                            s0VarA = v0.a(e5Var.getLocale());
                        }
                        objO3 = s0VarA;
                        composerD.I(objO3);
                    } else {
                        if (e5Var instanceof i0) {
                            s0VarA = ((i0) e5Var).getCalendarModel();
                        } else {
                            s0VarA = v0.a(e5Var.getLocale());
                        }
                        objO3 = s0VarA;
                        composerD.I(objO3);
                    }
                    s0 s0Var11 = (s0) objO3;
                    if (z11) {
                        composerD.v(-690551113);
                        bVarE = s1.v.e(-1483431603, true, new d(e5Var, z2Var4), composerD, 54);
                        composerD.t();
                    } else {
                        composerD.v(-690163489);
                        composerD.t();
                        bVarE = null;
                    }
                    s1.b bVar11 = bVarE;
                    j1.o oVar11 = j1.o.f17976a;
                    TextStyle textStyleE11 = zh.e(oVar11.o(), composerD, 6);
                    float fM11 = oVar11.m();
                    androidx.compose.ui.focus.k kVar14 = kVar3;
                    e eVar11 = new e(e5Var, s0Var11, e3Var3, z2Var4, kVar14);
                    e3 e3Var14 = e3Var3;
                    int i21113 = i18 >> 9;
                    composer2 = composerD;
                    H(modifier4, function7, function4, bVar11, z2Var4, textStyleE11, fM11, s1.v.e(-1346903698, true, eVar11, composerD, 54), composer2, ((i18 >> 3) & 14) | 14155776 | (i21113 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21113 & 896) | ((i18 << 3) & 57344));
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    e3Var2 = e3Var14;
                    kVar2 = kVar14;
                    z9 = z11;
                    modifier3 = modifier4;
                    function5 = function7;
                    z2Var3 = z2Var4;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    e3Var2 = e3Var;
                    kVar2 = kVar;
                    modifier3 = modifier2;
                    z2Var3 = z2Var2;
                    function5 = function2E;
                    z9 = z7;
                }
                function6 = function4;
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.g3
                        public final Object invoke(Object obj, Object obj2) {
                            return n4.L(e5Var, modifier3, e3Var2, z2Var3, function5, function6, z9, kVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 1572864;
            z7 = z6;
            i15 = i7 & 128;
            if (i15 != 0) {
                i8 |= 12582912;
            } else if ((i6 & 12582912) == 0) {
                if (composerD.changed(kVar)) {
                    i16 = 8388608;
                } else {
                    i16 = 4194304;
                }
                i8 |= i16;
            }
            if ((i8 & 4793491) != 4793490) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i8 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i20 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i7 & 4) != 0) {
                        objO2 = composerD.O();
                        if (objO2 == Composer.INSTANCE.a()) {
                            objO2 = d3.l(d3.f12943a, null, null, null, 7, null);
                            composerD.I(objO2);
                        }
                        e3Var3 = (e3) objO2;
                        i8 &= -897;
                    } else {
                        e3Var3 = e3Var;
                    }
                    if ((i7 & 8) != 0) {
                        z2VarI = d3.f12943a.i(composerD, 6);
                        i8 &= -7169;
                    } else {
                        z2VarI = z2Var2;
                    }
                    if (i9 != 0) {
                        z10 = true;
                        function2E = s1.v.e(1655706771, true, new b(e5Var, z2VarI), composerD, 54);
                        i17 = 54;
                    } else {
                        z10 = true;
                        i17 = 54;
                    }
                    if (i11 != 0) {
                        function2E2 = s1.v.e(1439279037, z10, new c(e5Var, e3Var3, z2VarI), composerD, i17);
                    } else {
                        function2E2 = function4;
                    }
                    if (i13 != 0) {
                        z7 = true;
                    }
                    if (i15 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = new androidx.compose.ui.focus.k();
                            composerD.I(objO);
                        }
                        int i21114 = i8;
                        kVar3 = (androidx.compose.ui.focus.k) objO;
                        z11 = z7;
                        z2Var4 = z2VarI;
                        i18 = i21114;
                        function4 = function2E2;
                        function7 = function2E;
                        modifier4 = modifier2;
                    } else {
                        function4 = function2E2;
                        function7 = function2E;
                        z11 = z7;
                        z2Var4 = z2VarI;
                        modifier4 = modifier2;
                        i18 = i8;
                        kVar3 = kVar;
                    }
                } else {
                    if (i20 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i7 & 4) != 0) {
                        objO2 = composerD.O();
                        if (objO2 == Composer.INSTANCE.a()) {
                            objO2 = d3.l(d3.f12943a, null, null, null, 7, null);
                            composerD.I(objO2);
                        }
                        e3Var3 = (e3) objO2;
                        i8 &= -897;
                    } else {
                        e3Var3 = e3Var;
                    }
                    if ((i7 & 8) != 0) {
                        z2VarI = d3.f12943a.i(composerD, 6);
                        i8 &= -7169;
                    } else {
                        z2VarI = z2Var2;
                    }
                    if (i9 != 0) {
                        z10 = true;
                        function2E = s1.v.e(1655706771, true, new b(e5Var, z2VarI), composerD, 54);
                        i17 = 54;
                    } else {
                        z10 = true;
                        i17 = 54;
                    }
                    if (i11 != 0) {
                        function2E2 = s1.v.e(1439279037, z10, new c(e5Var, e3Var3, z2VarI), composerD, i17);
                    } else {
                        function2E2 = function4;
                    }
                    if (i13 != 0) {
                        z7 = true;
                    }
                    if (i15 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = new androidx.compose.ui.focus.k();
                            composerD.I(objO);
                        }
                        int i21115 = i8;
                        kVar3 = (androidx.compose.ui.focus.k) objO;
                        z11 = z7;
                        z2Var4 = z2VarI;
                        i18 = i21115;
                        function4 = function2E2;
                        function7 = function2E;
                        modifier4 = modifier2;
                    } else {
                        function4 = function2E2;
                        function7 = function2E;
                        z11 = z7;
                        z2Var4 = z2VarI;
                        modifier4 = modifier2;
                        i18 = i8;
                        kVar3 = kVar;
                    }
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1105472031, i18, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:190)");
                }
                zChanged = composerD.changed(e5Var.getLocale());
                objO3 = composerD.O();
                if (zChanged) {
                    if (e5Var instanceof i0) {
                        s0VarA = ((i0) e5Var).getCalendarModel();
                    } else {
                        s0VarA = v0.a(e5Var.getLocale());
                    }
                    objO3 = s0VarA;
                    composerD.I(objO3);
                } else {
                    if (e5Var instanceof i0) {
                        s0VarA = ((i0) e5Var).getCalendarModel();
                    } else {
                        s0VarA = v0.a(e5Var.getLocale());
                    }
                    objO3 = s0VarA;
                    composerD.I(objO3);
                }
                s0 s0Var12 = (s0) objO3;
                if (z11) {
                    composerD.v(-690551113);
                    bVarE = s1.v.e(-1483431603, true, new d(e5Var, z2Var4), composerD, 54);
                    composerD.t();
                } else {
                    composerD.v(-690163489);
                    composerD.t();
                    bVarE = null;
                }
                s1.b bVar12 = bVarE;
                j1.o oVar12 = j1.o.f17976a;
                TextStyle textStyleE12 = zh.e(oVar12.o(), composerD, 6);
                float fM12 = oVar12.m();
                androidx.compose.ui.focus.k kVar15 = kVar3;
                e eVar12 = new e(e5Var, s0Var12, e3Var3, z2Var4, kVar15);
                e3 e3Var15 = e3Var3;
                int i21116 = i18 >> 9;
                composer2 = composerD;
                H(modifier4, function7, function4, bVar12, z2Var4, textStyleE12, fM12, s1.v.e(-1346903698, true, eVar12, composerD, 54), composer2, ((i18 >> 3) & 14) | 14155776 | (i21116 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21116 & 896) | ((i18 << 3) & 57344));
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                e3Var2 = e3Var15;
                kVar2 = kVar15;
                z9 = z11;
                modifier3 = modifier4;
                function5 = function7;
                z2Var3 = z2Var4;
            } else {
                composer2 = composerD;
                composer2.r();
                e3Var2 = e3Var;
                kVar2 = kVar;
                modifier3 = modifier2;
                z2Var3 = z2Var2;
                function5 = function2E;
                z9 = z7;
            }
            function6 = function4;
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.g3
                    public final Object invoke(Object obj, Object obj2) {
                        return n4.L(e5Var, modifier3, e3Var2, z2Var3, function5, function6, z9, kVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 24576;
        function2E = function2;
        i11 = i7 & 32;
        if (i11 != 0) {
            if ((196608 & i6) == 0) {
                function4 = function3;
                if (composerD.R(function4)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i8 |= i12;
            }
            i13 = i7 & 64;
            if (i13 != 0) {
                if ((1572864 & i6) == 0) {
                    z7 = z6;
                    if (composerD.w(z7)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i8 |= i14;
                }
                i15 = i7 & 128;
                if (i15 != 0) {
                    i8 |= 12582912;
                } else if ((i6 & 12582912) == 0) {
                    if (composerD.changed(kVar)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i8 |= i16;
                }
                if ((i8 & 4793491) != 4793490) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i8 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i7 & 4) != 0) {
                            objO2 = composerD.O();
                            if (objO2 == Composer.INSTANCE.a()) {
                                objO2 = d3.l(d3.f12943a, null, null, null, 7, null);
                                composerD.I(objO2);
                            }
                            e3Var3 = (e3) objO2;
                            i8 &= -897;
                        } else {
                            e3Var3 = e3Var;
                        }
                        if ((i7 & 8) != 0) {
                            z2VarI = d3.f12943a.i(composerD, 6);
                            i8 &= -7169;
                        } else {
                            z2VarI = z2Var2;
                        }
                        if (i9 != 0) {
                            z10 = true;
                            function2E = s1.v.e(1655706771, true, new b(e5Var, z2VarI), composerD, 54);
                            i17 = 54;
                        } else {
                            z10 = true;
                            i17 = 54;
                        }
                        if (i11 != 0) {
                            function2E2 = s1.v.e(1439279037, z10, new c(e5Var, e3Var3, z2VarI), composerD, i17);
                        } else {
                            function2E2 = function4;
                        }
                        if (i13 != 0) {
                            z7 = true;
                        }
                        if (i15 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = new androidx.compose.ui.focus.k();
                                composerD.I(objO);
                            }
                            int i21117 = i8;
                            kVar3 = (androidx.compose.ui.focus.k) objO;
                            z11 = z7;
                            z2Var4 = z2VarI;
                            i18 = i21117;
                            function4 = function2E2;
                            function7 = function2E;
                            modifier4 = modifier2;
                        } else {
                            function4 = function2E2;
                            function7 = function2E;
                            z11 = z7;
                            z2Var4 = z2VarI;
                            modifier4 = modifier2;
                            i18 = i8;
                            kVar3 = kVar;
                        }
                    } else {
                        if (i20 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i7 & 4) != 0) {
                            objO2 = composerD.O();
                            if (objO2 == Composer.INSTANCE.a()) {
                                objO2 = d3.l(d3.f12943a, null, null, null, 7, null);
                                composerD.I(objO2);
                            }
                            e3Var3 = (e3) objO2;
                            i8 &= -897;
                        } else {
                            e3Var3 = e3Var;
                        }
                        if ((i7 & 8) != 0) {
                            z2VarI = d3.f12943a.i(composerD, 6);
                            i8 &= -7169;
                        } else {
                            z2VarI = z2Var2;
                        }
                        if (i9 != 0) {
                            z10 = true;
                            function2E = s1.v.e(1655706771, true, new b(e5Var, z2VarI), composerD, 54);
                            i17 = 54;
                        } else {
                            z10 = true;
                            i17 = 54;
                        }
                        if (i11 != 0) {
                            function2E2 = s1.v.e(1439279037, z10, new c(e5Var, e3Var3, z2VarI), composerD, i17);
                        } else {
                            function2E2 = function4;
                        }
                        if (i13 != 0) {
                            z7 = true;
                        }
                        if (i15 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = new androidx.compose.ui.focus.k();
                                composerD.I(objO);
                            }
                            int i21118 = i8;
                            kVar3 = (androidx.compose.ui.focus.k) objO;
                            z11 = z7;
                            z2Var4 = z2VarI;
                            i18 = i21118;
                            function4 = function2E2;
                            function7 = function2E;
                            modifier4 = modifier2;
                        } else {
                            function4 = function2E2;
                            function7 = function2E;
                            z11 = z7;
                            z2Var4 = z2VarI;
                            modifier4 = modifier2;
                            i18 = i8;
                            kVar3 = kVar;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1105472031, i18, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:190)");
                    }
                    zChanged = composerD.changed(e5Var.getLocale());
                    objO3 = composerD.O();
                    if (zChanged) {
                        if (e5Var instanceof i0) {
                            s0VarA = ((i0) e5Var).getCalendarModel();
                        } else {
                            s0VarA = v0.a(e5Var.getLocale());
                        }
                        objO3 = s0VarA;
                        composerD.I(objO3);
                    } else {
                        if (e5Var instanceof i0) {
                            s0VarA = ((i0) e5Var).getCalendarModel();
                        } else {
                            s0VarA = v0.a(e5Var.getLocale());
                        }
                        objO3 = s0VarA;
                        composerD.I(objO3);
                    }
                    s0 s0Var13 = (s0) objO3;
                    if (z11) {
                        composerD.v(-690551113);
                        bVarE = s1.v.e(-1483431603, true, new d(e5Var, z2Var4), composerD, 54);
                        composerD.t();
                    } else {
                        composerD.v(-690163489);
                        composerD.t();
                        bVarE = null;
                    }
                    s1.b bVar13 = bVarE;
                    j1.o oVar13 = j1.o.f17976a;
                    TextStyle textStyleE13 = zh.e(oVar13.o(), composerD, 6);
                    float fM13 = oVar13.m();
                    androidx.compose.ui.focus.k kVar16 = kVar3;
                    e eVar13 = new e(e5Var, s0Var13, e3Var3, z2Var4, kVar16);
                    e3 e3Var16 = e3Var3;
                    int i21119 = i18 >> 9;
                    composer2 = composerD;
                    H(modifier4, function7, function4, bVar13, z2Var4, textStyleE13, fM13, s1.v.e(-1346903698, true, eVar13, composerD, 54), composer2, ((i18 >> 3) & 14) | 14155776 | (i21119 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21119 & 896) | ((i18 << 3) & 57344));
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    e3Var2 = e3Var16;
                    kVar2 = kVar16;
                    z9 = z11;
                    modifier3 = modifier4;
                    function5 = function7;
                    z2Var3 = z2Var4;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    e3Var2 = e3Var;
                    kVar2 = kVar;
                    modifier3 = modifier2;
                    z2Var3 = z2Var2;
                    function5 = function2E;
                    z9 = z7;
                }
                function6 = function4;
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.g3
                        public final Object invoke(Object obj, Object obj2) {
                            return n4.L(e5Var, modifier3, e3Var2, z2Var3, function5, function6, z9, kVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 1572864;
            z7 = z6;
            i15 = i7 & 128;
            if (i15 != 0) {
                i8 |= 12582912;
            } else if ((i6 & 12582912) == 0) {
                if (composerD.changed(kVar)) {
                    i16 = 8388608;
                } else {
                    i16 = 4194304;
                }
                i8 |= i16;
            }
            if ((i8 & 4793491) != 4793490) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i8 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i20 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i7 & 4) != 0) {
                        objO2 = composerD.O();
                        if (objO2 == Composer.INSTANCE.a()) {
                            objO2 = d3.l(d3.f12943a, null, null, null, 7, null);
                            composerD.I(objO2);
                        }
                        e3Var3 = (e3) objO2;
                        i8 &= -897;
                    } else {
                        e3Var3 = e3Var;
                    }
                    if ((i7 & 8) != 0) {
                        z2VarI = d3.f12943a.i(composerD, 6);
                        i8 &= -7169;
                    } else {
                        z2VarI = z2Var2;
                    }
                    if (i9 != 0) {
                        z10 = true;
                        function2E = s1.v.e(1655706771, true, new b(e5Var, z2VarI), composerD, 54);
                        i17 = 54;
                    } else {
                        z10 = true;
                        i17 = 54;
                    }
                    if (i11 != 0) {
                        function2E2 = s1.v.e(1439279037, z10, new c(e5Var, e3Var3, z2VarI), composerD, i17);
                    } else {
                        function2E2 = function4;
                    }
                    if (i13 != 0) {
                        z7 = true;
                    }
                    if (i15 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = new androidx.compose.ui.focus.k();
                            composerD.I(objO);
                        }
                        int i211110 = i8;
                        kVar3 = (androidx.compose.ui.focus.k) objO;
                        z11 = z7;
                        z2Var4 = z2VarI;
                        i18 = i211110;
                        function4 = function2E2;
                        function7 = function2E;
                        modifier4 = modifier2;
                    } else {
                        function4 = function2E2;
                        function7 = function2E;
                        z11 = z7;
                        z2Var4 = z2VarI;
                        modifier4 = modifier2;
                        i18 = i8;
                        kVar3 = kVar;
                    }
                } else {
                    if (i20 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i7 & 4) != 0) {
                        objO2 = composerD.O();
                        if (objO2 == Composer.INSTANCE.a()) {
                            objO2 = d3.l(d3.f12943a, null, null, null, 7, null);
                            composerD.I(objO2);
                        }
                        e3Var3 = (e3) objO2;
                        i8 &= -897;
                    } else {
                        e3Var3 = e3Var;
                    }
                    if ((i7 & 8) != 0) {
                        z2VarI = d3.f12943a.i(composerD, 6);
                        i8 &= -7169;
                    } else {
                        z2VarI = z2Var2;
                    }
                    if (i9 != 0) {
                        z10 = true;
                        function2E = s1.v.e(1655706771, true, new b(e5Var, z2VarI), composerD, 54);
                        i17 = 54;
                    } else {
                        z10 = true;
                        i17 = 54;
                    }
                    if (i11 != 0) {
                        function2E2 = s1.v.e(1439279037, z10, new c(e5Var, e3Var3, z2VarI), composerD, i17);
                    } else {
                        function2E2 = function4;
                    }
                    if (i13 != 0) {
                        z7 = true;
                    }
                    if (i15 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = new androidx.compose.ui.focus.k();
                            composerD.I(objO);
                        }
                        int i211111 = i8;
                        kVar3 = (androidx.compose.ui.focus.k) objO;
                        z11 = z7;
                        z2Var4 = z2VarI;
                        i18 = i211111;
                        function4 = function2E2;
                        function7 = function2E;
                        modifier4 = modifier2;
                    } else {
                        function4 = function2E2;
                        function7 = function2E;
                        z11 = z7;
                        z2Var4 = z2VarI;
                        modifier4 = modifier2;
                        i18 = i8;
                        kVar3 = kVar;
                    }
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1105472031, i18, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:190)");
                }
                zChanged = composerD.changed(e5Var.getLocale());
                objO3 = composerD.O();
                if (zChanged) {
                    if (e5Var instanceof i0) {
                        s0VarA = ((i0) e5Var).getCalendarModel();
                    } else {
                        s0VarA = v0.a(e5Var.getLocale());
                    }
                    objO3 = s0VarA;
                    composerD.I(objO3);
                } else {
                    if (e5Var instanceof i0) {
                        s0VarA = ((i0) e5Var).getCalendarModel();
                    } else {
                        s0VarA = v0.a(e5Var.getLocale());
                    }
                    objO3 = s0VarA;
                    composerD.I(objO3);
                }
                s0 s0Var14 = (s0) objO3;
                if (z11) {
                    composerD.v(-690551113);
                    bVarE = s1.v.e(-1483431603, true, new d(e5Var, z2Var4), composerD, 54);
                    composerD.t();
                } else {
                    composerD.v(-690163489);
                    composerD.t();
                    bVarE = null;
                }
                s1.b bVar14 = bVarE;
                j1.o oVar14 = j1.o.f17976a;
                TextStyle textStyleE14 = zh.e(oVar14.o(), composerD, 6);
                float fM14 = oVar14.m();
                androidx.compose.ui.focus.k kVar17 = kVar3;
                e eVar14 = new e(e5Var, s0Var14, e3Var3, z2Var4, kVar17);
                e3 e3Var17 = e3Var3;
                int i211112 = i18 >> 9;
                composer2 = composerD;
                H(modifier4, function7, function4, bVar14, z2Var4, textStyleE14, fM14, s1.v.e(-1346903698, true, eVar14, composerD, 54), composer2, ((i18 >> 3) & 14) | 14155776 | (i211112 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i211112 & 896) | ((i18 << 3) & 57344));
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                e3Var2 = e3Var17;
                kVar2 = kVar17;
                z9 = z11;
                modifier3 = modifier4;
                function5 = function7;
                z2Var3 = z2Var4;
            } else {
                composer2 = composerD;
                composer2.r();
                e3Var2 = e3Var;
                kVar2 = kVar;
                modifier3 = modifier2;
                z2Var3 = z2Var2;
                function5 = function2E;
                z9 = z7;
            }
            function6 = function4;
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.g3
                    public final Object invoke(Object obj, Object obj2) {
                        return n4.L(e5Var, modifier3, e3Var2, z2Var3, function5, function6, z9, kVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 196608;
        function4 = function3;
        i13 = i7 & 64;
        if (i13 != 0) {
            if ((1572864 & i6) == 0) {
                z7 = z6;
                if (composerD.w(z7)) {
                    i14 = 1048576;
                } else {
                    i14 = 524288;
                }
                i8 |= i14;
            }
            i15 = i7 & 128;
            if (i15 != 0) {
                i8 |= 12582912;
            } else if ((i6 & 12582912) == 0) {
                if (composerD.changed(kVar)) {
                    i16 = 8388608;
                } else {
                    i16 = 4194304;
                }
                i8 |= i16;
            }
            if ((i8 & 4793491) != 4793490) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i8 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i20 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i7 & 4) != 0) {
                        objO2 = composerD.O();
                        if (objO2 == Composer.INSTANCE.a()) {
                            objO2 = d3.l(d3.f12943a, null, null, null, 7, null);
                            composerD.I(objO2);
                        }
                        e3Var3 = (e3) objO2;
                        i8 &= -897;
                    } else {
                        e3Var3 = e3Var;
                    }
                    if ((i7 & 8) != 0) {
                        z2VarI = d3.f12943a.i(composerD, 6);
                        i8 &= -7169;
                    } else {
                        z2VarI = z2Var2;
                    }
                    if (i9 != 0) {
                        z10 = true;
                        function2E = s1.v.e(1655706771, true, new b(e5Var, z2VarI), composerD, 54);
                        i17 = 54;
                    } else {
                        z10 = true;
                        i17 = 54;
                    }
                    if (i11 != 0) {
                        function2E2 = s1.v.e(1439279037, z10, new c(e5Var, e3Var3, z2VarI), composerD, i17);
                    } else {
                        function2E2 = function4;
                    }
                    if (i13 != 0) {
                        z7 = true;
                    }
                    if (i15 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = new androidx.compose.ui.focus.k();
                            composerD.I(objO);
                        }
                        int i211113 = i8;
                        kVar3 = (androidx.compose.ui.focus.k) objO;
                        z11 = z7;
                        z2Var4 = z2VarI;
                        i18 = i211113;
                        function4 = function2E2;
                        function7 = function2E;
                        modifier4 = modifier2;
                    } else {
                        function4 = function2E2;
                        function7 = function2E;
                        z11 = z7;
                        z2Var4 = z2VarI;
                        modifier4 = modifier2;
                        i18 = i8;
                        kVar3 = kVar;
                    }
                } else {
                    if (i20 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i7 & 4) != 0) {
                        objO2 = composerD.O();
                        if (objO2 == Composer.INSTANCE.a()) {
                            objO2 = d3.l(d3.f12943a, null, null, null, 7, null);
                            composerD.I(objO2);
                        }
                        e3Var3 = (e3) objO2;
                        i8 &= -897;
                    } else {
                        e3Var3 = e3Var;
                    }
                    if ((i7 & 8) != 0) {
                        z2VarI = d3.f12943a.i(composerD, 6);
                        i8 &= -7169;
                    } else {
                        z2VarI = z2Var2;
                    }
                    if (i9 != 0) {
                        z10 = true;
                        function2E = s1.v.e(1655706771, true, new b(e5Var, z2VarI), composerD, 54);
                        i17 = 54;
                    } else {
                        z10 = true;
                        i17 = 54;
                    }
                    if (i11 != 0) {
                        function2E2 = s1.v.e(1439279037, z10, new c(e5Var, e3Var3, z2VarI), composerD, i17);
                    } else {
                        function2E2 = function4;
                    }
                    if (i13 != 0) {
                        z7 = true;
                    }
                    if (i15 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = new androidx.compose.ui.focus.k();
                            composerD.I(objO);
                        }
                        int i211114 = i8;
                        kVar3 = (androidx.compose.ui.focus.k) objO;
                        z11 = z7;
                        z2Var4 = z2VarI;
                        i18 = i211114;
                        function4 = function2E2;
                        function7 = function2E;
                        modifier4 = modifier2;
                    } else {
                        function4 = function2E2;
                        function7 = function2E;
                        z11 = z7;
                        z2Var4 = z2VarI;
                        modifier4 = modifier2;
                        i18 = i8;
                        kVar3 = kVar;
                    }
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1105472031, i18, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:190)");
                }
                zChanged = composerD.changed(e5Var.getLocale());
                objO3 = composerD.O();
                if (zChanged) {
                    if (e5Var instanceof i0) {
                        s0VarA = ((i0) e5Var).getCalendarModel();
                    } else {
                        s0VarA = v0.a(e5Var.getLocale());
                    }
                    objO3 = s0VarA;
                    composerD.I(objO3);
                } else {
                    if (e5Var instanceof i0) {
                        s0VarA = ((i0) e5Var).getCalendarModel();
                    } else {
                        s0VarA = v0.a(e5Var.getLocale());
                    }
                    objO3 = s0VarA;
                    composerD.I(objO3);
                }
                s0 s0Var15 = (s0) objO3;
                if (z11) {
                    composerD.v(-690551113);
                    bVarE = s1.v.e(-1483431603, true, new d(e5Var, z2Var4), composerD, 54);
                    composerD.t();
                } else {
                    composerD.v(-690163489);
                    composerD.t();
                    bVarE = null;
                }
                s1.b bVar15 = bVarE;
                j1.o oVar15 = j1.o.f17976a;
                TextStyle textStyleE15 = zh.e(oVar15.o(), composerD, 6);
                float fM15 = oVar15.m();
                androidx.compose.ui.focus.k kVar18 = kVar3;
                e eVar15 = new e(e5Var, s0Var15, e3Var3, z2Var4, kVar18);
                e3 e3Var18 = e3Var3;
                int i211115 = i18 >> 9;
                composer2 = composerD;
                H(modifier4, function7, function4, bVar15, z2Var4, textStyleE15, fM15, s1.v.e(-1346903698, true, eVar15, composerD, 54), composer2, ((i18 >> 3) & 14) | 14155776 | (i211115 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i211115 & 896) | ((i18 << 3) & 57344));
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                e3Var2 = e3Var18;
                kVar2 = kVar18;
                z9 = z11;
                modifier3 = modifier4;
                function5 = function7;
                z2Var3 = z2Var4;
            } else {
                composer2 = composerD;
                composer2.r();
                e3Var2 = e3Var;
                kVar2 = kVar;
                modifier3 = modifier2;
                z2Var3 = z2Var2;
                function5 = function2E;
                z9 = z7;
            }
            function6 = function4;
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.g3
                    public final Object invoke(Object obj, Object obj2) {
                        return n4.L(e5Var, modifier3, e3Var2, z2Var3, function5, function6, z9, kVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 1572864;
        z7 = z6;
        i15 = i7 & 128;
        if (i15 != 0) {
            i8 |= 12582912;
        } else if ((i6 & 12582912) == 0) {
            if (composerD.changed(kVar)) {
                i16 = 8388608;
            } else {
                i16 = 4194304;
            }
            i8 |= i16;
        }
        if ((i8 & 4793491) != 4793490) {
            z8 = true;
        } else {
            z8 = false;
        }
        if (composerD.g(z8, i8 & 1)) {
            composerD.S();
            if ((i6 & 1) != 0) {
                if (i20 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i7 & 4) != 0) {
                    objO2 = composerD.O();
                    if (objO2 == Composer.INSTANCE.a()) {
                        objO2 = d3.l(d3.f12943a, null, null, null, 7, null);
                        composerD.I(objO2);
                    }
                    e3Var3 = (e3) objO2;
                    i8 &= -897;
                } else {
                    e3Var3 = e3Var;
                }
                if ((i7 & 8) != 0) {
                    z2VarI = d3.f12943a.i(composerD, 6);
                    i8 &= -7169;
                } else {
                    z2VarI = z2Var2;
                }
                if (i9 != 0) {
                    z10 = true;
                    function2E = s1.v.e(1655706771, true, new b(e5Var, z2VarI), composerD, 54);
                    i17 = 54;
                } else {
                    z10 = true;
                    i17 = 54;
                }
                if (i11 != 0) {
                    function2E2 = s1.v.e(1439279037, z10, new c(e5Var, e3Var3, z2VarI), composerD, i17);
                } else {
                    function2E2 = function4;
                }
                if (i13 != 0) {
                    z7 = true;
                }
                if (i15 != 0) {
                    objO = composerD.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = new androidx.compose.ui.focus.k();
                        composerD.I(objO);
                    }
                    int i211116 = i8;
                    kVar3 = (androidx.compose.ui.focus.k) objO;
                    z11 = z7;
                    z2Var4 = z2VarI;
                    i18 = i211116;
                    function4 = function2E2;
                    function7 = function2E;
                    modifier4 = modifier2;
                } else {
                    function4 = function2E2;
                    function7 = function2E;
                    z11 = z7;
                    z2Var4 = z2VarI;
                    modifier4 = modifier2;
                    i18 = i8;
                    kVar3 = kVar;
                }
            } else {
                if (i20 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i7 & 4) != 0) {
                    objO2 = composerD.O();
                    if (objO2 == Composer.INSTANCE.a()) {
                        objO2 = d3.l(d3.f12943a, null, null, null, 7, null);
                        composerD.I(objO2);
                    }
                    e3Var3 = (e3) objO2;
                    i8 &= -897;
                } else {
                    e3Var3 = e3Var;
                }
                if ((i7 & 8) != 0) {
                    z2VarI = d3.f12943a.i(composerD, 6);
                    i8 &= -7169;
                } else {
                    z2VarI = z2Var2;
                }
                if (i9 != 0) {
                    z10 = true;
                    function2E = s1.v.e(1655706771, true, new b(e5Var, z2VarI), composerD, 54);
                    i17 = 54;
                } else {
                    z10 = true;
                    i17 = 54;
                }
                if (i11 != 0) {
                    function2E2 = s1.v.e(1439279037, z10, new c(e5Var, e3Var3, z2VarI), composerD, i17);
                } else {
                    function2E2 = function4;
                }
                if (i13 != 0) {
                    z7 = true;
                }
                if (i15 != 0) {
                    objO = composerD.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = new androidx.compose.ui.focus.k();
                        composerD.I(objO);
                    }
                    int i211117 = i8;
                    kVar3 = (androidx.compose.ui.focus.k) objO;
                    z11 = z7;
                    z2Var4 = z2VarI;
                    i18 = i211117;
                    function4 = function2E2;
                    function7 = function2E;
                    modifier4 = modifier2;
                } else {
                    function4 = function2E2;
                    function7 = function2E;
                    z11 = z7;
                    z2Var4 = z2VarI;
                    modifier4 = modifier2;
                    i18 = i8;
                    kVar3 = kVar;
                }
            }
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1105472031, i18, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:190)");
            }
            zChanged = composerD.changed(e5Var.getLocale());
            objO3 = composerD.O();
            if (zChanged) {
                if (e5Var instanceof i0) {
                    s0VarA = ((i0) e5Var).getCalendarModel();
                } else {
                    s0VarA = v0.a(e5Var.getLocale());
                }
                objO3 = s0VarA;
                composerD.I(objO3);
            } else {
                if (e5Var instanceof i0) {
                    s0VarA = ((i0) e5Var).getCalendarModel();
                } else {
                    s0VarA = v0.a(e5Var.getLocale());
                }
                objO3 = s0VarA;
                composerD.I(objO3);
            }
            s0 s0Var16 = (s0) objO3;
            if (z11) {
                composerD.v(-690551113);
                bVarE = s1.v.e(-1483431603, true, new d(e5Var, z2Var4), composerD, 54);
                composerD.t();
            } else {
                composerD.v(-690163489);
                composerD.t();
                bVarE = null;
            }
            s1.b bVar16 = bVarE;
            j1.o oVar16 = j1.o.f17976a;
            TextStyle textStyleE16 = zh.e(oVar16.o(), composerD, 6);
            float fM16 = oVar16.m();
            androidx.compose.ui.focus.k kVar19 = kVar3;
            e eVar16 = new e(e5Var, s0Var16, e3Var3, z2Var4, kVar19);
            e3 e3Var19 = e3Var3;
            int i211118 = i18 >> 9;
            composer2 = composerD;
            H(modifier4, function7, function4, bVar16, z2Var4, textStyleE16, fM16, s1.v.e(-1346903698, true, eVar16, composerD, 54), composer2, ((i18 >> 3) & 14) | 14155776 | (i211118 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i211118 & 896) | ((i18 << 3) & 57344));
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            e3Var2 = e3Var19;
            kVar2 = kVar19;
            z9 = z11;
            modifier3 = modifier4;
            function5 = function7;
            z2Var3 = z2Var4;
        } else {
            composer2 = composerD;
            composer2.r();
            e3Var2 = e3Var;
            kVar2 = kVar;
            modifier3 = modifier2;
            z2Var3 = z2Var2;
            function5 = function2E;
            z9 = z7;
        }
        function6 = function4;
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.g3
                public final Object invoke(Object obj, Object obj2) {
                    return n4.L(e5Var, modifier3, e3Var2, z2Var3, function5, function6, z9, kVar2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit L(e5 e5Var, Modifier modifier, e3 e3Var, z2 z2Var, Function2 function2, Function2 function3, boolean z6, androidx.compose.ui.focus.k kVar, int i6, int i7, Composer composer, int i8) throws NoWhenBranchMatchedException {
        K(e5Var, modifier, e3Var, z2Var, function2, function3, z6, kVar, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void M(final Long l6, final long j6, final Function1<? super Long, Unit> function1, final Function1<? super Long, Unit> function2, final s0 s0Var, final IntRange intRange, final e3 e3Var, final wb wbVar, final z2 z2Var, Composer composer, final int i6) throws NoWhenBranchMatchedException {
        int i7;
        Composer composerD = composer.D(-434467002);
        if ((i6 & 6) == 0) {
            i7 = (composerD.changed(l6) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= composerD.A(j6) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= composerD.R(function1) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i7 |= composerD.R(function2) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            i7 |= composerD.R(s0Var) ? 16384 : 8192;
        }
        if ((196608 & i6) == 0) {
            i7 |= composerD.R(intRange) ? 131072 : 65536;
        }
        if ((1572864 & i6) == 0) {
            i7 |= (2097152 & i6) == 0 ? composerD.changed(e3Var) : composerD.R(e3Var) ? 1048576 : 524288;
        }
        if ((12582912 & i6) == 0) {
            i7 |= composerD.changed(wbVar) ? 8388608 : 4194304;
        }
        if ((100663296 & i6) == 0) {
            i7 |= composerD.changed(z2Var) ? 67108864 : 33554432;
        }
        if (composerD.g((38347923 & i7) != 38347922, i7 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-434467002, i7, -1, "androidx.compose.material3.DatePickerContent (DatePicker.kt:1537)");
            }
            CalendarMonth calendarMonthH = s0Var.h(j6);
            int iCoerceAtLeast = RangesKt.coerceAtLeast(calendarMonthH.f(intRange), 0);
            final LazyListState lazyListStateC = androidx.compose.foundation.lazy.b.c(iCoerceAtLeast, 0, composerD, 0, 2);
            Integer numValueOf = Integer.valueOf(iCoerceAtLeast);
            boolean zChanged = composerD.changed(lazyListStateC) | composerD.z(iCoerceAtLeast);
            Object objO = composerD.O();
            if (zChanged || objO == Composer.INSTANCE.a()) {
                objO = new f(lazyListStateC, iCoerceAtLeast, null);
                composerD.I(objO);
            }
            p008k1.Function0.g(numValueOf, (Function2) objO, composerD, 0);
            Object objO2 = composerD.O();
            Composer.Companion companion = Composer.INSTANCE;
            if (objO2 == companion.a()) {
                objO2 = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                composerD.I(objO2);
            }
            final p0 p0Var = (p0) objO2;
            Object[] objArr = new Object[0];
            Object objO3 = composerD.O();
            if (objO3 == companion.a()) {
                objO3 = new Function0() { // from class: g1.l3
                    public final Object invoke() {
                        return n4.N();
                    }
                };
                composerD.I(objO3);
            }
            final o1 o1Var = (o1) u1.h.g(objArr, (Function0) objO3, composerD, 48);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            androidx.compose.foundation.layout.i iVar = androidx.compose.foundation.layout.i.f3440a;
            androidx.compose.foundation.layout.i.m mVarK = iVar.k();
            y1.e.Companion companion3 = y1.e.INSTANCE;
            d0 d0VarA = b0.a(mVarK, companion3.k(), composerD, 0);
            int iA = p008k1.g.a(composerD, 0);
            c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, companion2);
            w2.g.Companion companion4 = w2.g.INSTANCE;
            int i8 = i7;
            Function0<w2.g> function0A = companion4.a();
            if (composerD.E() == null) {
                p008k1.g.d();
            }
            composerD.n();
            if (composerD.getInserting()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarA, companion4.e());
            q3.b(composerA, c0VarI, companion4.g());
            Function2<w2.g, Integer, Unit> function2B = companion4.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE, companion4.f());
            f0 f0Var = f0.f3379a;
            float f6 = f14109c;
            Modifier modifierP = o2.p(companion2, f6, 0.0f, 2, null);
            boolean canScrollForward = lazyListStateC.getCanScrollForward();
            boolean canScrollBackward = lazyListStateC.getCanScrollBackward();
            boolean zO = O(o1Var);
            String strA = e3Var.a(Long.valueOf(j6), s0Var.getLocale());
            if (strA == null) {
                strA = "-";
            }
            boolean zR = composerD.R(p0Var) | composerD.changed(lazyListStateC);
            String str = strA;
            Object objO4 = composerD.O();
            if (zR || objO4 == companion.a()) {
                objO4 = new Function0() { // from class: g1.m3
                    public final Object invoke() {
                        return n4.Q(p0Var, lazyListStateC);
                    }
                };
                composerD.I(objO4);
            }
            Function0 function0 = (Function0) objO4;
            boolean zR2 = composerD.R(p0Var) | composerD.changed(lazyListStateC);
            Object objO5 = composerD.O();
            if (zR2 || objO5 == companion.a()) {
                objO5 = new Function0() { // from class: g1.n3
                    public final Object invoke() {
                        return n4.R(p0Var, lazyListStateC);
                    }
                };
                composerD.I(objO5);
            }
            Function0 function3 = (Function0) objO5;
            boolean zChanged2 = composerD.changed(o1Var);
            Object objO6 = composerD.O();
            if (zChanged2 || objO6 == companion.a()) {
                objO6 = new Function0() { // from class: g1.o3
                    public final Object invoke() {
                        return n4.S(o1Var);
                    }
                };
                composerD.I(objO6);
            }
            Function0 function4 = (Function0) objO6;
            int i9 = i8 & 234881024;
            i0(modifierP, canScrollForward, canScrollBackward, zO, str, function0, function3, function4, z2Var, composerD, i9 | 6);
            d0 d0VarI = androidx.compose.foundation.layout.p.i(companion3.o(), false);
            int iA2 = p008k1.g.a(composerD, 0);
            c0 c0VarI2 = composerD.i();
            Modifier modifierE2 = androidx.compose.ui.c.e(composerD, companion2);
            Function0<w2.g> function0A2 = companion4.a();
            if (composerD.E() == null) {
                p008k1.g.d();
            }
            composerD.n();
            if (composerD.getInserting()) {
                composerD.V(function0A2);
            } else {
                composerD.j();
            }
            Composer composerA2 = q3.a(composerD);
            q3.b(composerA2, d0VarI, companion4.e());
            q3.b(composerA2, c0VarI2, companion4.g());
            Function2<w2.g, Integer, Unit> function2B2 = companion4.b();
            if (composerA2.getInserting() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iA2))) {
                composerA2.I(Integer.valueOf(iA2));
                composerA2.e(Integer.valueOf(iA2), function2B2);
            }
            q3.b(composerA2, modifierE2, companion4.f());
            androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.f3649a;
            Modifier modifierP2 = o2.p(companion2, f6, 0.0f, 2, null);
            d0 d0VarA2 = b0.a(iVar.k(), companion3.k(), composerD, 0);
            int iA3 = p008k1.g.a(composerD, 0);
            c0 c0VarI3 = composerD.i();
            Modifier modifierE3 = androidx.compose.ui.c.e(composerD, modifierP2);
            Function0<w2.g> function0A3 = companion4.a();
            if (composerD.E() == null) {
                p008k1.g.d();
            }
            composerD.n();
            if (composerD.getInserting()) {
                composerD.V(function0A3);
            } else {
                composerD.j();
            }
            Composer composerA3 = q3.a(composerD);
            q3.b(composerA3, d0VarA2, companion4.e());
            q3.b(composerA3, c0VarI3, companion4.g());
            Function2<w2.g, Integer, Unit> function2B3 = companion4.b();
            if (composerA3.getInserting() || !Intrinsics.areEqual(composerA3.O(), Integer.valueOf(iA3))) {
                composerA3.I(Integer.valueOf(iA3));
                composerA3.e(Integer.valueOf(iA3), function2B3);
            }
            q3.b(composerA3, modifierE3, companion4.f());
            t0(z2Var, s0Var, composerD, ((i8 >> 24) & 14) | ((i8 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA));
            b0(lazyListStateC, l6, function1, function2, s0Var, intRange, e3Var, wbVar, z2Var, composerD, ((i8 << 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i8 & 896) | (i8 & 7168) | (57344 & i8) | (458752 & i8) | (3670016 & i8) | (i8 & 29360128) | i9);
            composerD.l();
            a0 a0Var = a0.DefaultEffects;
            h0 h0VarB = n9.b(a0Var, composerD, 6);
            h0 h0VarB2 = n9.b(a0.FastEffects, composerD, 6);
            h0 h0VarB3 = n9.b(a0Var, composerD, 6);
            p010y.d.g(O(o1Var), c2.e.b(companion2), androidx.compose.animation.f.m(h0VarB3, null, false, null, 14, null).c(androidx.compose.animation.f.n(h0VarB, 0.6f)), androidx.compose.animation.f.y(h0VarB3, null, false, null, 14, null).c(androidx.compose.animation.f.q(h0VarB2, 0.0f, 2, null)), null, s1.v.e(1193716082, true, new i(j6, o1Var, p0Var, lazyListStateC, intRange, calendarMonthH, wbVar, s0Var, z2Var), composerD, 54), composerD, 196656, 16);
            composerD = composerD;
            composerD.l();
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.p3
                public final Object invoke(Object obj, Object obj2) {
                    return n4.T(l6, j6, function1, function2, s0Var, intRange, e3Var, wbVar, z2Var, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o1 N() {
        return k0.d(Boolean.FALSE, null, 2, null);
    }

    private static final String N0(boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, Composer composer, int i6) {
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(502032503, i6, -1, "androidx.compose.material3.dayContentDescription (DatePicker.kt:1972)");
        }
        StringBuilder sb = new StringBuilder();
        if (z6) {
            composer.v(974450583);
            if (z8) {
                composer.v(1416909399);
                a2.Companion companion = a2.INSTANCE;
                sb.append(b2.b(a2.a(ra.C), composer, 0));
                composer.t();
            } else if (z9) {
                composer.v(1416913397);
                a2.Companion companion2 = a2.INSTANCE;
                sb.append(b2.b(a2.a(ra.B), composer, 0));
                composer.t();
            } else if (z10) {
                composer.v(1416917332);
                a2.Companion companion3 = a2.INSTANCE;
                sb.append(b2.b(a2.a(ra.A), composer, 0));
                composer.t();
            } else {
                composer.v(974832875);
                composer.t();
            }
            composer.t();
        } else {
            composer.v(974838827);
            composer.t();
        }
        if (z7) {
            composer.v(1416920485);
            if (sb.length() > 0) {
                sb.append(", ");
            }
            a2.Companion companion4 = a2.INSTANCE;
            sb.append(b2.b(a2.a(ra.f14711y), composer, 0));
            composer.t();
        } else {
            composer.v(975029291);
            composer.t();
        }
        String string = sb.length() == 0 ? null : sb.toString();
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean O(o1<Boolean> o1Var) {
        return o1Var.getValue().booleanValue();
    }

    public static final float O0() {
        return f14109c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P(o1<Boolean> o1Var, boolean z6) {
        o1Var.setValue(Boolean.valueOf(z6));
    }

    public static final r2 P0() {
        return f14110d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Q(p0 p0Var, LazyListState lazyListState) {
        kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new g(lazyListState, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    public static final float Q0() {
        return f14107a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit R(p0 p0Var, LazyListState lazyListState) {
        kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new h(lazyListState, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    public static final int R0(IntRange intRange) {
        return ((intRange.getLast() - intRange.getFirst()) + 1) * 12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit S(o1 o1Var) {
        P(o1Var, !O(o1Var));
        return Unit.INSTANCE;
    }

    public static final e5 S0(Long l6, Long l7, IntRange intRange, int i6, wb wbVar, Composer composer, int i7, int i8) {
        if ((i8 & 1) != 0) {
            l6 = null;
        }
        final Long l8 = l6;
        final Long l9 = (i8 & 2) != 0 ? l8 : l7;
        if ((i8 & 4) != 0) {
            intRange = d3.f12943a.o();
        }
        final IntRange intRange2 = intRange;
        if ((i8 & 8) != 0) {
            i6 = x5.INSTANCE.b();
        }
        final int i9 = i6;
        if ((i8 & 16) != 0) {
            wbVar = d3.f12943a.m();
        }
        final wb wbVar2 = wbVar;
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(2065763010, i7, -1, "androidx.compose.material3.rememberDatePickerState (DatePicker.kt:373)");
        }
        final Locale localeA = a1.a(composer, 0);
        Object[] objArr = new Object[0];
        z<h5, Object> zVarC = h5.INSTANCE.c(wbVar2, localeA);
        boolean z6 = true;
        boolean zR = ((((i7 & 14) ^ 6) > 4 && composer.changed(l8)) || (i7 & 6) == 4) | ((((i7 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) ^ 48) > 32 && composer.changed(l9)) || (i7 & 48) == 32) | composer.R(intRange2) | ((((i7 & 7168) ^ 3072) > 2048 && composer.z(i9)) || (i7 & 3072) == 2048);
        if ((((57344 & i7) ^ 24576) <= 16384 || !composer.changed(wbVar2)) && (i7 & 24576) != 16384) {
            z6 = false;
        }
        boolean zR2 = zR | z6 | composer.R(localeA);
        Object objO = composer.O();
        if (zR2 || objO == Composer.INSTANCE.a()) {
            Object obj = new Function0() { // from class: g1.r3
                public final Object invoke() {
                    return n4.T0(l8, l9, intRange2, i9, wbVar2, localeA);
                }
            };
            composer.I(obj);
            objO = obj;
        }
        h5 h5Var = (h5) u1.h.i(objArr, zVarC, (Function0) objO, composer, 0);
        h5Var.j(wbVar2);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return h5Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit T(Long l6, long j6, Function1 function1, Function1 function2, s0 s0Var, IntRange intRange, e3 e3Var, wb wbVar, z2 z2Var, int i6, Composer composer, int i7) throws NoWhenBranchMatchedException {
        M(l6, j6, function1, function2, s0Var, intRange, e3Var, wbVar, z2Var, composer, k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h5 T0(Long l6, Long l7, IntRange intRange, int i6, wb wbVar, Locale locale) {
        return new h5(l6, l7, intRange, i6, wbVar, locale, null);
    }

    public static final void U(final Modifier modifier, final Function2<? super Composer, ? super Integer, Unit> function2, final long j6, final long j7, final float f6, final Function2<? super Composer, ? super Integer, Unit> function3, Composer composer, final int i6) {
        int i7;
        Composer composerD = composer.D(2020490761);
        if ((i6 & 6) == 0) {
            i7 = (composerD.changed(modifier) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= composerD.R(function2) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= composerD.A(j6) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i7 |= composerD.A(j7) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            i7 |= composerD.x(f6) ? 16384 : 8192;
        }
        if ((196608 & i6) == 0) {
            i7 |= composerD.R(function3) ? 131072 : 65536;
        }
        if (composerD.g((74899 & i7) != 74898, i7 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(2020490761, i7, -1, "androidx.compose.material3.DatePickerHeader (DatePicker.kt:1677)");
            }
            Modifier modifierThen = g3.h(modifier, 0.0f, 1, null).then(function2 != null ? g3.b(Modifier.INSTANCE, 0.0f, f6, 1, null) : Modifier.INSTANCE);
            d0 d0VarA = b0.a(androidx.compose.foundation.layout.i.f3440a.h(), y1.e.INSTANCE.k(), composerD, 6);
            int iA = p008k1.g.a(composerD, 0);
            c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierThen);
            w2.g.Companion companion = w2.g.INSTANCE;
            Function0<w2.g> function0A = companion.a();
            if (composerD.E() == null) {
                p008k1.g.d();
            }
            composerD.n();
            if (composerD.getInserting()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarA, companion.e());
            q3.b(composerA, c0VarI, companion.g());
            Function2<w2.g, Integer, Unit> function2B = companion.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE, companion.f());
            f0 f0Var = f0.f3379a;
            if (function2 != null) {
                composerD.v(396894187);
                z1.b(j6, zh.e(j1.o.f17976a.q(), composerD, 6), s1.v.e(1344395458, true, new j(function2), composerD, 54), composerD, ((i7 >> 6) & 14) | 384);
                composerD.t();
            } else {
                composerD.v(397163267);
                composerD.t();
            }
            p008k1.b0.c(n2.a().d(i0.l(j7)), function3, composerD, h2.f19058i | ((i7 >> 12) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA));
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.h4
                public final Object invoke(Object obj, Object obj2) {
                    return n4.V(modifier, function2, j6, j7, f6, function3, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Object U0(final LazyListState lazyListState, Function1<? super Long, Unit> function1, s0 s0Var, IntRange intRange, Continuation<? super Unit> continuation) {
        Object objCollect = androidx.compose.runtime.d0.p(new Function0() { // from class: g1.y3
            public final Object invoke() {
                return Integer.valueOf(n4.V0(lazyListState));
            }
        }).collect(new w(lazyListState, function1, s0Var, intRange), continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit V(Modifier modifier, Function2 function2, long j6, long j7, float f6, Function2 function3, int i6, Composer composer, int i7) {
        U(modifier, function2, j6, j7, f6, function3, composer, k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int V0(LazyListState lazyListState) {
        return lazyListState.getFirstVisibleItemIndex();
    }

    private static final void W(final String str, final Modifier modifier, final boolean z6, final Function0<Unit> function0, final boolean z7, final boolean z8, final boolean z9, final boolean z10, final String str2, final z2 z2Var, Composer composer, final int i6) {
        int i7;
        boolean z11;
        boolean z12;
        boolean z13;
        z2 z2Var2;
        Composer composerD = composer.D(-945355136);
        if ((i6 & 6) == 0) {
            i7 = (composerD.changed(str) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= composerD.changed(modifier) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= composerD.w(z6) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i7 |= composerD.R(function0) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            z11 = z7;
            i7 |= composerD.w(z11) ? 16384 : 8192;
        } else {
            z11 = z7;
        }
        if ((196608 & i6) == 0) {
            z12 = z8;
            i7 |= composerD.w(z12) ? 131072 : 65536;
        } else {
            z12 = z8;
        }
        if ((1572864 & i6) == 0) {
            i7 |= composerD.w(z9) ? 1048576 : 524288;
        }
        if ((12582912 & i6) == 0) {
            z13 = z10;
            i7 |= composerD.w(z13) ? 8388608 : 4194304;
        } else {
            z13 = z10;
        }
        if ((100663296 & i6) == 0) {
            i7 |= composerD.changed(str2) ? 67108864 : 33554432;
        }
        if ((805306368 & i6) == 0) {
            z2Var2 = z2Var;
            i7 |= composerD.changed(z2Var2) ? 536870912 : 268435456;
        } else {
            z2Var2 = z2Var;
        }
        if (composerD.g((306783379 & i7) != 306783378, i7 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-945355136, i7, -1, "androidx.compose.material3.Day (DatePicker.kt:2003)");
            }
            boolean z14 = (234881024 & i7) == 67108864;
            Object objO = composerD.O();
            if (z14 || objO == Composer.INSTANCE.a()) {
                objO = new Function1() { // from class: g1.b4
                    public final Object invoke(Object obj) {
                        return n4.X(str2, (p004d3.f0) obj);
                    }
                };
                composerD.I(objO);
            }
            Modifier modifierE = p004d3.u.e(modifier, true, (Function1) objO);
            j1.o oVar = j1.o.f17976a;
            int i8 = i7 >> 6;
            pd.d(z6, function0, modifierE, z8, bc.i(oVar.d(), composerD, 6), z2Var2.d(z6, z12, z11, composerD, (i8 & 14) | ((i7 >> 12) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i8 & 896) | ((i7 >> 18) & 7168)).getValue().getValue(), 0L, 0.0f, 0.0f, (!z9 || z6) ? null : androidx.compose.foundation.u.a(oVar.j(), z2Var.getTodayDateBorderColor()), null, s1.v.e(1126347158, true, new k(str, z2Var, z9, z6, z13, z8), composerD, 54), composerD, i8 & 7294, 48, 1472);
            composerD = composerD;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.d4
                public final Object invoke(Object obj, Object obj2) {
                    return n4.Y(str, modifier, z6, function0, z7, z8, z9, z10, str2, z2Var, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit X(String str, p004d3.f0 f0Var) {
        p004d3.d0.t0(f0Var, new g3.e(str, null, 2, null));
        p004d3.d0.m0(f0Var, p004d3.j.INSTANCE.a());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Y(String str, Modifier modifier, boolean z6, Function0 function0, boolean z7, boolean z8, boolean z9, boolean z10, String str2, z2 z2Var, int i6, Composer composer, int i7) {
        W(str, modifier, z6, function0, z7, z8, z9, z10, str2, z2Var, composer, k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    public static final void Z(final Modifier modifier, final int i6, final Function1<? super x5, Unit> function1, final z2 z2Var, Composer composer, final int i7) {
        int i8;
        Composer composerD = composer.D(-1461252485);
        if ((i7 & 6) == 0) {
            i8 = (composerD.changed(modifier) ? 4 : 2) | i7;
        } else {
            i8 = i7;
        }
        if ((i7 & 48) == 0) {
            i8 |= composerD.z(i6) ? 32 : 16;
        }
        if ((i7 & 384) == 0) {
            i8 |= composerD.R(function1) ? 256 : 128;
        }
        if ((i7 & 3072) == 0) {
            i8 |= composerD.changed(z2Var) ? 2048 : 1024;
        }
        if (composerD.g((i8 & 1171) != 1170, i8 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1461252485, i8, -1, "androidx.compose.material3.DisplayModeToggleButton (DatePicker.kt:1406)");
            }
            p008k1.b0.c(n2.a().d(i0.l(z2Var.getHeadlineContentColor())), s1.v.e(-1734512197, true, new l(i6, function1, modifier), composerD, 54), composerD, h2.f19058i | 48);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.l4
                public final Object invoke(Object obj, Object obj2) {
                    return n4.a0(modifier, i6, function1, z2Var, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit a0(Modifier modifier, int i6, Function1 function1, z2 z2Var, int i7, Composer composer, int i8) {
        Z(modifier, i6, function1, z2Var, composer, k2.a(i7 | 1));
        return Unit.INSTANCE;
    }

    private static final void b0(LazyListState lazyListState, final Long l6, final Function1<? super Long, Unit> function1, final Function1<? super Long, Unit> function2, final s0 s0Var, final IntRange intRange, final e3 e3Var, final wb wbVar, final z2 z2Var, Composer composer, final int i6) {
        int i7;
        Long l7;
        Function1<? super Long, Unit> function3;
        wb wbVar2;
        z2 z2Var2;
        Object nVar;
        final LazyListState lazyListState2 = lazyListState;
        Composer composerD = composer.D(-1994757941);
        if ((i6 & 6) == 0) {
            i7 = (composerD.changed(lazyListState2) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            l7 = l6;
            i7 |= composerD.changed(l7) ? 32 : 16;
        } else {
            l7 = l6;
        }
        if ((i6 & 384) == 0) {
            function3 = function1;
            i7 |= composerD.R(function3) ? 256 : 128;
        } else {
            function3 = function1;
        }
        if ((i6 & 3072) == 0) {
            i7 |= composerD.R(function2) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            i7 |= composerD.R(s0Var) ? 16384 : 8192;
        }
        if ((196608 & i6) == 0) {
            i7 |= composerD.R(intRange) ? 131072 : 65536;
        }
        if ((1572864 & i6) == 0) {
            i7 |= (2097152 & i6) == 0 ? composerD.changed(e3Var) : composerD.R(e3Var) ? 1048576 : 524288;
        }
        if ((12582912 & i6) == 0) {
            wbVar2 = wbVar;
            i7 |= composerD.changed(wbVar2) ? 8388608 : 4194304;
        } else {
            wbVar2 = wbVar;
        }
        if ((100663296 & i6) == 0) {
            z2Var2 = z2Var;
            i7 |= composerD.changed(z2Var2) ? 67108864 : 33554432;
        } else {
            z2Var2 = z2Var;
        }
        if (composerD.g((38347923 & i7) != 38347922, i7 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1994757941, i7, -1, "androidx.compose.material3.HorizontalMonthsList (DatePicker.kt:1711)");
            }
            CalendarDate calendarDateJ = s0Var.j();
            boolean zChanged = composerD.changed(intRange);
            Object objO = composerD.O();
            if (zChanged || objO == Composer.INSTANCE.a()) {
                objO = s0Var.g(intRange.getFirst(), 1);
                composerD.I(objO);
            }
            int i8 = i7;
            af.e(zh.e(j1.o.f17976a.f(), composerD, 6), s1.v.e(1504086906, true, new m(lazyListState2, intRange, s0Var, (CalendarMonth) objO, function3, calendarDateJ, l7, e3Var, wbVar2, z2Var2), composerD, 54), composerD, 48);
            int i9 = i8 & 14;
            boolean zR = (i9 == 4) | ((i8 & 7168) == 2048) | composerD.R(s0Var) | composerD.R(intRange);
            Object objO2 = composerD.O();
            if (zR || objO2 == Composer.INSTANCE.a()) {
                lazyListState2 = lazyListState;
                nVar = new n(lazyListState2, function2, s0Var, intRange, null);
                composerD.I(nVar);
            } else {
                nVar = objO2;
                lazyListState2 = lazyListState;
            }
            p008k1.Function0.g(lazyListState2, (Function2) nVar, composerD, i9);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.v3
                public final Object invoke(Object obj, Object obj2) {
                    return n4.c0(lazyListState2, l6, function1, function2, s0Var, intRange, e3Var, wbVar, z2Var, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c0(LazyListState lazyListState, Long l6, Function1 function1, Function1 function2, s0 s0Var, IntRange intRange, e3 e3Var, wb wbVar, z2 z2Var, int i6, Composer composer, int i7) {
        b0(lazyListState, l6, function1, function2, s0Var, intRange, e3Var, wbVar, z2Var, composer, k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:27:0x004d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0051  */
    /* JADX WARN: Code duplicated, block: B:31:0x0057  */
    /* JADX WARN: Code duplicated, block: B:32:0x005a  */
    /* JADX WARN: Code duplicated, block: B:36:0x0061  */
    /* JADX WARN: Code duplicated, block: B:38:0x0066  */
    /* JADX WARN: Code duplicated, block: B:40:0x006a  */
    /* JADX WARN: Code duplicated, block: B:42:0x0072  */
    /* JADX WARN: Code duplicated, block: B:43:0x0075  */
    /* JADX WARN: Code duplicated, block: B:47:0x007c  */
    /* JADX WARN: Code duplicated, block: B:49:0x0081  */
    /* JADX WARN: Code duplicated, block: B:51:0x0085  */
    /* JADX WARN: Code duplicated, block: B:53:0x008d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0090  */
    /* JADX WARN: Code duplicated, block: B:58:0x009a  */
    /* JADX WARN: Code duplicated, block: B:59:0x009c  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:64:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:67:0x00af  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:73:0x0110  */
    /* JADX WARN: Code duplicated, block: B:75:0x0116  */
    /* JADX WARN: Code duplicated, block: B:78:0x0121  */
    /* JADX WARN: Code duplicated, block: B:80:? A[RETURN, SYNTHETIC] */
    public static final void d0(final Function0<Unit> function0, final j2.d dVar, final String str, Modifier modifier, boolean z6, Composer composer, final int i6, final int i7) {
        Function0<Unit> function1;
        int i8;
        j2.d dVar2;
        int i9;
        int i10;
        Modifier modifier2;
        int i11;
        int i12;
        boolean z7;
        int i13;
        boolean z8;
        final Modifier modifier3;
        final boolean z9;
        d3 d3VarF;
        Modifier modifier4;
        boolean z10;
        Composer composerD = composer.D(-368059805);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
            function1 = function0;
        } else if ((i6 & 6) == 0) {
            function1 = function0;
            i8 = (composerD.R(function1) ? 4 : 2) | i6;
        } else {
            function1 = function0;
            i8 = i6;
        }
        if ((i7 & 2) == 0) {
            if ((i6 & 48) == 0) {
                dVar2 = dVar;
                i8 |= composerD.changed(dVar2) ? 32 : 16;
            }
            if ((i7 & 4) != 0) {
                i8 |= 384;
            } else if ((i6 & 384) == 0) {
                if (composerD.changed(str)) {
                    i9 = 256;
                } else {
                    i9 = 128;
                }
                i8 |= i9;
            }
            i10 = i7 & 8;
            if (i10 != 0) {
                if ((i6 & 3072) == 0) {
                    modifier2 = modifier;
                    if (composerD.changed(modifier2)) {
                        i11 = 2048;
                    } else {
                        i11 = 1024;
                    }
                    i8 |= i11;
                }
                i12 = i7 & 16;
                if (i12 != 0) {
                    if ((i6 & 24576) == 0) {
                        z7 = z6;
                        if (composerD.w(z7)) {
                            i13 = 16384;
                        } else {
                            i13 = 8192;
                        }
                        i8 |= i13;
                    }
                    if ((i8 & 9363) != 9362) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (composerD.g(z8, i8 & 1)) {
                        if (i10 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i12 != 0) {
                            z10 = true;
                        } else {
                            z10 = z7;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-368059805, i8, -1, "androidx.compose.material3.IconButtonWithTooltip (DatePicker.kt:2279)");
                        }
                        Modifier modifier5 = modifier4;
                        boolean z11 = z10;
                        jh.j(ch.f12918a.e(ah.INSTANCE.a(), 0.0f, composerD, 390, 2), s1.v.e(-456272562, true, new o(str), composerD, 54), jh.v(false, false, null, composerD, 0, 7), null, null, false, false, false, s1.v.e(-1124908186, true, new p(function1, modifier5, z11, dVar2, str), composerD, 54), composerD, 100663344, 248);
                        composerD = composerD;
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier3 = modifier5;
                        z9 = z11;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        z9 = z7;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.q3
                            public final Object invoke(Object obj, Object obj2) {
                                return n4.e0(function0, dVar, str, modifier3, z9, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 24576;
                z7 = z6;
                if ((i8 & 9363) != 9362) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i8 & 1)) {
                    if (i10 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i12 != 0) {
                        z10 = true;
                    } else {
                        z10 = z7;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-368059805, i8, -1, "androidx.compose.material3.IconButtonWithTooltip (DatePicker.kt:2279)");
                    }
                    Modifier modifier6 = modifier4;
                    boolean z12 = z10;
                    jh.j(ch.f12918a.e(ah.INSTANCE.a(), 0.0f, composerD, 390, 2), s1.v.e(-456272562, true, new o(str), composerD, 54), jh.v(false, false, null, composerD, 0, 7), null, null, false, false, false, s1.v.e(-1124908186, true, new p(function1, modifier6, z12, dVar2, str), composerD, 54), composerD, 100663344, 248);
                    composerD = composerD;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier6;
                    z9 = z12;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    z9 = z7;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.q3
                        public final Object invoke(Object obj, Object obj2) {
                            return n4.e0(function0, dVar, str, modifier3, z9, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 3072;
            modifier2 = modifier;
            i12 = i7 & 16;
            if (i12 != 0) {
                if ((i6 & 24576) == 0) {
                    z7 = z6;
                    if (composerD.w(z7)) {
                        i13 = 16384;
                    } else {
                        i13 = 8192;
                    }
                    i8 |= i13;
                }
                if ((i8 & 9363) != 9362) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i8 & 1)) {
                    if (i10 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i12 != 0) {
                        z10 = true;
                    } else {
                        z10 = z7;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-368059805, i8, -1, "androidx.compose.material3.IconButtonWithTooltip (DatePicker.kt:2279)");
                    }
                    Modifier modifier7 = modifier4;
                    boolean z13 = z10;
                    jh.j(ch.f12918a.e(ah.INSTANCE.a(), 0.0f, composerD, 390, 2), s1.v.e(-456272562, true, new o(str), composerD, 54), jh.v(false, false, null, composerD, 0, 7), null, null, false, false, false, s1.v.e(-1124908186, true, new p(function1, modifier7, z13, dVar2, str), composerD, 54), composerD, 100663344, 248);
                    composerD = composerD;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier7;
                    z9 = z13;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    z9 = z7;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.q3
                        public final Object invoke(Object obj, Object obj2) {
                            return n4.e0(function0, dVar, str, modifier3, z9, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 24576;
            z7 = z6;
            if ((i8 & 9363) != 9362) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i8 & 1)) {
                if (i10 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (i12 != 0) {
                    z10 = true;
                } else {
                    z10 = z7;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-368059805, i8, -1, "androidx.compose.material3.IconButtonWithTooltip (DatePicker.kt:2279)");
                }
                Modifier modifier8 = modifier4;
                boolean z14 = z10;
                jh.j(ch.f12918a.e(ah.INSTANCE.a(), 0.0f, composerD, 390, 2), s1.v.e(-456272562, true, new o(str), composerD, 54), jh.v(false, false, null, composerD, 0, 7), null, null, false, false, false, s1.v.e(-1124908186, true, new p(function1, modifier8, z14, dVar2, str), composerD, 54), composerD, 100663344, 248);
                composerD = composerD;
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier3 = modifier8;
                z9 = z14;
            } else {
                composerD.r();
                modifier3 = modifier2;
                z9 = z7;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.q3
                    public final Object invoke(Object obj, Object obj2) {
                        return n4.e0(function0, dVar, str, modifier3, z9, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 48;
        dVar2 = dVar;
        if ((i7 & 4) != 0) {
            i8 |= 384;
        } else if ((i6 & 384) == 0) {
            if (composerD.changed(str)) {
                i9 = 256;
            } else {
                i9 = 128;
            }
            i8 |= i9;
        }
        i10 = i7 & 8;
        if (i10 != 0) {
            if ((i6 & 3072) == 0) {
                modifier2 = modifier;
                if (composerD.changed(modifier2)) {
                    i11 = 2048;
                } else {
                    i11 = 1024;
                }
                i8 |= i11;
            }
            i12 = i7 & 16;
            if (i12 != 0) {
                if ((i6 & 24576) == 0) {
                    z7 = z6;
                    if (composerD.w(z7)) {
                        i13 = 16384;
                    } else {
                        i13 = 8192;
                    }
                    i8 |= i13;
                }
                if ((i8 & 9363) != 9362) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i8 & 1)) {
                    if (i10 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i12 != 0) {
                        z10 = true;
                    } else {
                        z10 = z7;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-368059805, i8, -1, "androidx.compose.material3.IconButtonWithTooltip (DatePicker.kt:2279)");
                    }
                    Modifier modifier9 = modifier4;
                    boolean z15 = z10;
                    jh.j(ch.f12918a.e(ah.INSTANCE.a(), 0.0f, composerD, 390, 2), s1.v.e(-456272562, true, new o(str), composerD, 54), jh.v(false, false, null, composerD, 0, 7), null, null, false, false, false, s1.v.e(-1124908186, true, new p(function1, modifier9, z15, dVar2, str), composerD, 54), composerD, 100663344, 248);
                    composerD = composerD;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier9;
                    z9 = z15;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    z9 = z7;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.q3
                        public final Object invoke(Object obj, Object obj2) {
                            return n4.e0(function0, dVar, str, modifier3, z9, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 24576;
            z7 = z6;
            if ((i8 & 9363) != 9362) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i8 & 1)) {
                if (i10 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (i12 != 0) {
                    z10 = true;
                } else {
                    z10 = z7;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-368059805, i8, -1, "androidx.compose.material3.IconButtonWithTooltip (DatePicker.kt:2279)");
                }
                Modifier modifier10 = modifier4;
                boolean z16 = z10;
                jh.j(ch.f12918a.e(ah.INSTANCE.a(), 0.0f, composerD, 390, 2), s1.v.e(-456272562, true, new o(str), composerD, 54), jh.v(false, false, null, composerD, 0, 7), null, null, false, false, false, s1.v.e(-1124908186, true, new p(function1, modifier10, z16, dVar2, str), composerD, 54), composerD, 100663344, 248);
                composerD = composerD;
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier3 = modifier10;
                z9 = z16;
            } else {
                composerD.r();
                modifier3 = modifier2;
                z9 = z7;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.q3
                    public final Object invoke(Object obj, Object obj2) {
                        return n4.e0(function0, dVar, str, modifier3, z9, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 3072;
        modifier2 = modifier;
        i12 = i7 & 16;
        if (i12 != 0) {
            if ((i6 & 24576) == 0) {
                z7 = z6;
                if (composerD.w(z7)) {
                    i13 = 16384;
                } else {
                    i13 = 8192;
                }
                i8 |= i13;
            }
            if ((i8 & 9363) != 9362) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i8 & 1)) {
                if (i10 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (i12 != 0) {
                    z10 = true;
                } else {
                    z10 = z7;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-368059805, i8, -1, "androidx.compose.material3.IconButtonWithTooltip (DatePicker.kt:2279)");
                }
                Modifier modifier11 = modifier4;
                boolean z17 = z10;
                jh.j(ch.f12918a.e(ah.INSTANCE.a(), 0.0f, composerD, 390, 2), s1.v.e(-456272562, true, new o(str), composerD, 54), jh.v(false, false, null, composerD, 0, 7), null, null, false, false, false, s1.v.e(-1124908186, true, new p(function1, modifier11, z17, dVar2, str), composerD, 54), composerD, 100663344, 248);
                composerD = composerD;
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier3 = modifier11;
                z9 = z17;
            } else {
                composerD.r();
                modifier3 = modifier2;
                z9 = z7;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.q3
                    public final Object invoke(Object obj, Object obj2) {
                        return n4.e0(function0, dVar, str, modifier3, z9, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 24576;
        z7 = z6;
        if ((i8 & 9363) != 9362) {
            z8 = true;
        } else {
            z8 = false;
        }
        if (composerD.g(z8, i8 & 1)) {
            if (i10 != 0) {
                modifier4 = Modifier.INSTANCE;
            } else {
                modifier4 = modifier2;
            }
            if (i12 != 0) {
                z10 = true;
            } else {
                z10 = z7;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-368059805, i8, -1, "androidx.compose.material3.IconButtonWithTooltip (DatePicker.kt:2279)");
            }
            Modifier modifier12 = modifier4;
            boolean z18 = z10;
            jh.j(ch.f12918a.e(ah.INSTANCE.a(), 0.0f, composerD, 390, 2), s1.v.e(-456272562, true, new o(str), composerD, 54), jh.v(false, false, null, composerD, 0, 7), null, null, false, false, false, s1.v.e(-1124908186, true, new p(function1, modifier12, z18, dVar2, str), composerD, 54), composerD, 100663344, 248);
            composerD = composerD;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            modifier3 = modifier12;
            z9 = z18;
        } else {
            composerD.r();
            modifier3 = modifier2;
            z9 = z7;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.q3
                public final Object invoke(Object obj, Object obj2) {
                    return n4.e0(function0, dVar, str, modifier3, z9, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e0(Function0 function0, j2.d dVar, String str, Modifier modifier, boolean z6, int i6, int i7, Composer composer, int i8) {
        d0(function0, dVar, str, modifier, z6, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    public static final void f0(final CalendarMonth calendarMonth, final Function1<? super Long, Unit> function1, final long j6, final Long l6, final Long l7, final xb xbVar, final e3 e3Var, final wb wbVar, final z2 z2Var, final Locale locale, Composer composer, final int i6) {
        CalendarMonth calendarMonth2;
        int i7;
        int i8;
        Locale locale2 = locale;
        Composer composerD = composer.D(-333300603);
        if ((i6 & 6) == 0) {
            calendarMonth2 = calendarMonth;
            i7 = (composerD.changed(calendarMonth2) ? 4 : 2) | i6;
        } else {
            calendarMonth2 = calendarMonth;
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= composerD.R(function1) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= composerD.A(j6) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i7 |= composerD.changed(l6) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            i7 |= composerD.changed(l7) ? 16384 : 8192;
        }
        if ((196608 & i6) == 0) {
            i7 |= composerD.changed(xbVar) ? 131072 : 65536;
        }
        if ((1572864 & i6) == 0) {
            i7 |= (2097152 & i6) == 0 ? composerD.changed(e3Var) : composerD.R(e3Var) ? 1048576 : 524288;
        }
        int i9 = i7;
        int i10 = (12582912 & i6) == 0 ? i9 | (composerD.changed(wbVar) ? 8388608 : 4194304) : i9;
        if ((i6 & 100663296) == 0) {
            i10 |= composerD.changed(z2Var) ? 67108864 : 33554432;
        }
        if ((i6 & 805306368) == 0) {
            i10 |= composerD.R(locale2) ? 536870912 : 268435456;
        }
        if (composerD.g((i10 & 306783379) != 306783378, i10 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-333300603, i10, -1, "androidx.compose.material3.Month (DatePicker.kt:1844)");
            }
            composerD.v(606771165);
            composerD.t();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierThen = g3.l(companion, u3.h.h(f14107a * 6)).then(companion);
            d0 d0VarA = b0.a(androidx.compose.foundation.layout.i.f3440a.i(), y1.e.INSTANCE.k(), composerD, 6);
            int iA = p008k1.g.a(composerD, 0);
            c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierThen);
            w2.g.Companion companion2 = w2.g.INSTANCE;
            Function0<w2.g> function0A = companion2.a();
            if (composerD.E() == null) {
                p008k1.g.d();
            }
            composerD.n();
            if (composerD.getInserting()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarA, companion2.e());
            q3.b(composerA, c0VarI, companion2.g());
            Function2<w2.g, Integer, Unit> function2B = companion2.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE, companion2.f());
            f0 f0Var = f0.f3379a;
            composerD.v(-680088486);
            int i11 = 0;
            int i12 = 0;
            for (int i13 = 6; i11 < i13; i13 = 6) {
                Modifier modifierH = g3.h(Modifier.INSTANCE, 0.0f, 1, null);
                d0 d0VarB = b3.b(androidx.compose.foundation.layout.i.f3440a.i(), y1.e.INSTANCE.i(), composerD, 54);
                int iA2 = p008k1.g.a(composerD, 0);
                c0 c0VarI2 = composerD.i();
                Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierH);
                w2.g.Companion companion3 = w2.g.INSTANCE;
                int i14 = i11;
                Function0<w2.g> function0A2 = companion3.a();
                if (composerD.E() == null) {
                    p008k1.g.d();
                }
                composerD.n();
                if (composerD.getInserting()) {
                    composerD.V(function0A2);
                } else {
                    composerD.j();
                }
                Composer composerA2 = q3.a(composerD);
                q3.b(composerA2, d0VarB, companion3.e());
                q3.b(composerA2, c0VarI2, companion3.g());
                Function2<w2.g, Integer, Unit> function2B2 = companion3.b();
                if (composerA2.getInserting() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iA2))) {
                    composerA2.I(Integer.valueOf(iA2));
                    composerA2.e(Integer.valueOf(iA2), function2B2);
                }
                q3.b(composerA2, modifierE2, companion3.f());
                f3 f3Var = f3.f3382a;
                composerD.v(1542622325);
                int i15 = i12;
                for (int i16 = 0; i16 < 7; i16++) {
                    if (i15 < calendarMonth2.getDaysFromStartOfWeekToFirstOfMonth() || i15 >= calendarMonth2.getDaysFromStartOfWeekToFirstOfMonth() + calendarMonth2.getNumberOfDays()) {
                        i8 = i10;
                        composerD.v(576825328);
                        Modifier.Companion companion4 = Modifier.INSTANCE;
                        j1.o oVar = j1.o.f17976a;
                        j3.a(g3.t(g3.v(companion4, oVar.e(), oVar.c(), 0.0f, 0.0f, 12, null), ((u3.h) composerD.p(r7.e())).getValue(), ((u3.h) composerD.p(r7.e())).getValue()), composerD, 0);
                        composerD.t();
                    } else {
                        composerD.v(577914947);
                        int daysFromStartOfWeekToFirstOfMonth = i15 - calendarMonth2.getDaysFromStartOfWeekToFirstOfMonth();
                        final long startUtcTimeMillis = calendarMonth2.getStartUtcTimeMillis() + (((long) daysFromStartOfWeekToFirstOfMonth) * 86400000);
                        boolean z6 = startUtcTimeMillis == j6;
                        boolean z7 = l6 != null && startUtcTimeMillis == l6.longValue();
                        boolean z8 = l7 != null && startUtcTimeMillis == l7.longValue();
                        composerD.v(578890300);
                        composerD.t();
                        i8 = i10;
                        boolean z9 = z8;
                        boolean z10 = z6;
                        Composer composer2 = composerD;
                        String strN0 = N0(false, z10, z7, z9, false, composer2, 0);
                        boolean z11 = z7;
                        String strC = e3Var.c(Long.valueOf(startUtcTimeMillis), locale2, true);
                        if (strC == null) {
                            strC = "";
                        }
                        int i17 = daysFromStartOfWeekToFirstOfMonth + 1;
                        composerD = composer2;
                        String str = strC;
                        String strC2 = b1.c(i17, 0, 0, false, locale, 7, null);
                        Modifier.Companion companion5 = Modifier.INSTANCE;
                        boolean z12 = z11 || z9;
                        boolean zA = ((i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32) | composerD.A(startUtcTimeMillis);
                        Object objO = composerD.O();
                        if (zA || objO == Composer.INSTANCE.a()) {
                            objO = new Function0() { // from class: g1.z3
                                public final Object invoke() {
                                    return n4.g0(function1, startUtcTimeMillis);
                                }
                            };
                            composerD.I(objO);
                        }
                        Function0 function0 = (Function0) objO;
                        boolean zA2 = composerD.A(startUtcTimeMillis) | ((29360128 & i8) == 8388608);
                        Object objO2 = composerD.O();
                        if (zA2 || objO2 == Composer.INSTANCE.a()) {
                            objO2 = Boolean.valueOf(wbVar.b(calendarMonth.getYear()) && wbVar.a(startUtcTimeMillis));
                            composerD.I(objO2);
                        }
                        boolean zBooleanValue = ((Boolean) objO2).booleanValue();
                        if (strN0 != null) {
                            str = strN0 + ", " + str;
                        }
                        W(strC2, companion5, z12, function0, z11, zBooleanValue, z10, false, str, z2Var, composerD, ((i8 << 3) & 1879048192) | 48);
                        composerD.t();
                    }
                    calendarMonth2 = calendarMonth;
                    locale2 = locale;
                    i10 = i8;
                    i15++;
                }
                composerD.t();
                composerD.l();
                calendarMonth2 = calendarMonth;
                locale2 = locale;
                i11 = i14 + 1;
                i12 = i15;
            }
            composerD.t();
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2(function1, j6, l6, l7, xbVar, e3Var, wbVar, z2Var, locale, i6) { // from class: g1.a4

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ Function1 f12617b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ long f12618c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ Long f12619d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ Long f12620e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ e3 f12621f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ wb f12622g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ z2 f12623h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                public final /* synthetic */ Locale f12624i;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ int f12625j;

                {
                    this.f12621f = e3Var;
                    this.f12622g = wbVar;
                    this.f12623h = z2Var;
                    this.f12624i = locale;
                    this.f12625j = i6;
                }

                public final Object invoke(Object obj, Object obj2) {
                    return n4.h0(this.f12616a, this.f12617b, this.f12618c, this.f12619d, this.f12620e, null, this.f12621f, this.f12622g, this.f12623h, this.f12624i, this.f12625j, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g0(Function1 function1, long j6) {
        function1.invoke(Long.valueOf(j6));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h0(CalendarMonth calendarMonth, Function1 function1, long j6, Long l6, Long l7, xb xbVar, e3 e3Var, wb wbVar, z2 z2Var, Locale locale, int i6, Composer composer, int i7) {
        f0(calendarMonth, function1, j6, l6, l7, xbVar, e3Var, wbVar, z2Var, locale, composer, k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    private static final void i0(final Modifier modifier, final boolean z6, final boolean z7, final boolean z8, final String str, final Function0<Unit> function0, final Function0<Unit> function1, final Function0<Unit> function2, final z2 z2Var, Composer composer, final int i6) {
        int i7;
        Function0<Unit> function3;
        Composer composerD = composer.D(-773929258);
        if ((i6 & 6) == 0) {
            i7 = (composerD.changed(modifier) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= composerD.w(z6) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= composerD.w(z7) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i7 |= composerD.w(z8) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            i7 |= composerD.changed(str) ? 16384 : 8192;
        }
        if ((196608 & i6) == 0) {
            i7 |= composerD.R(function0) ? 131072 : 65536;
        }
        if ((1572864 & i6) == 0) {
            i7 |= composerD.R(function1) ? 1048576 : 524288;
        }
        if ((12582912 & i6) == 0) {
            function3 = function2;
            i7 |= composerD.R(function3) ? 8388608 : 4194304;
        } else {
            function3 = function2;
        }
        if ((100663296 & i6) == 0) {
            i7 |= composerD.changed(z2Var) ? 67108864 : 33554432;
        }
        if (composerD.g((38347923 & i7) != 38347922, i7 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-773929258, i7, -1, "androidx.compose.material3.MonthsNavigation (DatePicker.kt:2191)");
            }
            Modifier modifierL = g3.l(g3.h(modifier, 0.0f, 1, null), f14108b);
            int i8 = i7;
            d0 d0VarB = b3.b(z8 ? androidx.compose.foundation.layout.i.f3440a.j() : androidx.compose.foundation.layout.i.f3440a.h(), y1.e.INSTANCE.i(), composerD, 48);
            int iA = p008k1.g.a(composerD, 0);
            c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierL);
            w2.g.Companion companion = w2.g.INSTANCE;
            Function0<w2.g> function0A = companion.a();
            if (composerD.E() == null) {
                p008k1.g.d();
            }
            composerD.n();
            if (composerD.getInserting()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarB, companion.e());
            q3.b(composerA, c0VarI, companion.g());
            Function2<w2.g, Integer, Unit> function2B = companion.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE, companion.f());
            f3 f3Var = f3.f3382a;
            B0(function3, z8, null, s1.v.e(619076006, true, new q(str, z2Var), composerD, 54), composerD, ((i8 >> 21) & 14) | 3072 | ((i8 >> 6) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA), 4);
            if (z8) {
                composerD.v(282432080);
                composerD.t();
            } else {
                composerD.v(281624840);
                p008k1.b0.c(n2.a().d(i0.l(z2Var.getNavigationContentColor())), s1.v.e(-128317193, true, new r(function1, z7, function0, z6), composerD, 54), composerD, 48 | h2.f19058i);
                composerD.t();
            }
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.u3
                public final Object invoke(Object obj, Object obj2) {
                    return n4.j0(modifier, z6, z7, z8, str, function0, function1, function2, z2Var, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j0(Modifier modifier, boolean z6, boolean z7, boolean z8, String str, Function0 function0, Function0 function1, Function0 function2, z2 z2Var, int i6, Composer composer, int i7) {
        i0(modifier, z6, z7, z8, str, function0, function1, function2, z2Var, composer, k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k0(final Long l6, final long j6, final int i6, final Function1<? super Long, Unit> function1, final Function1<? super Long, Unit> function2, final s0 s0Var, final IntRange intRange, final e3 e3Var, final wb wbVar, final z2 z2Var, final androidx.compose.ui.focus.k kVar, Composer composer, final int i7, final int i8) {
        int i9;
        s0 s0Var2;
        IntRange intRange2;
        wb wbVar2;
        int i10;
        Composer composer2;
        Composer composerD = composer.D(-2053685029);
        if ((i7 & 6) == 0) {
            i9 = (composerD.changed(l6) ? 4 : 2) | i7;
        } else {
            i9 = i7;
        }
        if ((i7 & 48) == 0) {
            i9 |= composerD.A(j6) ? 32 : 16;
        }
        if ((i7 & 384) == 0) {
            i9 |= composerD.z(i6) ? 256 : 128;
        }
        if ((i7 & 3072) == 0) {
            i9 |= composerD.R(function1) ? 2048 : 1024;
        }
        if ((i7 & 24576) == 0) {
            i9 |= composerD.R(function2) ? 16384 : 8192;
        }
        if ((196608 & i7) == 0) {
            s0Var2 = s0Var;
            i9 |= composerD.R(s0Var2) ? 131072 : 65536;
        } else {
            s0Var2 = s0Var;
        }
        if ((1572864 & i7) == 0) {
            intRange2 = intRange;
            i9 |= composerD.R(intRange2) ? 1048576 : 524288;
        } else {
            intRange2 = intRange;
        }
        if ((12582912 & i7) == 0) {
            i9 |= (16777216 & i7) == 0 ? composerD.changed(e3Var) : composerD.R(e3Var) ? 8388608 : 4194304;
        }
        if ((100663296 & i7) == 0) {
            wbVar2 = wbVar;
            i9 |= composerD.changed(wbVar2) ? 67108864 : 33554432;
        } else {
            wbVar2 = wbVar;
        }
        if ((i7 & 805306368) == 0) {
            i9 |= composerD.changed(z2Var) ? 536870912 : 268435456;
        }
        if ((i8 & 6) == 0) {
            i10 = i8 | (composerD.changed(kVar) ? 4 : 2);
        } else {
            i10 = i8;
        }
        if (composerD.g(((i9 & 306783379) == 306783378 && (i10 & 3) == 2) ? false : true, i9 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-2053685029, i9, i10, "androidx.compose.material3.SwitchableDateEntryContent (DatePicker.kt:1443)");
            }
            final int i11 = -((u3.d) composerD.p(g1.f())).o1(u3.h.h(48));
            final h0 h0VarB = n9.b(a0.DefaultEffects, composerD, 6);
            final h0 h0VarB2 = n9.b(a0.FastEffects, composerD, 6);
            int i12 = i9;
            a0 a0Var = a0.DefaultSpatial;
            final h0 h0VarB3 = n9.b(a0Var, composerD, 6);
            final h0 h0VarB4 = n9.b(a0Var, composerD, 6);
            x5 x5VarC = x5.c(i6);
            Modifier.Companion companion = Modifier.INSTANCE;
            Object objO = composerD.O();
            Composer.Companion companion2 = Composer.INSTANCE;
            if (objO == companion2.a()) {
                objO = new Function1() { // from class: g1.i4
                    public final Object invoke(Object obj) {
                        return n4.l0((p004d3.f0) obj);
                    }
                };
                composerD.I(objO);
            }
            Modifier modifierF = p004d3.u.f(companion, false, (Function1) objO, 1, null);
            boolean zR = composerD.R(h0VarB3) | composerD.R(h0VarB) | composerD.R(h0VarB2) | composerD.z(i11) | composerD.R(h0VarB4);
            Object objO2 = composerD.O();
            if (zR || objO2 == companion2.a()) {
                objO2 = new Function1() { // from class: g1.j4
                    public final Object invoke(Object obj) {
                        return n4.m0(h0VarB3, h0VarB, h0VarB2, i11, h0VarB4, (d) obj);
                    }
                };
                composerD.I(objO2);
            }
            composer2 = composerD;
            androidx.compose.animation.a.a(x5VarC, modifierF, (Function1) objO2, null, "DatePickerDisplayModeAnimation", null, s1.v.e(1838500091, true, new s(l6, j6, function1, function2, s0Var2, intRange2, e3Var, wbVar2, z2Var, kVar), composerD, 54), composer2, ((i12 >> 6) & 14) | 1597440, 40);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer2 = composerD;
            composer2.r();
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.k4
                public final Object invoke(Object obj, Object obj2) {
                    return n4.s0(l6, j6, i6, function1, function2, s0Var, intRange, e3Var, wbVar, z2Var, kVar, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l0(p004d3.f0 f0Var) {
        p004d3.d0.b0(f0Var, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final p010y.i m0(h0 h0Var, h0 h0Var2, h0 h0Var3, final int i6, final h0 h0Var4, androidx.compose.animation.d dVar) {
        return dVar.a(x5.f(((x5) dVar.c()).getValue(), x5.INSTANCE.a()) ? androidx.compose.animation.a.f(androidx.compose.animation.f.C(h0Var, new Function1() { // from class: g1.m4
            public final Object invoke(Object obj) {
                return Integer.valueOf(n4.n0(((Integer) obj).intValue()));
            }
        }).c(androidx.compose.animation.f.o(h0Var2, 0.0f, 2, null)), androidx.compose.animation.f.q(h0Var3, 0.0f, 2, null).c(androidx.compose.animation.f.H(h0Var, new Function1() { // from class: g1.h3
            public final Object invoke(Object obj) {
                return Integer.valueOf(n4.o0(i6, ((Integer) obj).intValue()));
            }
        }))) : androidx.compose.animation.a.f(androidx.compose.animation.f.C(h0Var, new Function1() { // from class: g1.i3
            public final Object invoke(Object obj) {
                return Integer.valueOf(n4.p0(i6, ((Integer) obj).intValue()));
            }
        }).c(androidx.compose.animation.f.o(h0Var2, 0.0f, 2, null)), androidx.compose.animation.f.H(h0Var, new Function1() { // from class: g1.j3
            public final Object invoke(Object obj) {
                return Integer.valueOf(n4.q0(((Integer) obj).intValue()));
            }
        }).c(androidx.compose.animation.f.q(h0Var3, 0.0f, 2, null))), androidx.compose.animation.a.c(true, new Function2() { // from class: g1.k3
            public final Object invoke(Object obj, Object obj2) {
                return n4.r0(h0Var4, (r) obj, (r) obj2);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int n0(int i6) {
        return i6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int o0(int i6, int i7) {
        return i6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int p0(int i6, int i7) {
        return i6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int q0(int i6) {
        return i6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h0 r0(h0 h0Var, u3.r rVar, u3.r rVar2) {
        return h0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s0(Long l6, long j6, int i6, Function1 function1, Function1 function2, s0 s0Var, IntRange intRange, e3 e3Var, wb wbVar, z2 z2Var, androidx.compose.ui.focus.k kVar, int i7, int i8, Composer composer, int i9) {
        k0(l6, j6, i6, function1, function2, s0Var, intRange, e3Var, wbVar, z2Var, kVar, composer, k2.a(i7 | 1), k2.a(i8));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v8 */
    public static final void t0(final z2 z2Var, final s0 s0Var, Composer composer, final int i6) throws NoWhenBranchMatchedException {
        Composer composer2;
        Composer composerD = composer.D(-1849465391);
        int i7 = (i6 & 6) == 0 ? (composerD.changed(z2Var) ? 4 : 2) | i6 : i6;
        if ((i6 & 48) == 0) {
            i7 |= composerD.R(s0Var) ? 32 : 16;
        }
        ?? r8 = 0;
        if (composerD.g((i7 & 19) != 18, i7 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1849465391, i7, -1, "androidx.compose.material3.WeekDays (DatePicker.kt:1782)");
            }
            int firstDayOfWeek = s0Var.getFirstDayOfWeek();
            List<Pair<String, String>> listK = s0Var.k();
            ArrayList arrayList = new ArrayList();
            int i8 = firstDayOfWeek - 1;
            int size = listK.size();
            for (int i9 = i8; i9 < size; i9++) {
                arrayList.add(listK.get(i9));
            }
            for (int i10 = 0; i10 < i8; i10++) {
                arrayList.add(listK.get(i10));
            }
            TextStyle textStyleE = zh.e(j1.o.f17976a.C(), composerD, 6);
            Modifier modifierH = g3.h(g3.b(Modifier.INSTANCE, 0.0f, f14107a, 1, null), 0.0f, 1, null);
            d0 d0VarB = b3.b(androidx.compose.foundation.layout.i.f3440a.i(), y1.e.INSTANCE.i(), composerD, 54);
            int iA = p008k1.g.a(composerD, 0);
            c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierH);
            w2.g.Companion companion = w2.g.INSTANCE;
            Function0<w2.g> function0A = companion.a();
            if (composerD.E() == null) {
                p008k1.g.d();
            }
            composerD.n();
            if (composerD.getInserting()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarB, companion.e());
            q3.b(composerA, c0VarI, companion.g());
            Function2<w2.g, Integer, Unit> function2B = companion.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE, companion.f());
            f3 f3Var = f3.f3382a;
            composerD.v(24563235);
            int size2 = arrayList.size();
            int i11 = 0;
            while (i11 < size2) {
                final Pair pair = (Pair) arrayList.get(i11);
                Modifier.Companion companion2 = Modifier.INSTANCE;
                boolean zChanged = composerD.changed(pair);
                Object objO = composerD.O();
                if (zChanged || objO == Composer.INSTANCE.a()) {
                    objO = new Function1() { // from class: g1.s3
                        public final Object invoke(Object obj) {
                            return n4.u0(pair, (p004d3.f0) obj);
                        }
                    };
                    composerD.I(objO);
                }
                Modifier modifierC = p004d3.u.c(companion2, (Function1) objO);
                j1.o oVar = j1.o.f17976a;
                Modifier modifierT = g3.t(g3.v(modifierC, oVar.e(), oVar.c(), 0.0f, 0.0f, 12, null), ((u3.h) composerD.p(r7.e())).getValue(), ((u3.h) composerD.p(r7.e())).getValue());
                d0 d0VarI = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.e(), r8);
                int iA2 = p008k1.g.a(composerD, r8);
                c0 c0VarI2 = composerD.i();
                Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierT);
                w2.g.Companion companion3 = w2.g.INSTANCE;
                Function0<w2.g> function0A2 = companion3.a();
                if (composerD.E() == null) {
                    p008k1.g.d();
                }
                composerD.n();
                if (composerD.getInserting()) {
                    composerD.V(function0A2);
                } else {
                    composerD.j();
                }
                Composer composerA2 = q3.a(composerD);
                q3.b(composerA2, d0VarI, companion3.e());
                q3.b(composerA2, c0VarI2, companion3.g());
                Function2<w2.g, Integer, Unit> function2B2 = companion3.b();
                if (composerA2.getInserting() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iA2))) {
                    composerA2.I(Integer.valueOf(iA2));
                    composerA2.e(Integer.valueOf(iA2), function2B2);
                }
                q3.b(composerA2, modifierE2, companion3.f());
                androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.f3649a;
                Composer composer3 = composerD;
                af.g((String) pair.getSecond(), g3.C(companion2, null, false, 3, null), z2Var.getWeekdayContentColor(), null, 0L, null, null, null, 0L, null, r3.j.h(r3.j.INSTANCE.a()), 0L, 0, false, 0, 0, null, textStyleE, composer3, 48, 0, 130040);
                composer3.l();
                i11++;
                composerD = composer3;
                arrayList = arrayList;
                r8 = 0;
            }
            composer2 = composerD;
            composer2.t();
            composer2.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer2 = composerD;
            composer2.r();
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.t3
                public final Object invoke(Object obj, Object obj2) {
                    return n4.v0(z2Var, s0Var, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u0(Pair pair, p004d3.f0 f0Var) {
        p004d3.d0.d0(f0Var, (String) pair.getFirst());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit v0(z2 z2Var, s0 s0Var, int i6, Composer composer, int i7) throws NoWhenBranchMatchedException {
        t0(z2Var, s0Var, composer, k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w0(final String str, final Modifier modifier, final boolean z6, final boolean z7, final Function0<Unit> function0, final boolean z8, final String str2, final z2 z2Var, Composer composer, final int i6) {
        String str3;
        int i7;
        Composer composer2;
        Composer composerD = composer.D(-1153850597);
        if ((i6 & 6) == 0) {
            str3 = str;
            i7 = (composerD.changed(str3) ? 4 : 2) | i6;
        } else {
            str3 = str;
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= composerD.changed(modifier) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= composerD.w(z6) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i7 |= composerD.w(z7) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            i7 |= composerD.R(function0) ? 16384 : 8192;
        }
        if ((196608 & i6) == 0) {
            i7 |= composerD.w(z8) ? 131072 : 65536;
        }
        if ((1572864 & i6) == 0) {
            i7 |= composerD.changed(str2) ? 1048576 : 524288;
        }
        if ((12582912 & i6) == 0) {
            i7 |= composerD.changed(z2Var) ? 8388608 : 4194304;
        }
        if (composerD.g((4793491 & i7) != 4793490, i7 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1153850597, i7, -1, "androidx.compose.material3.Year (DatePicker.kt:2128)");
            }
            boolean z9 = ((i7 & 7168) == 2048) | ((i7 & 896) == 256);
            Object objO = composerD.O();
            if (z9 || objO == Composer.INSTANCE.a()) {
                objO = (!z7 || z6) ? null : androidx.compose.foundation.u.a(j1.o.f17976a.j(), z2Var.getTodayDateBorderColor());
                composerD.I(objO);
            }
            BorderStroke borderStroke = (BorderStroke) objO;
            boolean z10 = (3670016 & i7) == 1048576;
            Object objO2 = composerD.O();
            if (z10 || objO2 == Composer.INSTANCE.a()) {
                objO2 = new Function1() { // from class: g1.e4
                    public final Object invoke(Object obj) {
                        return n4.x0(str2, (p004d3.f0) obj);
                    }
                };
                composerD.I(objO2);
            }
            int i8 = i7 >> 6;
            int i9 = i8 & 14;
            composer2 = composerD;
            pd.d(z6, function0, p004d3.u.e(modifier, true, (Function1) objO2), z8, bc.i(j1.o.f17976a.z(), composerD, 6), z2Var.o(z6, z8, composerD, i9 | ((i7 >> 12) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | ((i7 >> 15) & 896)).getValue().getValue(), 0L, 0.0f, 0.0f, borderStroke, null, s1.v.e(-564400443, true, new t(str3, z2Var, z7, z6, z8), composerD, 54), composer2, i9 | ((i7 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i8 & 7168), 48, 1472);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer2 = composerD;
            composer2.r();
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.f4
                public final Object invoke(Object obj, Object obj2) {
                    return n4.y0(str, modifier, z6, z7, function0, z8, str2, z2Var, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x0(String str, p004d3.f0 f0Var) {
        p004d3.d0.t0(f0Var, new g3.e(str, null, 2, null));
        p004d3.d0.m0(f0Var, p004d3.j.INSTANCE.a());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y0(String str, Modifier modifier, boolean z6, boolean z7, Function0 function0, boolean z8, String str2, z2 z2Var, int i6, Composer composer, int i7) {
        w0(str, modifier, z6, z7, function0, z8, str2, z2Var, composer, k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z0(final Modifier modifier, final long j6, final Function1<? super Integer, Unit> function1, final wb wbVar, final s0 s0Var, final IntRange intRange, final z2 z2Var, Composer composer, final int i6) {
        int i7;
        Composer composerD = composer.D(-1286899812);
        if ((i6 & 6) == 0) {
            i7 = (composerD.changed(modifier) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= composerD.A(j6) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= composerD.R(function1) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i7 |= composerD.changed(wbVar) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            i7 |= composerD.R(s0Var) ? 16384 : 8192;
        }
        if ((196608 & i6) == 0) {
            i7 |= composerD.R(intRange) ? 131072 : 65536;
        }
        if ((1572864 & i6) == 0) {
            i7 |= composerD.changed(z2Var) ? 1048576 : 524288;
        }
        if (composerD.g((599187 & i7) != 599186, i7 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1286899812, i7, -1, "androidx.compose.material3.YearPicker (DatePicker.kt:2068)");
            }
            af.e(zh.e(j1.o.f17976a.w(), composerD, 6), s1.v.e(1301915789, true, new u(s0Var, j6, intRange, modifier, z2Var, function1, wbVar), composerD, 54), composerD, 48);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.x3
                public final Object invoke(Object obj, Object obj2) {
                    return n4.A0(modifier, j6, function1, wbVar, s0Var, intRange, z2Var, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
