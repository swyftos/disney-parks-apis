package p004i1;

import a0.h0;
import androidx.compose.animation.d;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.s2;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.grid.LazyGridDslKt;
import androidx.compose.foundation.lazy.grid.LazyGridScope;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.ui.platform.g1;
import j1.CalendarDate;
import j1.CalendarMonth;
import j1.a2;
import j1.l1;
import j1.m1;
import j1.s0;
import j1.v0;
import j1.z1;
import j3.TextStyle;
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
import m1.b0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001d0.w0;
import p002g3.ScrollAxisRange;
import p008n1.b2;
import p008n1.b3;
import p008n1.i0;
import p008n1.j4;
import p008n1.m;
import p008n1.q4;
import p008n1.w3;
import p008n1.x2;
import p008n1.z4;
import x1.z;
import x2.d0;
import x3.r;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\f\u001ao\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001aE\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001am\u0010#\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0001¢\u0006\u0004\b#\u0010$\u001a;\u0010(\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010%\u001a\u00020\u00172\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\t0&2\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b(\u0010)\u001a£\u0001\u00104\u001a\u00020\t2\b\u0010*\u001a\u0004\u0018\u00010\u00122\u0006\u0010+\u001a\u00020\u00122\u0006\u0010%\u001a\u00020\u00172#\u0010/\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0012¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(.\u0012\u0004\u0012\u00020\t0&2!\u00101\u001a\u001d\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(0\u0012\u0004\u0012\u00020\t0&2\u0006\u00103\u001a\u0002022\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0003¢\u0006\u0004\b4\u00105\u001a\u008f\u0001\u00106\u001a\u00020\t2\b\u0010*\u001a\u0004\u0018\u00010\u00122\u0006\u0010+\u001a\u00020\u00122!\u0010/\u001a\u001d\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(.\u0012\u0004\u0012\u00020\t0&2!\u00101\u001a\u001d\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(0\u0012\u0004\u0012\u00020\t0&2\u0006\u00103\u001a\u0002022\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b6\u00107\u001aM\u0010<\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0006\u00109\u001a\u0002082\u0006\u0010:\u001a\u0002082\u0006\u0010;\u001a\u00020 2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0001¢\u0006\u0004\b<\u0010=\u001a\u008f\u0001\u0010@\u001a\u00020\t2\u0006\u0010?\u001a\u00020>2\b\u0010*\u001a\u0004\u0018\u00010\u00122!\u0010/\u001a\u001d\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(.\u0012\u0004\u0012\u00020\t0&2!\u00101\u001a\u001d\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(0\u0012\u0004\u0012\u00020\t0&2\u0006\u00103\u001a\u0002022\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b@\u0010A\u001aK\u0010B\u001a\u00020\t2\u0006\u0010?\u001a\u00020>2!\u00101\u001a\u001d\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(0\u0012\u0004\u0012\u00020\t0&2\u0006\u00103\u001a\u0002022\u0006\u0010\u0016\u001a\u00020\u0015H\u0080@¢\u0006\u0004\bB\u0010C\u001a\u001f\u0010D\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u00103\u001a\u000202H\u0001¢\u0006\u0004\bD\u0010E\u001a\u0084\u0001\u0010P\u001a\u00020\t2\u0006\u0010G\u001a\u00020F2!\u0010/\u001a\u001d\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(.\u0012\u0004\u0012\u00020\t0&2\u0006\u0010H\u001a\u00020\u00122\b\u0010I\u001a\u0004\u0018\u00010\u00122\b\u0010J\u001a\u0004\u0018\u00010\u00122\b\u0010L\u001a\u0004\u0018\u00010K2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0007\u001a\u00020\u00062\n\u0010O\u001a\u00060Mj\u0002`NH\u0001¢\u0006\u0004\bP\u0010Q\u001a\u0017\u0010S\u001a\u00020R2\u0006\u0010\u0016\u001a\u00020\u0015H\u0000¢\u0006\u0004\bS\u0010T\u001a9\u0010[\u001a\u0004\u0018\u00010Z2\u0006\u0010U\u001a\u00020\f2\u0006\u0010V\u001a\u00020\f2\u0006\u0010W\u001a\u00020\f2\u0006\u0010X\u001a\u00020\f2\u0006\u0010Y\u001a\u00020\fH\u0003¢\u0006\u0004\b[\u0010\\\u001ae\u0010e\u001a\u00020\t2\u0006\u0010]\u001a\u00020Z2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010^\u001a\u00020\f2\f\u0010_\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010`\u001a\u00020\f2\u0006\u0010a\u001a\u00020\f2\u0006\u0010b\u001a\u00020\f2\u0006\u0010c\u001a\u00020\f2\u0006\u0010d\u001a\u00020Z2\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\be\u0010f\u001ab\u0010i\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u00122!\u0010h\u001a\u001d\u0012\u0013\u0012\u00110R¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(g\u0012\u0004\u0012\u00020\t0&2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u00103\u001a\u0002022\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\bi\u0010j\u001aU\u0010l\u001a\u00020\t2\u0006\u0010]\u001a\u00020Z2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010^\u001a\u00020\f2\u0006\u0010k\u001a\u00020\f2\f\u0010_\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010a\u001a\u00020\f2\u0006\u0010d\u001a\u00020Z2\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\bl\u0010m\u001ai\u0010u\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010n\u001a\u00020\f2\u0006\u0010o\u001a\u00020\f2\u0006\u0010p\u001a\u00020\f2\u0006\u0010q\u001a\u00020Z2\f\u0010r\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010s\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010t\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\bu\u0010v\u001a=\u0010x\u001a\u00020\t2\f\u0010_\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010w\u001a\u00020\f2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0003¢\u0006\u0004\bx\u0010y\u001aA\u0010}\u001a\u00020\t2\f\u0010_\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010{\u001a\u00020z2\u0006\u0010|\u001a\u00020Z2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010a\u001a\u00020\fH\u0003¢\u0006\u0004\b}\u0010~\"\u001e\u0010\u0083\u0001\u001a\u00020 8\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u001f\u0010\u0086\u0001\u001a\u00020 8\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0084\u0001\u0010\u0080\u0001\u001a\u0006\b\u0085\u0001\u0010\u0082\u0001\"\u001f\u0010\u0089\u0001\u001a\u00020 8\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0087\u0001\u0010\u0080\u0001\u001a\u0006\b\u0088\u0001\u0010\u0082\u0001\" \u0010\u008f\u0001\u001a\u00030\u008a\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001\"\u0018\u0010\u0091\u0001\u001a\u00030\u008a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u008c\u0001\"\u0018\u0010\u0093\u0001\u001a\u00030\u008a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u008c\u0001\"\u0017\u0010\u0095\u0001\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0080\u0001¨\u0006\u0096\u0001²\u0006\u000e\u0010p\u001a\u00020\f8\n@\nX\u008a\u008e\u0002"}, d2 = {"Li1/i5;", "state", "Landroidx/compose/ui/e;", "modifier", "Li1/i3;", "dateFormatter", "Li1/d3;", "colors", "Lkotlin/Function0;", "", "title", "headline", "", "showModeToggle", "Landroidx/compose/ui/focus/k;", "focusRequester", "K", "(Li1/i5;Landroidx/compose/ui/e;Li1/i3;Li1/d3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/focus/k;Ln1/m;II)V", "", "initialSelectedDateMillis", "initialDisplayedMonthMillis", "Lkotlin/ranges/IntRange;", "yearRange", "Li1/b6;", "initialDisplayMode", "Li1/qc;", "selectableDates", "S0", "(Ljava/lang/Long;Ljava/lang/Long;Lkotlin/ranges/IntRange;ILi1/qc;Ln1/m;II)Li1/i5;", "modeToggleButton", "Lj3/g3;", "headlineTextStyle", "Lx3/h;", "headerMinHeight", "content", "H", "(Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Li1/d3;Lj3/g3;FLkotlin/jvm/functions/Function2;Ln1/m;I)V", "displayMode", "Lkotlin/Function1;", "onDisplayModeChange", "Z", "(Landroidx/compose/ui/e;ILkotlin/jvm/functions/Function1;Li1/d3;Ln1/m;I)V", "selectedDateMillis", "displayedMonthMillis", "Lkotlin/ParameterName;", "name", "dateInMillis", "onDateSelectionChange", "monthInMillis", "onDisplayedMonthChange", "Lj1/s0;", "calendarModel", "k0", "(Ljava/lang/Long;JILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lj1/s0;Lkotlin/ranges/IntRange;Li1/i3;Li1/qc;Li1/d3;Landroidx/compose/ui/focus/k;Ln1/m;II)V", "M", "(Ljava/lang/Long;JLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lj1/s0;Lkotlin/ranges/IntRange;Li1/i3;Li1/qc;Li1/d3;Ln1/m;I)V", "Landroidx/compose/ui/graphics/i0;", "titleContentColor", "headlineContentColor", "minHeight", "U", "(Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function2;JJFLkotlin/jvm/functions/Function2;Ln1/m;I)V", "Landroidx/compose/foundation/lazy/LazyListState;", "lazyListState", "b0", "(Landroidx/compose/foundation/lazy/LazyListState;Ljava/lang/Long;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lj1/s0;Lkotlin/ranges/IntRange;Li1/i3;Li1/qc;Li1/d3;Ln1/m;I)V", "U0", "(Landroidx/compose/foundation/lazy/LazyListState;Lkotlin/jvm/functions/Function1;Lj1/s0;Lkotlin/ranges/IntRange;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "t0", "(Li1/d3;Lj1/s0;Ln1/m;I)V", "Lj1/w0;", "month", "todayMillis", "startDateMillis", "endDateMillis", "Li1/rc;", "rangeSelectionInfo", "Ljava/util/Locale;", "Landroidx/compose/material3/CalendarLocale;", "locale", "f0", "(Lj1/w0;Lkotlin/jvm/functions/Function1;JLjava/lang/Long;Ljava/lang/Long;Li1/rc;Li1/i3;Li1/qc;Li1/d3;Ljava/util/Locale;Ln1/m;I)V", "", "R0", "(Lkotlin/ranges/IntRange;)I", "rangeSelectionEnabled", "isToday", "isStartDate", "isEndDate", "isInRange", "", "N0", "(ZZZZZLn1/m;I)Ljava/lang/String;", "text", "selected", "onClick", "animateChecked", "enabled", "today", "inRange", "description", "W", "(Ljava/lang/String;Landroidx/compose/ui/e;ZLkotlin/jvm/functions/Function0;ZZZZLjava/lang/String;Li1/d3;Ln1/m;I)V", "year", "onYearSelected", "z0", "(Landroidx/compose/ui/e;JLkotlin/jvm/functions/Function1;Li1/qc;Lj1/s0;Lkotlin/ranges/IntRange;Li1/d3;Ln1/m;I)V", "currentYear", "w0", "(Ljava/lang/String;Landroidx/compose/ui/e;ZZLkotlin/jvm/functions/Function0;ZLjava/lang/String;Li1/d3;Ln1/m;I)V", "nextAvailable", "previousAvailable", "yearPickerVisible", "yearPickerText", "onNextClicked", "onPreviousClicked", "onYearPickerButtonClicked", "i0", "(Landroidx/compose/ui/e;ZZZLjava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Li1/d3;Ln1/m;I)V", "expanded", "B0", "(Lkotlin/jvm/functions/Function0;ZLandroidx/compose/ui/e;Lkotlin/jvm/functions/Function2;Ln1/m;II)V", "Lm2/d;", "icon", "contentDescription", "d0", "(Lkotlin/jvm/functions/Function0;Lm2/d;Ljava/lang/String;Landroidx/compose/ui/e;ZLn1/m;II)V", "a", "F", "Q0", "()F", "RecommendedSizeForAccessibility", "b", "getMonthYearHeight", "MonthYearHeight", "c", "O0", "DatePickerHorizontalPadding", "Landroidx/compose/foundation/layout/s2;", "d", "Landroidx/compose/foundation/layout/s2;", "P0", "()Landroidx/compose/foundation/layout/s2;", "DatePickerModeTogglePadding", "e", "DatePickerTitlePadding", "f", "DatePickerHeadlinePadding", "g", "YearsVerticalPadding", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 9 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 10 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 11 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 12 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 13 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 14 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 15 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 16 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n+ 17 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,2305:1\n1282#2,6:2306\n1282#2,6:2312\n1282#2,6:2318\n1282#2,6:2324\n1282#2,6:2330\n1282#2,6:2380\n1282#2,6:2386\n1282#2,6:2392\n1282#2,3:2405\n1285#2,3:2409\n1282#2,6:2412\n1282#2,6:2456\n1282#2,6:2462\n1282#2,6:2468\n1282#2,6:2601\n1282#2,6:2607\n1282#2,6:2650\n1282#2,6:2703\n1282#2,6:2781\n1282#2,6:2787\n1282#2,6:2793\n1282#2,6:2811\n1282#2,6:2817\n1282#2,6:2823\n87#3:2336\n84#3,9:2337\n94#3:2376\n87#3:2418\n83#3,10:2419\n87#3:2512\n84#3,9:2513\n94#3:2552\n94#3:2560\n87#3:2561\n85#3,8:2562\n94#3:2600\n87#3:2710\n85#3,8:2711\n94#3:2806\n79#4,6:2346\n86#4,3:2361\n89#4,2:2370\n93#4:2375\n79#4,6:2429\n86#4,3:2444\n89#4,2:2453\n79#4,6:2485\n86#4,3:2500\n89#4,2:2509\n79#4,6:2522\n86#4,3:2537\n89#4,2:2546\n93#4:2551\n93#4:2555\n93#4:2559\n79#4,6:2570\n86#4,3:2585\n89#4,2:2594\n93#4:2599\n79#4,6:2619\n86#4,3:2634\n89#4,2:2643\n79#4,6:2667\n86#4,3:2682\n89#4,2:2691\n93#4:2696\n93#4:2701\n79#4,6:2719\n86#4,3:2734\n89#4,2:2743\n79#4,6:2752\n86#4,3:2767\n89#4,2:2776\n93#4:2801\n93#4:2805\n79#4,6:2835\n86#4,3:2850\n89#4,2:2859\n93#4:2864\n347#5,9:2352\n356#5,3:2372\n347#5,9:2435\n356#5:2455\n347#5,9:2491\n356#5:2511\n347#5,9:2528\n356#5,3:2548\n357#5,2:2553\n357#5,2:2557\n347#5,9:2576\n356#5,3:2596\n347#5,9:2625\n356#5:2645\n347#5,9:2673\n356#5,3:2693\n357#5,2:2699\n347#5,9:2725\n356#5:2745\n347#5,9:2758\n356#5:2778\n357#5,2:2799\n357#5,2:2803\n347#5,9:2841\n356#5,3:2861\n4206#6,6:2364\n4206#6,6:2447\n4206#6,6:2503\n4206#6,6:2540\n4206#6,6:2588\n4206#6,6:2637\n4206#6,6:2685\n4206#6,6:2737\n4206#6,6:2770\n4206#6,6:2853\n75#7:2377\n75#7:2656\n75#7:2657\n75#7:2779\n75#7:2780\n75#7:2866\n1#8:2378\n113#9:2379\n113#9:2870\n113#9:2871\n113#9:2872\n113#9:2873\n113#9:2874\n113#9:2875\n113#9:2876\n607#10:2398\n604#10,6:2399\n605#11:2408\n70#12:2474\n66#12,10:2475\n77#12:2556\n70#12:2658\n68#12,8:2659\n77#12:2697\n99#13,6:2613\n106#13:2702\n99#13,6:2746\n106#13:2802\n99#13,6:2829\n106#13:2865\n34#14,4:2646\n39#14:2698\n68#15:2709\n159#16:2807\n162#16:2808\n171#16:2809\n117#16:2810\n85#17:2867\n117#17,2:2868\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt\n*L\n171#1:2306,6\n190#1:2312,6\n193#1:2318,6\n376#1:2324,6\n1357#1:2330,6\n1460#1:2380,6\n1466#1:2386,6\n1544#1:2392,6\n1556#1:2405,3\n1556#1:2409,3\n1557#1:2412,6\n1569#1:2456,6\n1581#1:2462,6\n1593#1:2468,6\n1715#1:2601,6\n1753#1:2607,6\n1805#1:2650,6\n1848#1:2703,6\n1900#1:2781,6\n1929#1:2787,6\n1935#1:2793,6\n2013#1:2811,6\n2131#1:2817,6\n2149#1:2823,6\n1353#1:2336\n1353#1:2337,9\n1353#1:2376\n1558#1:2418\n1558#1:2419,10\n1598#1:2512\n1598#1:2513,9\n1598#1:2552\n1558#1:2560\n1686#1:2561\n1686#1:2562,8\n1686#1:2600\n1857#1:2710\n1857#1:2711,8\n1857#1:2806\n1353#1:2346,6\n1353#1:2361,3\n1353#1:2370,2\n1353#1:2375\n1558#1:2429,6\n1558#1:2444,3\n1558#1:2453,2\n1597#1:2485,6\n1597#1:2500,3\n1597#1:2509,2\n1598#1:2522,6\n1598#1:2537,3\n1598#1:2546,2\n1598#1:2551\n1597#1:2555\n1558#1:2559\n1686#1:2570,6\n1686#1:2585,3\n1686#1:2594,2\n1686#1:2599\n1796#1:2619,6\n1796#1:2634,3\n1796#1:2643,2\n1803#1:2667,6\n1803#1:2682,3\n1803#1:2691,2\n1803#1:2696\n1796#1:2701\n1857#1:2719,6\n1857#1:2734,3\n1857#1:2743,2\n1864#1:2752,6\n1864#1:2767,3\n1864#1:2776,2\n1864#1:2801\n1857#1:2805\n2193#1:2835,6\n2193#1:2850,3\n2193#1:2859,2\n2193#1:2864\n1353#1:2352,9\n1353#1:2372,3\n1558#1:2435,9\n1558#1:2455\n1597#1:2491,9\n1597#1:2511\n1598#1:2528,9\n1598#1:2548,3\n1597#1:2553,2\n1558#1:2557,2\n1686#1:2576,9\n1686#1:2596,3\n1796#1:2625,9\n1796#1:2645\n1803#1:2673,9\n1803#1:2693,3\n1796#1:2699,2\n1857#1:2725,9\n1857#1:2745\n1864#1:2758,9\n1864#1:2778\n1864#1:2799,2\n1857#1:2803,2\n2193#1:2841,9\n2193#1:2861,3\n1353#1:2364,6\n1558#1:2447,6\n1597#1:2503,6\n1598#1:2540,6\n1686#1:2588,6\n1796#1:2637,6\n1803#1:2685,6\n1857#1:2737,6\n1864#1:2770,6\n2193#1:2853,6\n1447#1:2377\n1815#1:2656\n1816#1:2657\n1887#1:2779\n1888#1:2780\n2253#1:2866\n1447#1:2379\n2293#1:2870\n2294#1:2871\n2295#1:2872\n2296#1:2873\n2298#1:2874\n2299#1:2875\n2301#1:2876\n1556#1:2398\n1556#1:2399,6\n1556#1:2408\n1597#1:2474\n1597#1:2475,10\n1597#1:2556\n1803#1:2658\n1803#1:2659,8\n1803#1:2697\n1796#1:2613,6\n1796#1:2702\n1864#1:2746,6\n1864#1:2802\n2193#1:2829,6\n2193#1:2865\n1802#1:2646,4\n1802#1:2698\n1859#1:2709\n1978#1:2807\n1980#1:2808\n1982#1:2809\n1987#1:2810\n1557#1:2867\n1557#1:2868,2\n*E\n"})
public final class r4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f14182a = x3.h.h(48);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f14183b = x3.h.h(56);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f14184c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private static final s2 f14185d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private static final s2 f14186e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private static final s2 f14187f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f14188g;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$DateEntryContainer$2$1\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,2305:1\n87#2:2306\n84#2,9:2307\n94#2:2383\n79#3,6:2316\n86#3,3:2331\n89#3,2:2340\n79#3,6:2349\n86#3,3:2364\n89#3,2:2373\n93#3:2378\n93#3:2382\n347#4,9:2322\n356#4:2342\n347#4,9:2355\n356#4,3:2375\n357#4,2:2380\n4206#5,6:2334\n4206#5,6:2367\n99#6,6:2343\n106#6:2379\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$DateEntryContainer$2$1\n*L\n1372#1:2306\n1372#1:2307,9\n1372#1:2383\n1372#1:2316,6\n1372#1:2331,3\n1372#1:2340,2\n1379#1:2349,6\n1379#1:2364,3\n1379#1:2373,2\n1379#1:2378\n1372#1:2382\n1372#1:2322,9\n1372#1:2342\n1379#1:2355,9\n1379#1:2375,3\n1372#1:2380,2\n1372#1:2334,6\n1379#1:2367,6\n1379#1:2343,6\n1379#1:2379\n*E\n"})
    static final class a implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<p008n1.m, Integer, Unit> f14189a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<p008n1.m, Integer, Unit> f14190b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<p008n1.m, Integer, Unit> f14191c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ d3 f14192d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ TextStyle f14193e;

        /* JADX INFO: renamed from: i1.r4$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$DateEntryContainer$2$1$1$1$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,2305:1\n70#2:2306\n67#2,9:2307\n77#2:2346\n79#3,6:2316\n86#3,3:2331\n89#3,2:2340\n93#3:2345\n347#4,9:2322\n356#4,3:2342\n4206#5,6:2334\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$DateEntryContainer$2$1$1$1$1\n*L\n1386#1:2306\n1386#1:2307,9\n1386#1:2346\n1386#1:2316,6\n1386#1:2331,3\n1386#1:2340,2\n1386#1:2345\n1386#1:2322,9\n1386#1:2342,3\n1386#1:2334,6\n*E\n"})
        static final class C0184a implements Function2<p008n1.m, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ f3 f14194a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function2<p008n1.m, Integer, Unit> f14195b;

            /* JADX WARN: Multi-variable type inference failed */
            C0184a(f3 f3Var, Function2<? super p008n1.m, ? super Integer, Unit> function2) {
                this.f14194a = f3Var;
                this.f14195b = function2;
            }

            public final void a(p008n1.m mVar, int i6) {
                if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                    mVar.n();
                    return;
                }
                if (p008n1.w.P()) {
                    p008n1.w.Y(-738208900, i6, -1, "androidx.compose.material3.DateEntryContainer.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DatePicker.kt:1385)");
                }
                androidx.compose.ui.e eVarD = f3.d(this.f14194a, androidx.compose.ui.e.INSTANCE, 1.0f, false, 2, null);
                Function2<p008n1.m, Integer, Unit> function2 = this.f14195b;
                d0 d0VarI = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), false);
                int iA = p008n1.h.a(mVar, 0);
                i0 i0VarF = mVar.f();
                androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarD);
                z2.g.Companion companion = z2.g.INSTANCE;
                Function0<z2.g> function0A = companion.a();
                if (mVar.B() == null) {
                    p008n1.h.d();
                }
                mVar.k();
                if (mVar.getInserting()) {
                    mVar.T(function0A);
                } else {
                    mVar.g();
                }
                p008n1.m mVarA = z4.a(mVar);
                z4.b(mVarA, d0VarI, companion.e());
                z4.b(mVarA, i0VarF, companion.g());
                Function2<z2.g, Integer, Unit> function2B = companion.b();
                if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE, companion.f());
                androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3814a;
                function2.invoke(mVar, 0);
                mVar.i();
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((p008n1.m) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        a(Function2<? super p008n1.m, ? super Integer, Unit> function2, Function2<? super p008n1.m, ? super Integer, Unit> function3, Function2<? super p008n1.m, ? super Integer, Unit> function4, d3 d3Var, TextStyle textStyle) {
            this.f14189a = function2;
            this.f14190b = function3;
            this.f14191c = function4;
            this.f14192d = d3Var;
            this.f14193e = textStyle;
        }

        public final void a(p008n1.m mVar, int i6) {
            androidx.compose.foundation.layout.j.e eVarJ;
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(-1658370654, i6, -1, "androidx.compose.material3.DateEntryContainer.<anonymous>.<anonymous> (DatePicker.kt:1371)");
            }
            androidx.compose.ui.e.Companion companion = androidx.compose.ui.e.INSTANCE;
            androidx.compose.ui.e eVarH = i3.h(companion, 0.0f, 1, null);
            Function2<p008n1.m, Integer, Unit> function2 = this.f14189a;
            Function2<p008n1.m, Integer, Unit> function3 = this.f14190b;
            Function2<p008n1.m, Integer, Unit> function4 = this.f14191c;
            d3 d3Var = this.f14192d;
            TextStyle textStyle = this.f14193e;
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.f3631a;
            androidx.compose.foundation.layout.j.m mVarK = jVar.k();
            b2.e.Companion companion2 = b2.e.INSTANCE;
            d0 d0VarA = c0.a(mVarK, companion2.k(), mVar, 0);
            int iA = p008n1.h.a(mVar, 0);
            i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarH);
            z2.g.Companion companion3 = z2.g.INSTANCE;
            Function0<z2.g> function0A = companion3.a();
            if (mVar.B() == null) {
                p008n1.h.d();
            }
            mVar.k();
            if (mVar.getInserting()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            p008n1.m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarA, companion3.e());
            z4.b(mVarA, i0VarF, companion3.g());
            Function2<z2.g, Integer, Unit> function2B = companion3.b();
            if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE, companion3.f());
            g0 g0Var = g0.f3565a;
            if (function2 == null || function3 == null) {
                eVarJ = function2 != null ? jVar.j() : jVar.f();
            } else {
                eVarJ = jVar.h();
            }
            androidx.compose.ui.e eVarH2 = i3.h(companion, 0.0f, 1, null);
            d0 d0VarB = c3.b(eVarJ, companion2.i(), mVar, 48);
            int iA2 = p008n1.h.a(mVar, 0);
            i0 i0VarF2 = mVar.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVar, eVarH2);
            Function0<z2.g> function0A2 = companion3.a();
            if (mVar.B() == null) {
                p008n1.h.d();
            }
            mVar.k();
            if (mVar.getInserting()) {
                mVar.T(function0A2);
            } else {
                mVar.g();
            }
            p008n1.m mVarA2 = z4.a(mVar);
            z4.b(mVarA2, d0VarB, companion3.e());
            z4.b(mVarA2, i0VarF2, companion3.g());
            Function2<z2.g, Integer, Unit> function2B2 = companion3.b();
            if (mVarA2.getInserting() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iA2))) {
                mVarA2.G(Integer.valueOf(iA2));
                mVarA2.c(Integer.valueOf(iA2), function2B2);
            }
            z4.b(mVarA2, eVarE2, companion3.f());
            g3 g3Var = g3.f3568a;
            if (function2 != null) {
                mVar.s(-516028300);
                jg.h(textStyle, v1.v.e(-738208900, true, new C0184a(g3Var, function2), mVar, 54), mVar, 48);
                mVar.q();
            } else {
                mVar.s(-515838022);
                mVar.q();
            }
            if (function3 == null) {
                mVar.s(-515799087);
            } else {
                mVar.s(260455984);
                function3.invoke(mVar, 0);
            }
            mVar.q();
            mVar.i();
            if (function4 == null && function2 == null && function3 == null) {
                mVar.s(-250277930);
                mVar.q();
            } else {
                mVar.s(-250360576);
                f6.c(null, 0.0f, d3Var.getDividerColor(), mVar, 0, 3);
                mVar.q();
            }
            mVar.i();
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i5 f14196a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d3 f14197b;

        b(i5 i5Var, d3 d3Var) {
            this.f14196a = i5Var;
            this.f14197b = d3Var;
        }

        public final void a(p008n1.m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(1655706771, i6, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:173)");
            }
            h3.f13031a.g(this.f14196a.g(), p2.l(androidx.compose.ui.e.INSTANCE, r4.f14186e), this.f14197b.getTitleContentColor(), mVar, 3120, 0);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i5 f14198a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i3 f14199b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ d3 f14200c;

        c(i5 i5Var, i3 i3Var, d3 d3Var) {
            this.f14198a = i5Var;
            this.f14199b = i3Var;
            this.f14200c = d3Var;
        }

        public final void a(p008n1.m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(1439279037, i6, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:180)");
            }
            h3.f13031a.d(this.f14198a.d(), this.f14198a.g(), this.f14199b, p2.l(androidx.compose.ui.e.INSTANCE, r4.f14187f), this.f14200c.getHeadlineContentColor(), mVar, 199680, 0);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$DatePicker$5\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,2305:1\n1282#2,6:2306\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$DatePicker$5\n*L\n210#1:2306,6\n*E\n"})
    static final class d implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i5 f14201a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d3 f14202b;

        d(i5 i5Var, d3 d3Var) {
            this.f14201a = i5Var;
            this.f14202b = d3Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(i5 i5Var, b6 b6Var) {
            i5Var.f(b6Var.getValue());
            return Unit.INSTANCE;
        }

        public final void b(p008n1.m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(-1483431603, i6, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:206)");
            }
            androidx.compose.ui.e eVarL = p2.l(androidx.compose.ui.e.INSTANCE, r4.P0());
            int iG = this.f14201a.g();
            boolean zChanged = mVar.changed(this.f14201a);
            final i5 i5Var = this.f14201a;
            Object objN = mVar.N();
            if (zChanged || objN == p008n1.m.INSTANCE.a()) {
                objN = new Function1() { // from class: i1.s4
                    public final Object invoke(Object obj) {
                        return r4.d.c(i5Var, (b6) obj);
                    }
                };
                mVar.G(objN);
            }
            r4.Z(eVarL, iG, (Function1) objN, this.f14202b, mVar, 6);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$DatePicker$6\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,2305:1\n1282#2,6:2306\n1282#2,6:2312\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$DatePicker$6\n*L\n225#1:2306,6\n226#1:2312,6\n*E\n"})
    static final class e implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i5 f14203a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ s0 f14204b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ i3 f14205c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ d3 f14206d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.focus.k f14207e;

        e(i5 i5Var, s0 s0Var, i3 i3Var, d3 d3Var, androidx.compose.ui.focus.k kVar) {
            this.f14203a = i5Var;
            this.f14204b = s0Var;
            this.f14205c = i3Var;
            this.f14206d = d3Var;
            this.f14207e = kVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(i5 i5Var, Long l6) {
            i5Var.a(l6);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit e(i5 i5Var, long j6) {
            i5Var.b(j6);
            return Unit.INSTANCE;
        }

        public final void c(p008n1.m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(-1346903698, i6, -1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:220)");
            }
            Long lD = this.f14203a.d();
            long jH = this.f14203a.h();
            int iG = this.f14203a.g();
            boolean zChanged = mVar.changed(this.f14203a);
            final i5 i5Var = this.f14203a;
            Object objN = mVar.N();
            if (zChanged || objN == p008n1.m.INSTANCE.a()) {
                objN = new Function1() { // from class: i1.t4
                    public final Object invoke(Object obj) {
                        return r4.e.d(i5Var, (Long) obj);
                    }
                };
                mVar.G(objN);
            }
            Function1 function1 = (Function1) objN;
            boolean zChanged2 = mVar.changed(this.f14203a);
            final i5 i5Var2 = this.f14203a;
            Object objN2 = mVar.N();
            if (zChanged2 || objN2 == p008n1.m.INSTANCE.a()) {
                objN2 = new Function1() { // from class: i1.u4
                    public final Object invoke(Object obj) {
                        return r4.e.e(i5Var2, ((Long) obj).longValue());
                    }
                };
                mVar.G(objN2);
            }
            r4.k0(lD, jH, iG, function1, (Function1) objN2, this.f14204b, this.f14203a.e(), this.f14205c, this.f14203a.c(), this.f14206d, this.f14207e, mVar, 0, 0);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            c((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.DatePickerKt$DatePickerContent$1$1", f = "DatePicker.kt", i = {}, l = {1552}, m = "invokeSuspend", n = {}, s = {})
    static final class f extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f14208o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ LazyListState f14209p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ int f14210q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(LazyListState lazyListState, int i6, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f14209p = lazyListState;
            this.f14210q = i6;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f14209p, this.f14210q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f14208o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                if (!this.f14209p.isScrollInProgress()) {
                    int firstVisibleItemIndex = this.f14209p.getFirstVisibleItemIndex();
                    int i7 = this.f14210q;
                    if (firstVisibleItemIndex != i7) {
                        LazyListState lazyListState = this.f14209p;
                        this.f14208o = 1;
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

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f14211o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ LazyListState f14212p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(LazyListState lazyListState, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f14212p = lazyListState;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f14212p, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f14211o;
            try {
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    LazyListState lazyListState = this.f14212p;
                    int firstVisibleItemIndex = lazyListState.getFirstVisibleItemIndex() + 1;
                    this.f14211o = 1;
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

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f14213o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ LazyListState f14214p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(LazyListState lazyListState, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f14214p = lazyListState;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.f14214p, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f14213o;
            try {
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    LazyListState lazyListState = this.f14214p;
                    int firstVisibleItemIndex = lazyListState.getFirstVisibleItemIndex() - 1;
                    this.f14213o = 1;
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
    static final class i implements Function3<p010z.e, p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f14215a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b2<Boolean> f14216b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p0 f14217c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ LazyListState f14218d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ IntRange f14219e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ CalendarMonth f14220f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ qc f14221g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ s0 f14222h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ d3 f14223i;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material3.DatePickerKt$DatePickerContent$2$4$2$2$1$1$1", f = "DatePicker.kt", i = {}, l = {1653}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f14224o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ LazyListState f14225p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ int f14226q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ IntRange f14227r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            final /* synthetic */ CalendarMonth f14228s;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(LazyListState lazyListState, int i6, IntRange intRange, CalendarMonth calendarMonth, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f14225p = lazyListState;
                this.f14226q = i6;
                this.f14227r = intRange;
                this.f14228s = calendarMonth;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f14225p, this.f14226q, this.f14227r, this.f14228s, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f14224o;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    LazyListState lazyListState = this.f14225p;
                    int first = (((this.f14226q - this.f14227r.getFirst()) * 12) + this.f14228s.getMonth()) - 1;
                    this.f14224o = 1;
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

        i(long j6, b2<Boolean> b2Var, p0 p0Var, LazyListState lazyListState, IntRange intRange, CalendarMonth calendarMonth, qc qcVar, s0 s0Var, d3 d3Var) {
            this.f14215a = j6;
            this.f14216b = b2Var;
            this.f14217c = p0Var;
            this.f14218d = lazyListState;
            this.f14219e = intRange;
            this.f14220f = calendarMonth;
            this.f14221g = qcVar;
            this.f14222h = s0Var;
            this.f14223i = d3Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(String str, p002g3.g0 g0Var) {
            p002g3.d0.m0(g0Var, str);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit e(p0 p0Var, b2 b2Var, LazyListState lazyListState, IntRange intRange, CalendarMonth calendarMonth, int i6) {
            r4.P(b2Var, !r4.O(b2Var));
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new a(lazyListState, i6, intRange, calendarMonth, null), 3, (Object) null);
            return Unit.INSTANCE;
        }

        public final void c(p010z.e eVar, p008n1.m mVar, int i6) {
            if (p008n1.w.P()) {
                p008n1.w.Y(1193716082, i6, -1, "androidx.compose.material3.DatePickerContent.<anonymous>.<anonymous>.<anonymous> (DatePicker.kt:1632)");
            }
            a2.Companion companion = a2.INSTANCE;
            final String strB = j1.b2.b(a2.a(wa.m3c_date_picker_year_picker_pane_title), mVar, 0);
            androidx.compose.ui.e.Companion companion2 = androidx.compose.ui.e.INSTANCE;
            boolean zChanged = mVar.changed(strB);
            Object objN = mVar.N();
            if (zChanged || objN == p008n1.m.INSTANCE.a()) {
                objN = new Function1() { // from class: i1.v4
                    public final Object invoke(Object obj) {
                        return r4.i.d(strB, (p002g3.g0) obj);
                    }
                };
                mVar.G(objN);
            }
            androidx.compose.ui.e eVarF = p002g3.u.f(companion2, false, (Function1) objN, 1, null);
            long j6 = this.f14215a;
            final b2<Boolean> b2Var = this.f14216b;
            final p0 p0Var = this.f14217c;
            final LazyListState lazyListState = this.f14218d;
            final IntRange intRange = this.f14219e;
            final CalendarMonth calendarMonth = this.f14220f;
            qc qcVar = this.f14221g;
            s0 s0Var = this.f14222h;
            d3 d3Var = this.f14223i;
            d0 d0VarA = c0.a(androidx.compose.foundation.layout.j.f3631a.k(), b2.e.INSTANCE.k(), mVar, 0);
            int iA = p008n1.h.a(mVar, 0);
            i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarF);
            z2.g.Companion companion3 = z2.g.INSTANCE;
            Function0<z2.g> function0A = companion3.a();
            if (mVar.B() == null) {
                p008n1.h.d();
            }
            mVar.k();
            if (mVar.getInserting()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            p008n1.m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarA, companion3.e());
            z4.b(mVarA, i0VarF, companion3.g());
            Function2<z2.g, Integer, Unit> function2B = companion3.b();
            if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE, companion3.f());
            g0 g0Var = g0.f3565a;
            androidx.compose.ui.e eVarP = p2.p(i3.l(companion2, x3.h.h(x3.h.h(r4.Q0() * 7) - c6.f12331a.b())), r4.O0(), 0.0f, 2, null);
            boolean zChanged2 = mVar.changed(b2Var) | mVar.P(p0Var) | mVar.changed(lazyListState) | mVar.P(intRange) | mVar.changed(calendarMonth);
            Object objN2 = mVar.N();
            if (zChanged2 || objN2 == p008n1.m.INSTANCE.a()) {
                Object obj = new Function1() { // from class: i1.w4
                    public final Object invoke(Object obj2) {
                        return r4.i.e(p0Var, b2Var, lazyListState, intRange, calendarMonth, ((Integer) obj2).intValue());
                    }
                };
                mVar.G(obj);
                objN2 = obj;
            }
            r4.z0(eVarP, j6, (Function1) objN2, qcVar, s0Var, intRange, d3Var, mVar, 6);
            f6.c(null, 0.0f, d3Var.getDividerColor(), mVar, 0, 3);
            mVar.i();
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            c((p010z.e) obj, (p008n1.m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$DatePickerHeader$1$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,2305:1\n70#2:2306\n66#2,10:2307\n77#2:2347\n79#3,6:2317\n86#3,3:2332\n89#3,2:2341\n93#3:2346\n347#4,9:2323\n356#4,3:2343\n4206#5,6:2335\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$DatePickerHeader$1$1\n*L\n1693#1:2306\n1693#1:2307,10\n1693#1:2347\n1693#1:2317,6\n1693#1:2332,3\n1693#1:2341,2\n1693#1:2346\n1693#1:2323,9\n1693#1:2343,3\n1693#1:2335,6\n*E\n"})
    static final class j implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<p008n1.m, Integer, Unit> f14229a;

        /* JADX WARN: Multi-variable type inference failed */
        j(Function2<? super p008n1.m, ? super Integer, Unit> function2) {
            this.f14229a = function2;
        }

        public final void a(p008n1.m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(1344395458, i6, -1, "androidx.compose.material3.DatePickerHeader.<anonymous>.<anonymous> (DatePicker.kt:1692)");
            }
            b2.e eVarD = b2.e.INSTANCE.d();
            Function2<p008n1.m, Integer, Unit> function2 = this.f14229a;
            androidx.compose.ui.e.Companion companion = androidx.compose.ui.e.INSTANCE;
            d0 d0VarI = androidx.compose.foundation.layout.q.i(eVarD, false);
            int iA = p008n1.h.a(mVar, 0);
            i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, companion);
            z2.g.Companion companion2 = z2.g.INSTANCE;
            Function0<z2.g> function0A = companion2.a();
            if (mVar.B() == null) {
                p008n1.h.d();
            }
            mVar.k();
            if (mVar.getInserting()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            p008n1.m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarI, companion2.e());
            z4.b(mVarA, i0VarF, companion2.g());
            Function2<z2.g, Integer, Unit> function2B = companion2.b();
            if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE, companion2.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3814a;
            function2.invoke(mVar, 0);
            mVar.i();
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$Day$2\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,2305:1\n70#2:2306\n68#2,8:2307\n77#2:2351\n79#3,6:2315\n86#3,3:2330\n89#3,2:2339\n93#3:2350\n347#4,9:2321\n356#4:2341\n357#4,2:2348\n4206#5,6:2333\n1282#6,6:2342\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$Day$2\n*L\n2033#1:2306\n2033#1:2307,8\n2033#1:2351\n2033#1:2315,6\n2033#1:2330,3\n2033#1:2339,2\n2033#1:2350\n2033#1:2321,9\n2033#1:2341\n2033#1:2348,2\n2033#1:2333,6\n2044#1:2342,6\n*E\n"})
    static final class k implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f14230a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d3 f14231b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f14232c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f14233d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f14234e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f14235f;

        k(String str, d3 d3Var, boolean z5, boolean z6, boolean z7, boolean z8) {
            this.f14230a = str;
            this.f14231b = d3Var;
            this.f14232c = z5;
            this.f14233d = z6;
            this.f14234e = z7;
            this.f14235f = z8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(p002g3.g0 g0Var) {
            return Unit.INSTANCE;
        }

        public final void b(p008n1.m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(1126347158, i6, -1, "androidx.compose.material3.Day.<anonymous> (DatePicker.kt:2032)");
            }
            androidx.compose.ui.e.Companion companion = androidx.compose.ui.e.INSTANCE;
            m1.o oVar = m1.o.f17936a;
            androidx.compose.ui.e eVarN = i3.n(companion, oVar.e(), oVar.c());
            b2.e eVarE = b2.e.INSTANCE.e();
            String str = this.f14230a;
            d3 d3Var = this.f14231b;
            boolean z5 = this.f14232c;
            boolean z6 = this.f14233d;
            boolean z7 = this.f14234e;
            boolean z8 = this.f14235f;
            d0 d0VarI = androidx.compose.foundation.layout.q.i(eVarE, false);
            int iA = p008n1.h.a(mVar, 0);
            i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVar, eVarN);
            z2.g.Companion companion2 = z2.g.INSTANCE;
            Function0<z2.g> function0A = companion2.a();
            if (mVar.B() == null) {
                p008n1.h.d();
            }
            mVar.k();
            if (mVar.getInserting()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            p008n1.m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarI, companion2.e());
            z4.b(mVarA, i0VarF, companion2.g());
            Function2<z2.g, Integer, Unit> function2B = companion2.b();
            if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE2, companion2.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3814a;
            Object objN = mVar.N();
            if (objN == p008n1.m.INSTANCE.a()) {
                objN = new Function1() { // from class: i1.x4
                    public final Object invoke(Object obj) {
                        return r4.k.c((p002g3.g0) obj);
                    }
                };
                mVar.G(objN);
            }
            jg.j(str, p002g3.u.c(companion, (Function1) objN), d3Var.e(z5, z6, z7, z8, mVar, 0).getValue().getValue(), null, 0L, null, null, null, 0L, null, u3.j.h(u3.j.INSTANCE.a()), 0L, 0, false, 0, 0, null, null, mVar, 0, 0, 261112);
            mVar.i();
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$DisplayModeToggleButton$1\n+ 2 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,2305:1\n153#2:2306\n150#2:2313\n1282#3,6:2307\n1282#3,6:2314\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$DisplayModeToggleButton$1\n*L\n1414#1:2306\n1421#1:2313\n1411#1:2307,6\n1418#1:2314,6\n*E\n"})
    static final class l implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f14236a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<b6, Unit> f14237b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.e f14238c;

        /* JADX WARN: Multi-variable type inference failed */
        l(int i6, Function1<? super b6, Unit> function1, androidx.compose.ui.e eVar) {
            this.f14236a = i6;
            this.f14237b = function1;
            this.f14238c = eVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(Function1 function1) {
            function1.invoke(b6.c(b6.INSTANCE.a()));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit e(Function1 function1) {
            function1.invoke(b6.c(b6.INSTANCE.b()));
            return Unit.INSTANCE;
        }

        public final void c(p008n1.m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(-1734512197, i6, -1, "androidx.compose.material3.DisplayModeToggleButton.<anonymous> (DatePicker.kt:1408)");
            }
            if (b6.f(this.f14236a, b6.INSTANCE.b())) {
                mVar.s(-101264927);
                m2.d dVarE = m1.f15959a.e();
                a2.Companion companion = a2.INSTANCE;
                String strB = j1.b2.b(a2.a(wa.m3c_date_picker_switch_to_input_mode), mVar, 0);
                boolean zChanged = mVar.changed(this.f14237b);
                final Function1<b6, Unit> function1 = this.f14237b;
                Object objN = mVar.N();
                if (zChanged || objN == p008n1.m.INSTANCE.a()) {
                    objN = new Function0() { // from class: i1.y4
                        public final Object invoke() {
                            return r4.l.d(function1);
                        }
                    };
                    mVar.G(objN);
                }
                r4.d0((Function0) objN, dVarE, strB, this.f14238c, false, mVar, 0, 16);
                mVar.q();
            } else {
                mVar.s(-100967048);
                m2.d dVarD = m1.f15959a.d();
                a2.Companion companion2 = a2.INSTANCE;
                String strB2 = j1.b2.b(a2.a(wa.m3c_date_picker_switch_to_calendar_mode), mVar, 0);
                boolean zChanged2 = mVar.changed(this.f14237b);
                final Function1<b6, Unit> function2 = this.f14237b;
                Object objN2 = mVar.N();
                if (zChanged2 || objN2 == p008n1.m.INSTANCE.a()) {
                    objN2 = new Function0() { // from class: i1.z4
                        public final Object invoke() {
                            return r4.l.e(function2);
                        }
                    };
                    mVar.G(objN2);
                }
                r4.d0((Function0) objN2, dVarD, strB2, this.f14238c, false, mVar, 0, 16);
                mVar.q();
            }
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            c((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$HorizontalMonthsList$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,2305:1\n1282#2,6:2306\n1282#2,6:2312\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$HorizontalMonthsList$1\n*L\n1727#1:2306,6\n1732#1:2312,6\n*E\n"})
    static final class m implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ LazyListState f14239a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ IntRange f14240b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ s0 f14241c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ CalendarMonth f14242d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function1<Long, Unit> f14243e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ CalendarDate f14244f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Long f14245g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ i3 f14246h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ qc f14247i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ d3 f14248j;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$HorizontalMonthsList$1$2$1$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,2305:1\n70#2:2306\n67#2,9:2307\n77#2:2346\n79#3,6:2316\n86#3,3:2331\n89#3,2:2340\n93#3:2345\n347#4,9:2322\n356#4,3:2342\n4206#5,6:2334\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$HorizontalMonthsList$1$2$1$1\n*L\n1735#1:2306\n1735#1:2307,9\n1735#1:2346\n1735#1:2316,6\n1735#1:2331,3\n1735#1:2340,2\n1735#1:2345\n1735#1:2322,9\n1735#1:2342,3\n1735#1:2334,6\n*E\n"})
        static final class a implements Function4<i0.h, Integer, p008n1.m, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ s0 f14249a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ CalendarMonth f14250b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Function1<Long, Unit> f14251c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ CalendarDate f14252d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ Long f14253e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ i3 f14254f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ qc f14255g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ d3 f14256h;

            /* JADX WARN: Multi-variable type inference failed */
            a(s0 s0Var, CalendarMonth calendarMonth, Function1<? super Long, Unit> function1, CalendarDate calendarDate, Long l6, i3 i3Var, qc qcVar, d3 d3Var) {
                this.f14249a = s0Var;
                this.f14250b = calendarMonth;
                this.f14251c = function1;
                this.f14252d = calendarDate;
                this.f14253e = l6;
                this.f14254f = i3Var;
                this.f14255g = qcVar;
                this.f14256h = d3Var;
            }

            public final void a(i0.h hVar, int i6, p008n1.m mVar, int i7) {
                int i8;
                if ((i7 & 6) == 0) {
                    i8 = i7 | (mVar.changed(hVar) ? 4 : 2);
                } else {
                    i8 = i7;
                }
                if ((i7 & 48) == 0) {
                    i8 |= mVar.w(i6) ? 32 : 16;
                }
                if (!mVar.e((i8 & 147) != 146, i8 & 1)) {
                    mVar.n();
                    return;
                }
                if (p008n1.w.P()) {
                    p008n1.w.Y(72599078, i8, -1, "androidx.compose.material3.HorizontalMonthsList.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DatePicker.kt:1733)");
                }
                CalendarMonth calendarMonthM = this.f14249a.m(this.f14250b, i6);
                androidx.compose.ui.e eVarD = i0.h.d(hVar, androidx.compose.ui.e.INSTANCE, 0.0f, 1, null);
                Function1<Long, Unit> function1 = this.f14251c;
                CalendarDate calendarDate = this.f14252d;
                Long l6 = this.f14253e;
                i3 i3Var = this.f14254f;
                qc qcVar = this.f14255g;
                d3 d3Var = this.f14256h;
                s0 s0Var = this.f14249a;
                d0 d0VarI = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), false);
                int iA = p008n1.h.a(mVar, 0);
                i0 i0VarF = mVar.f();
                androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarD);
                z2.g.Companion companion = z2.g.INSTANCE;
                Function0<z2.g> function0A = companion.a();
                if (mVar.B() == null) {
                    p008n1.h.d();
                }
                mVar.k();
                if (mVar.getInserting()) {
                    mVar.T(function0A);
                } else {
                    mVar.g();
                }
                p008n1.m mVarA = z4.a(mVar);
                z4.b(mVarA, d0VarI, companion.e());
                z4.b(mVarA, i0VarF, companion.g());
                Function2<z2.g, Integer, Unit> function2B = companion.b();
                if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE, companion.f());
                androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3814a;
                r4.f0(calendarMonthM, function1, calendarDate.getUtcTimeMillis(), l6, null, null, i3Var, qcVar, d3Var, s0Var.getLocale(), mVar, 221184);
                mVar.i();
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                a((i0.h) obj, ((Number) obj2).intValue(), (p008n1.m) obj3, ((Number) obj4).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        m(LazyListState lazyListState, IntRange intRange, s0 s0Var, CalendarMonth calendarMonth, Function1<? super Long, Unit> function1, CalendarDate calendarDate, Long l6, i3 i3Var, qc qcVar, d3 d3Var) {
            this.f14239a = lazyListState;
            this.f14240b = intRange;
            this.f14241c = s0Var;
            this.f14242d = calendarMonth;
            this.f14243e = function1;
            this.f14244f = calendarDate;
            this.f14245g = l6;
            this.f14246h = i3Var;
            this.f14247i = qcVar;
            this.f14248j = d3Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit f(p002g3.g0 g0Var) {
            p002g3.d0.j0(g0Var, new ScrollAxisRange(new Function0() { // from class: i1.c5
                public final Object invoke() {
                    return Float.valueOf(r4.m.g());
                }
            }, new Function0() { // from class: i1.d5
                public final Object invoke() {
                    return Float.valueOf(r4.m.h());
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
        public static final Unit i(IntRange intRange, s0 s0Var, CalendarMonth calendarMonth, Function1 function1, CalendarDate calendarDate, Long l6, i3 i3Var, qc qcVar, d3 d3Var, LazyListScope lazyListScope) {
            LazyListScope.items$default(lazyListScope, r4.R0(intRange), null, null, v1.v.c(72599078, true, new a(s0Var, calendarMonth, function1, calendarDate, l6, i3Var, qcVar, d3Var)), 6, null);
            return Unit.INSTANCE;
        }

        public final void e(p008n1.m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(1504086906, i6, -1, "androidx.compose.material3.HorizontalMonthsList.<anonymous> (DatePicker.kt:1721)");
            }
            androidx.compose.ui.e.Companion companion = androidx.compose.ui.e.INSTANCE;
            Object objN = mVar.N();
            p008n1.m.Companion companion2 = p008n1.m.INSTANCE;
            if (objN == companion2.a()) {
                objN = new Function1() { // from class: i1.a5
                    public final Object invoke(Object obj) {
                        return r4.m.f((p002g3.g0) obj);
                    }
                };
                mVar.G(objN);
            }
            androidx.compose.ui.e eVarF = p002g3.u.f(companion, false, (Function1) objN, 1, null);
            LazyListState lazyListState = this.f14239a;
            w0 w0VarP = h3.f13031a.p(lazyListState, null, mVar, 384, 2);
            boolean zP = mVar.P(this.f14240b) | mVar.P(this.f14241c) | mVar.changed(this.f14242d) | mVar.changed(this.f14243e) | mVar.changed(this.f14244f) | mVar.changed(this.f14245g) | mVar.P(this.f14246h) | mVar.changed(this.f14247i) | mVar.changed(this.f14248j);
            final IntRange intRange = this.f14240b;
            final s0 s0Var = this.f14241c;
            final CalendarMonth calendarMonth = this.f14242d;
            final Function1<Long, Unit> function1 = this.f14243e;
            final CalendarDate calendarDate = this.f14244f;
            final Long l6 = this.f14245g;
            final i3 i3Var = this.f14246h;
            final qc qcVar = this.f14247i;
            final d3 d3Var = this.f14248j;
            Object objN2 = mVar.N();
            if (zP || objN2 == companion2.a()) {
                objN2 = new Function1() { // from class: i1.b5
                    public final Object invoke(Object obj) {
                        return r4.m.i(intRange, s0Var, calendarMonth, function1, calendarDate, l6, i3Var, qcVar, d3Var, (LazyListScope) obj);
                    }
                };
                mVar.G(objN2);
            }
            LazyDslKt.LazyRow(eVarF, lazyListState, null, false, null, null, w0VarP, false, null, (Function1) objN2, mVar, 0, 444);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            e((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.DatePickerKt$HorizontalMonthsList$2$1", f = "DatePicker.kt", i = {}, l = {1754}, m = "invokeSuspend", n = {}, s = {})
    static final class n extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f14257o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ LazyListState f14258p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Function1<Long, Unit> f14259q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ s0 f14260r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ IntRange f14261s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        n(LazyListState lazyListState, Function1<? super Long, Unit> function1, s0 s0Var, IntRange intRange, Continuation<? super n> continuation) {
            super(2, continuation);
            this.f14258p = lazyListState;
            this.f14259q = function1;
            this.f14260r = s0Var;
            this.f14261s = intRange;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new n(this.f14258p, this.f14259q, this.f14260r, this.f14261s, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f14257o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                LazyListState lazyListState = this.f14258p;
                Function1<Long, Unit> function1 = this.f14259q;
                s0 s0Var = this.f14260r;
                IntRange intRange = this.f14261s;
                this.f14257o = 1;
                if (r4.U0(lazyListState, function1, s0Var, intRange, this) == coroutine_suspended) {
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
    static final class o implements Function3<ui, p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f14262a;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a implements Function2<p008n1.m, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f14263a;

            a(String str) {
                this.f14263a = str;
            }

            public final void a(p008n1.m mVar, int i6) {
                if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                    mVar.n();
                    return;
                }
                if (p008n1.w.P()) {
                    p008n1.w.Y(1905952188, i6, -1, "androidx.compose.material3.IconButtonWithTooltip.<anonymous>.<anonymous> (DatePicker.kt:2283)");
                }
                jg.j(this.f14263a, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, mVar, 0, 0, 262142);
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((p008n1.m) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        o(String str) {
            this.f14262a = str;
        }

        public final void a(ui uiVar, p008n1.m mVar, int i6) {
            int i7;
            if ((i6 & 6) == 0) {
                i7 = i6 | ((i6 & 8) == 0 ? mVar.changed(uiVar) : mVar.P(uiVar) ? 4 : 2);
            } else {
                i7 = i6;
            }
            if (!mVar.e((i7 & 19) != 18, i7 & 1)) {
                mVar.n();
                return;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(-456272562, i7, -1, "androidx.compose.material3.IconButtonWithTooltip.<anonymous> (DatePicker.kt:2283)");
            }
            ri.g(uiVar, null, null, 0.0f, null, 0L, 0L, 0.0f, 0.0f, v1.v.e(1905952188, true, new a(this.f14262a), mVar, 54), mVar, (i7 & 14) | 805306368, 255);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((ui) obj, (p008n1.m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class p implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f14264a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.e f14265b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f14266c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ m2.d f14267d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f14268e;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a implements Function2<p008n1.m, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ m2.d f14269a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f14270b;

            a(m2.d dVar, String str) {
                this.f14269a = dVar;
                this.f14270b = str;
            }

            public final void a(p008n1.m mVar, int i6) {
                if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                    mVar.n();
                    return;
                }
                if (p008n1.w.P()) {
                    p008n1.w.Y(-1301085432, i6, -1, "androidx.compose.material3.IconButtonWithTooltip.<anonymous>.<anonymous> (DatePicker.kt:2287)");
                }
                p7.e(this.f14269a, this.f14270b, null, 0L, mVar, 0, 12);
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((p008n1.m) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        p(Function0<Unit> function0, androidx.compose.ui.e eVar, boolean z5, m2.d dVar, String str) {
            this.f14264a = function0;
            this.f14265b = eVar;
            this.f14266c = z5;
            this.f14267d = dVar;
            this.f14268e = str;
        }

        public final void a(p008n1.m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(-1124908186, i6, -1, "androidx.compose.material3.IconButtonWithTooltip.<anonymous> (DatePicker.kt:2286)");
            }
            C0309l7.c(this.f14264a, this.f14265b, this.f14266c, null, null, null, v1.v.e(-1301085432, true, new a(this.f14267d, this.f14268e), mVar, 54), mVar, 1572864, 56);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$MonthsNavigation$1$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,2305:1\n1282#2,6:2306\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$MonthsNavigation$1$1\n*L\n2208#1:2306,6\n*E\n"})
    static final class q implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f14271a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d3 f14272b;

        q(String str, d3 d3Var) {
            this.f14271a = str;
            this.f14272b = d3Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(String str, p002g3.g0 g0Var) {
            p002g3.d0.l0(g0Var, p002g3.g.INSTANCE.b());
            p002g3.d0.f0(g0Var, str);
            return Unit.INSTANCE;
        }

        public final void b(p008n1.m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(619076006, i6, -1, "androidx.compose.material3.MonthsNavigation.<anonymous>.<anonymous> (DatePicker.kt:2204)");
            }
            String str = this.f14271a;
            androidx.compose.ui.e.Companion companion = androidx.compose.ui.e.INSTANCE;
            boolean zChanged = mVar.changed(str);
            final String str2 = this.f14271a;
            Object objN = mVar.N();
            if (zChanged || objN == p008n1.m.INSTANCE.a()) {
                objN = new Function1() { // from class: i1.e5
                    public final Object invoke(Object obj) {
                        return r4.q.c(str2, (p002g3.g0) obj);
                    }
                };
                mVar.G(objN);
            }
            jg.j(str, p002g3.u.f(companion, false, (Function1) objN, 1, null), this.f14272b.getNavigationContentColor(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, mVar, 0, 0, 262136);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$MonthsNavigation$1$2\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n*L\n1#1,2305:1\n99#2:2306\n95#2,10:2307\n106#2:2349\n79#3,6:2317\n86#3,3:2332\n89#3,2:2341\n93#3:2348\n347#4,9:2323\n356#4:2343\n357#4,2:2346\n4206#5,6:2335\n105#6:2344\n102#6:2345\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$MonthsNavigation$1$2\n*L\n2221#1:2306\n2221#1:2307,10\n2221#1:2349\n2221#1:2317,6\n2221#1:2332,3\n2221#1:2341,2\n2221#1:2348\n2221#1:2323,9\n2221#1:2343\n2221#1:2346,2\n2221#1:2335,6\n2226#1:2344\n2233#1:2345\n*E\n"})
    static final class r implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f14273a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f14274b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f14275c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f14276d;

        r(Function0<Unit> function0, boolean z5, Function0<Unit> function1, boolean z6) {
            this.f14273a = function0;
            this.f14274b = z5;
            this.f14275c = function1;
            this.f14276d = z6;
        }

        public final void a(p008n1.m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(-128317193, i6, -1, "androidx.compose.material3.MonthsNavigation.<anonymous>.<anonymous> (DatePicker.kt:2220)");
            }
            Function0<Unit> function0 = this.f14273a;
            boolean z5 = this.f14274b;
            Function0<Unit> function1 = this.f14275c;
            boolean z6 = this.f14276d;
            androidx.compose.ui.e.Companion companion = androidx.compose.ui.e.INSTANCE;
            d0 d0VarB = c3.b(androidx.compose.foundation.layout.j.f3631a.j(), b2.e.INSTANCE.l(), mVar, 0);
            int iA = p008n1.h.a(mVar, 0);
            i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, companion);
            z2.g.Companion companion2 = z2.g.INSTANCE;
            Function0<z2.g> function0A = companion2.a();
            if (mVar.B() == null) {
                p008n1.h.d();
            }
            mVar.k();
            if (mVar.getInserting()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            p008n1.m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarB, companion2.e());
            z4.b(mVarA, i0VarF, companion2.g());
            Function2<z2.g, Integer, Unit> function2B = companion2.b();
            if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE, companion2.f());
            g3 g3Var = g3.f3568a;
            l1 l1Var = l1.f15941a;
            m2.d dVarA = l1Var.a();
            a2.Companion companion3 = a2.INSTANCE;
            r4.d0(function0, dVarA, j1.b2.b(a2.a(wa.m3c_date_picker_switch_to_previous_month), mVar, 0), null, z5, mVar, 0, 8);
            r4.d0(function1, l1Var.b(), j1.b2.b(a2.a(wa.m3c_date_picker_switch_to_next_month), mVar, 0), null, z6, mVar, 0, 8);
            mVar.i();
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class s implements Function4<p010z.b, b6, p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Long f14277a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f14278b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function1<Long, Unit> f14279c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function1<Long, Unit> f14280d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ s0 f14281e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ IntRange f14282f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ i3 f14283g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ qc f14284h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ d3 f14285i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.focus.k f14286j;

        /* JADX WARN: Multi-variable type inference failed */
        s(Long l6, long j6, Function1<? super Long, Unit> function1, Function1<? super Long, Unit> function2, s0 s0Var, IntRange intRange, i3 i3Var, qc qcVar, d3 d3Var, androidx.compose.ui.focus.k kVar) {
            this.f14277a = l6;
            this.f14278b = j6;
            this.f14279c = function1;
            this.f14280d = function2;
            this.f14281e = s0Var;
            this.f14282f = intRange;
            this.f14283g = i3Var;
            this.f14284h = qcVar;
            this.f14285i = d3Var;
            this.f14286j = kVar;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void a(p010z.b bVar, int i6, p008n1.m mVar, int i7) throws NoWhenBranchMatchedException {
            if (p008n1.w.P()) {
                p008n1.w.Y(1838500091, i7, -1, "androidx.compose.material3.SwitchableDateEntryContent.<anonymous> (DatePicker.kt:1498)");
            }
            b6.Companion companion = b6.INSTANCE;
            if (b6.f(i6, companion.b())) {
                mVar.s(1567031954);
                r4.M(this.f14277a, this.f14278b, this.f14279c, this.f14280d, this.f14281e, this.f14282f, this.f14283g, this.f14284h, this.f14285i, mVar, 0);
                mVar.q();
            } else if (b6.f(i6, companion.a())) {
                mVar.s(1567050592);
                z2.g(this.f14277a, this.f14279c, this.f14281e, this.f14282f, this.f14283g, this.f14284h, this.f14285i, this.f14286j, mVar, 0);
                mVar.q();
            } else {
                mVar.s(1334373351);
                mVar.q();
            }
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) throws NoWhenBranchMatchedException {
            a((p010z.b) obj, ((b6) obj2).getValue(), (p008n1.m) obj3, ((Number) obj4).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$Year$2\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,2305:1\n70#2:2306\n68#2,8:2307\n77#2:2351\n79#3,6:2315\n86#3,3:2330\n89#3,2:2339\n93#3:2350\n347#4,9:2321\n356#4:2341\n357#4,2:2348\n4206#5,6:2333\n1282#6,6:2342\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$Year$2\n*L\n2158#1:2306\n2158#1:2307,8\n2158#1:2351\n2158#1:2315,6\n2158#1:2330,3\n2158#1:2339,2\n2158#1:2350\n2158#1:2321,9\n2158#1:2341\n2158#1:2348,2\n2158#1:2333,6\n2162#1:2342,6\n*E\n"})
    static final class t implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f14287a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d3 f14288b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f14289c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f14290d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f14291e;

        t(String str, d3 d3Var, boolean z5, boolean z6, boolean z7) {
            this.f14287a = str;
            this.f14288b = d3Var;
            this.f14289c = z5;
            this.f14290d = z6;
            this.f14291e = z7;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(p002g3.g0 g0Var) {
            return Unit.INSTANCE;
        }

        public final void b(p008n1.m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(-564400443, i6, -1, "androidx.compose.material3.Year.<anonymous> (DatePicker.kt:2157)");
            }
            androidx.compose.ui.e.Companion companion = androidx.compose.ui.e.INSTANCE;
            androidx.compose.ui.e eVarH = i3.h(companion, 0.0f, 1, null);
            b2.e eVarE = b2.e.INSTANCE.e();
            String str = this.f14287a;
            d3 d3Var = this.f14288b;
            boolean z5 = this.f14289c;
            boolean z6 = this.f14290d;
            boolean z7 = this.f14291e;
            d0 d0VarI = androidx.compose.foundation.layout.q.i(eVarE, false);
            int iA = p008n1.h.a(mVar, 0);
            i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVar, eVarH);
            z2.g.Companion companion2 = z2.g.INSTANCE;
            Function0<z2.g> function0A = companion2.a();
            if (mVar.B() == null) {
                p008n1.h.d();
            }
            mVar.k();
            if (mVar.getInserting()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            p008n1.m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarI, companion2.e());
            z4.b(mVarA, i0VarF, companion2.g());
            Function2<z2.g, Integer, Unit> function2B = companion2.b();
            if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE2, companion2.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3814a;
            Object objN = mVar.N();
            if (objN == p008n1.m.INSTANCE.a()) {
                objN = new Function1() { // from class: i1.f5
                    public final Object invoke(Object obj) {
                        return r4.t.c((p002g3.g0) obj);
                    }
                };
                mVar.G(objN);
            }
            jg.j(str, p002g3.u.c(companion, (Function1) objN), d3Var.p(z5, z6, z7, mVar, 0).getValue().getValue(), null, 0L, null, null, null, 0L, null, u3.j.h(u3.j.INSTANCE.a()), 0L, 0, false, 0, 0, null, null, mVar, 0, 0, 261112);
            mVar.i();
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$YearPicker$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,2305:1\n1282#2,6:2306\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$YearPicker$1\n*L\n2087#1:2306,6\n*E\n"})
    static final class u implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ s0 f14292a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f14293b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ IntRange f14294c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.e f14295d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ d3 f14296e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function1<Integer, Unit> f14297f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ qc f14298g;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$YearPicker$1$1$1$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n+ 4 DatePicker.jvm.kt\nandroidx/compose/material3/DatePicker_jvmKt\n*L\n1#1,2305:1\n1282#2,6:2306\n108#3:2312\n29#4:2313\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$YearPicker$1$1$1$1\n*L\n2100#1:2306,6\n2104#1:2312\n2103#1:2313\n*E\n"})
        static final class a implements Function4<j0.d0, Integer, p008n1.m, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ IntRange f14299a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ s0 f14300b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ int f14301c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ int f14302d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ Function1<Integer, Unit> f14303e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ qc f14304f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ d3 f14305g;

            /* JADX WARN: Multi-variable type inference failed */
            a(IntRange intRange, s0 s0Var, int i6, int i7, Function1<? super Integer, Unit> function1, qc qcVar, d3 d3Var) {
                this.f14299a = intRange;
                this.f14300b = s0Var;
                this.f14301c = i6;
                this.f14302d = i7;
                this.f14303e = function1;
                this.f14304f = qcVar;
                this.f14305g = d3Var;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit c(Function1 function1, int i6) {
                function1.invoke(Integer.valueOf(i6));
                return Unit.INSTANCE;
            }

            public final void b(j0.d0 d0Var, int i6, p008n1.m mVar, int i7) {
                int i8;
                if ((i7 & 48) == 0) {
                    i8 = i7 | (mVar.w(i6) ? 32 : 16);
                } else {
                    i8 = i7;
                }
                if (!mVar.e((i8 & 145) != 144, i8 & 1)) {
                    mVar.n();
                    return;
                }
                if (p008n1.w.P()) {
                    p008n1.w.Y(674613074, i8, -1, "androidx.compose.material3.YearPicker.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DatePicker.kt:2088)");
                }
                final int first = i6 + this.f14299a.getFirst();
                String strC = a1.c(first, 0, 0, false, this.f14300b.getLocale(), 7, null);
                androidx.compose.ui.e.Companion companion = androidx.compose.ui.e.INSTANCE;
                m1.o oVar = m1.o.f17936a;
                androidx.compose.ui.e eVarN = i3.n(companion, oVar.v(), oVar.u());
                boolean z5 = first == this.f14301c;
                boolean z6 = first == this.f14302d;
                boolean zChanged = mVar.changed(this.f14303e) | mVar.w(first);
                final Function1<Integer, Unit> function1 = this.f14303e;
                Object objN = mVar.N();
                if (zChanged || objN == p008n1.m.INSTANCE.a()) {
                    objN = new Function0() { // from class: i1.h5
                        public final Object invoke() {
                            return r4.u.a.c(function1, first);
                        }
                    };
                    mVar.G(objN);
                }
                boolean zB = this.f14304f.b(first);
                a2.Companion companion2 = a2.INSTANCE;
                String str = String.format(j1.b2.b(a2.a(wa.m3c_date_picker_navigate_to_year_description), mVar, 0), Arrays.copyOf(new Object[]{strC}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                r4.w0(strC, eVarN, z5, z6, (Function0) objN, zB, str, this.f14305g, mVar, 48);
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                b((j0.d0) obj, ((Number) obj2).intValue(), (p008n1.m) obj3, ((Number) obj4).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        u(s0 s0Var, long j6, IntRange intRange, androidx.compose.ui.e eVar, d3 d3Var, Function1<? super Integer, Unit> function1, qc qcVar) {
            this.f14292a = s0Var;
            this.f14293b = j6;
            this.f14294c = intRange;
            this.f14295d = eVar;
            this.f14296e = d3Var;
            this.f14297f = function1;
            this.f14298g = qcVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(IntRange intRange, s0 s0Var, int i6, int i7, Function1 function1, qc qcVar, d3 d3Var, LazyGridScope lazyGridScope) {
            LazyGridScope.items$default(lazyGridScope, CollectionsKt.count(intRange), null, null, null, v1.v.c(674613074, true, new a(intRange, s0Var, i6, i7, function1, qcVar, d3Var)), 14, null);
            return Unit.INSTANCE;
        }

        public final void b(p008n1.m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(1301915789, i6, -1, "androidx.compose.material3.YearPicker.<anonymous> (DatePicker.kt:2070)");
            }
            s0 s0Var = this.f14292a;
            final int year = s0Var.i(s0Var.j()).getYear();
            final int year2 = this.f14292a.h(this.f14293b).getYear();
            LazyGridState lazyGridStateG = androidx.compose.foundation.lazy.grid.b.g(Math.max(0, (year2 - this.f14294c.getFirst()) - 3), 0, mVar, 0, 2);
            j0.b.a aVar = new j0.b.a(3);
            androidx.compose.ui.e eVarD = androidx.compose.foundation.h.d(this.f14295d, this.f14296e.getContainerColor(), null, 2, null);
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.f3631a;
            androidx.compose.foundation.layout.j.f fVarI = jVar.i();
            androidx.compose.foundation.layout.j.f fVarR = jVar.r(r4.f14188g);
            boolean zP = mVar.P(this.f14294c) | mVar.P(this.f14292a) | mVar.w(year2) | mVar.w(year) | mVar.changed(this.f14297f) | mVar.changed(this.f14298g) | mVar.changed(this.f14296e);
            final IntRange intRange = this.f14294c;
            final s0 s0Var2 = this.f14292a;
            final Function1<Integer, Unit> function1 = this.f14297f;
            final qc qcVar = this.f14298g;
            final d3 d3Var = this.f14296e;
            Object objN = mVar.N();
            if (zP || objN == p008n1.m.INSTANCE.a()) {
                Function1 function2 = new Function1() { // from class: i1.g5
                    public final Object invoke(Object obj) {
                        return r4.u.c(intRange, s0Var2, year2, year, function1, qcVar, d3Var, (LazyGridScope) obj);
                    }
                };
                mVar.G(function2);
                objN = function2;
            }
            LazyGridDslKt.LazyVerticalGrid(aVar, eVarD, lazyGridStateG, null, false, fVarR, fVarI, null, false, null, (Function1) objN, mVar, 1769472, 0, 920);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$YearPickerMenuButton$1\n+ 2 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n*L\n1#1,2305:1\n99#2:2306\n96#2:2307\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$YearPickerMenuButton$1\n*L\n2263#1:2306\n2265#1:2307\n*E\n"})
    static final class v implements Function3<f3, p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<p008n1.m, Integer, Unit> f14306a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f14307b;

        /* JADX WARN: Multi-variable type inference failed */
        v(Function2<? super p008n1.m, ? super Integer, Unit> function2, boolean z5) {
            this.f14306a = function2;
            this.f14307b = z5;
        }

        public final void a(f3 f3Var, p008n1.m mVar, int i6) {
            String strB;
            if (!mVar.e((i6 & 17) != 16, i6 & 1)) {
                mVar.n();
                return;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(1899489890, i6, -1, "androidx.compose.material3.YearPickerMenuButton.<anonymous> (DatePicker.kt:2256)");
            }
            this.f14306a.invoke(mVar, 0);
            androidx.compose.ui.e.Companion companion = androidx.compose.ui.e.INSTANCE;
            l3.a(i3.r(companion, r0.f14160a.l()), mVar, 6);
            m2.d dVarA = m1.f15959a.a();
            if (this.f14307b) {
                mVar.s(1509384391);
                a2.Companion companion2 = a2.INSTANCE;
                strB = j1.b2.b(a2.a(wa.m3c_date_picker_switch_to_day_selection), mVar, 0);
                mVar.q();
            } else {
                mVar.s(1509478662);
                a2.Companion companion3 = a2.INSTANCE;
                strB = j1.b2.b(a2.a(wa.m3c_date_picker_switch_to_year_selection), mVar, 0);
                mVar.q();
            }
            p7.e(dVarA, strB, f2.k.a(companion, this.f14307b ? 180.0f : 0.0f), 0L, mVar, 0, 8);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((f3) obj, (p008n1.m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class w<T> implements po0.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ LazyListState f14308a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<Long, Unit> f14309b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ s0 f14310c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ IntRange f14311d;

        /* JADX WARN: Multi-variable type inference failed */
        w(LazyListState lazyListState, Function1<? super Long, Unit> function1, s0 s0Var, IntRange intRange) {
            this.f14308a = lazyListState;
            this.f14309b = function1;
            this.f14310c = s0Var;
            this.f14311d = intRange;
        }

        public final Object a(int i6, Continuation<? super Unit> continuation) {
            int firstVisibleItemIndex = this.f14308a.getFirstVisibleItemIndex() / 12;
            this.f14309b.invoke(Boxing.boxLong(this.f14310c.g(this.f14311d.getFirst() + firstVisibleItemIndex, (this.f14308a.getFirstVisibleItemIndex() % 12) + 1).getStartUtcTimeMillis()));
            return Unit.INSTANCE;
        }

        public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return a(((Number) obj).intValue(), continuation);
        }
    }

    static {
        float f6 = 12;
        f14184c = x3.h.h(f6);
        f14185d = p2.i(0.0f, 0.0f, x3.h.h(f6), x3.h.h(f6), 3, null);
        float f7 = 24;
        float f8 = 16;
        f14186e = p2.i(x3.h.h(f7), x3.h.h(f8), x3.h.h(f6), 0.0f, 8, null);
        f14187f = p2.i(x3.h.h(f7), 0.0f, x3.h.h(f6), x3.h.h(f6), 2, null);
        f14188g = x3.h.h(f8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A0(androidx.compose.ui.e eVar, long j6, Function1 function1, qc qcVar, s0 s0Var, IntRange intRange, d3 d3Var, int i6, p008n1.m mVar, int i7) {
        z0(eVar, j6, function1, qcVar, s0Var, intRange, d3Var, mVar, b3.a(i6 | 1));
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
    private static final void B0(final Function0<Unit> function0, final boolean z5, androidx.compose.ui.e eVar, final Function2<? super p008n1.m, ? super Integer, Unit> function2, p008n1.m mVar, final int i6, final int i7) {
        Function0<Unit> function1;
        int i8;
        androidx.compose.ui.e eVar2;
        int i9;
        boolean z6;
        final androidx.compose.ui.e eVar3;
        w3 w3VarC;
        androidx.compose.ui.e eVar4;
        p008n1.m mVarA = mVar.A(-709923073);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
            function1 = function0;
        } else if ((i6 & 6) == 0) {
            function1 = function0;
            i8 = (mVarA.P(function1) ? 4 : 2) | i6;
        } else {
            function1 = function0;
            i8 = i6;
        }
        if ((i7 & 2) != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= mVarA.t(z5) ? 32 : 16;
        }
        int i10 = i7 & 4;
        if (i10 == 0) {
            if ((i6 & 384) == 0) {
                eVar2 = eVar;
                i8 |= mVarA.changed(eVar2) ? 256 : 128;
            }
            if ((i7 & 8) != 0) {
                i8 |= 3072;
            } else if ((i6 & 3072) == 0) {
                if (mVarA.P(function2)) {
                    i9 = 2048;
                } else {
                    i9 = 1024;
                }
                i8 |= i9;
            }
            if ((i8 & 1171) != 1170) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (mVarA.e(z6, i8 & 1)) {
                if (i10 != 0) {
                    eVar4 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if (p008n1.w.P()) {
                    p008n1.w.Y(-709923073, i8, -1, "androidx.compose.material3.YearPickerMenuButton (DatePicker.kt:2247)");
                }
                eVar2 = eVar4;
                C0311y0.m(function1, eVar2, false, o0.h.g(), r0.f14160a.w(0L, ((androidx.compose.ui.graphics.i0) mVarA.l(r2.a())).getValue(), 0L, 0L, mVarA, 24576, 13), null, null, null, null, v1.v.e(1899489890, true, new v(function2, z5), mVarA, 54), mVarA, (i8 & 14) | 807075840 | ((i8 >> 3) & 112), 388);
                mVarA = mVarA;
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
            } else {
                mVarA.n();
            }
            eVar3 = eVar2;
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.a4
                    public final Object invoke(Object obj, Object obj2) {
                        return r4.C0(function0, z5, eVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        eVar2 = eVar;
        if ((i7 & 8) != 0) {
            i8 |= 3072;
        } else if ((i6 & 3072) == 0) {
            if (mVarA.P(function2)) {
                i9 = 2048;
            } else {
                i9 = 1024;
            }
            i8 |= i9;
        }
        if ((i8 & 1171) != 1170) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (mVarA.e(z6, i8 & 1)) {
            if (i10 != 0) {
                eVar4 = androidx.compose.ui.e.INSTANCE;
            } else {
                eVar4 = eVar2;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(-709923073, i8, -1, "androidx.compose.material3.YearPickerMenuButton (DatePicker.kt:2247)");
            }
            eVar2 = eVar4;
            C0311y0.m(function1, eVar2, false, o0.h.g(), r0.f14160a.w(0L, ((androidx.compose.ui.graphics.i0) mVarA.l(r2.a())).getValue(), 0L, 0L, mVarA, 24576, 13), null, null, null, null, v1.v.e(1899489890, true, new v(function2, z5), mVarA, 54), mVarA, (i8 & 14) | 807075840 | ((i8 >> 3) & 112), 388);
            mVarA = mVarA;
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        } else {
            mVarA.n();
        }
        eVar3 = eVar2;
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.a4
                public final Object invoke(Object obj, Object obj2) {
                    return r4.C0(function0, z5, eVar3, function2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C0(Function0 function0, boolean z5, androidx.compose.ui.e eVar, Function2 function2, int i6, int i7, p008n1.m mVar, int i8) {
        B0(function0, z5, eVar, function2, mVar, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    public static final void H(@NotNull final androidx.compose.ui.e eVar, @Nullable final Function2<? super p008n1.m, ? super Integer, Unit> function2, @Nullable final Function2<? super p008n1.m, ? super Integer, Unit> function3, @Nullable final Function2<? super p008n1.m, ? super Integer, Unit> function4, @NotNull final d3 d3Var, @NotNull final TextStyle textStyle, final float f6, @NotNull final Function2<? super p008n1.m, ? super Integer, Unit> function5, @Nullable p008n1.m mVar, final int i6) {
        int i7;
        Function2<? super p008n1.m, ? super Integer, Unit> function6;
        Function2<? super p008n1.m, ? super Integer, Unit> function7;
        Function2<? super p008n1.m, ? super Integer, Unit> function8;
        d3 d3Var2;
        TextStyle textStyle2;
        p008n1.m mVar2;
        p008n1.m mVarA = mVar.A(1539132883);
        if ((i6 & 6) == 0) {
            i7 = (mVarA.changed(eVar) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            function6 = function2;
            i7 |= mVarA.P(function6) ? 32 : 16;
        } else {
            function6 = function2;
        }
        if ((i6 & 384) == 0) {
            function7 = function3;
            i7 |= mVarA.P(function7) ? 256 : 128;
        } else {
            function7 = function3;
        }
        if ((i6 & 3072) == 0) {
            function8 = function4;
            i7 |= mVarA.P(function8) ? 2048 : 1024;
        } else {
            function8 = function4;
        }
        if ((i6 & 24576) == 0) {
            d3Var2 = d3Var;
            i7 |= mVarA.changed(d3Var2) ? 16384 : 8192;
        } else {
            d3Var2 = d3Var;
        }
        if ((196608 & i6) == 0) {
            textStyle2 = textStyle;
            i7 |= mVarA.changed(textStyle2) ? 131072 : 65536;
        } else {
            textStyle2 = textStyle;
        }
        if ((1572864 & i6) == 0) {
            i7 |= mVarA.u(f6) ? 1048576 : 524288;
        }
        if ((12582912 & i6) == 0) {
            i7 |= mVarA.P(function5) ? 8388608 : 4194304;
        }
        if (mVarA.e((4793491 & i7) != 4793490, i7 & 1)) {
            if (p008n1.w.P()) {
                p008n1.w.Y(1539132883, i7, -1, "androidx.compose.material3.DateEntryContainer (DatePicker.kt:1351)");
            }
            int i8 = i7;
            androidx.compose.ui.e eVarV = i3.v(eVar, m1.o.f17936a.b(), 0.0f, 0.0f, 0.0f, 14, null);
            Object objN = mVarA.N();
            if (objN == p008n1.m.INSTANCE.a()) {
                objN = new Function1() { // from class: i1.g4
                    public final Object invoke(Object obj) {
                        return r4.J((p002g3.g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            androidx.compose.ui.e eVarD = androidx.compose.foundation.h.d(p002g3.u.f(eVarV, false, (Function1) objN, 1, null), d3Var2.getContainerColor(), null, 2, null);
            d0 d0VarA = c0.a(androidx.compose.foundation.layout.j.f3631a.k(), b2.e.INSTANCE.k(), mVarA, 0);
            int iA = p008n1.h.a(mVarA, 0);
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarD);
            z2.g.Companion companion = z2.g.INSTANCE;
            Function0<z2.g> function0A = companion.a();
            if (mVarA.B() == null) {
                p008n1.h.d();
            }
            mVarA.k();
            if (mVarA.getInserting()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            p008n1.m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarA, companion.e());
            z4.b(mVarA2, i0VarF, companion.g());
            Function2<z2.g, Integer, Unit> function2B = companion.b();
            if (mVarA2.getInserting() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iA))) {
                mVarA2.G(Integer.valueOf(iA));
                mVarA2.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA2, eVarE, companion.f());
            g0 g0Var = g0.f3565a;
            U(androidx.compose.ui.e.INSTANCE, function2, d3Var2.getTitleContentColor(), d3Var2.getHeadlineContentColor(), f6, v1.v.e(-1658370654, true, new a(function7, function8, function6, d3Var2, textStyle2), mVarA, 54), mVarA, (i8 & 112) | 196614 | (57344 & (i8 >> 6)));
            mVar2 = mVarA;
            function5.invoke(mVar2, Integer.valueOf((i8 >> 21) & 14));
            mVar2.i();
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.k4
                public final Object invoke(Object obj, Object obj2) {
                    return r4.I(eVar, function2, function3, function4, d3Var, textStyle, f6, function5, i6, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit I(androidx.compose.ui.e eVar, Function2 function2, Function2 function3, Function2 function4, d3 d3Var, TextStyle textStyle, float f6, Function2 function5, int i6, p008n1.m mVar, int i7) {
        H(eVar, function2, function3, function4, d3Var, textStyle, f6, function5, mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit J(p002g3.g0 g0Var) {
        p002g3.d0.d0(g0Var, true);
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
    public static final void K(@NotNull final i5 i5Var, @Nullable androidx.compose.ui.e eVar, @Nullable i3 i3Var, @Nullable d3 d3Var, @Nullable Function2<? super p008n1.m, ? super Integer, Unit> function2, @Nullable Function2<? super p008n1.m, ? super Integer, Unit> function3, boolean z5, @Nullable androidx.compose.ui.focus.k kVar, @Nullable p008n1.m mVar, final int i6, final int i7) throws NoWhenBranchMatchedException {
        int i8;
        androidx.compose.ui.e eVar2;
        d3 d3Var2;
        int i9;
        Function2<? super p008n1.m, ? super Integer, Unit> function2E;
        int i10;
        int i11;
        Function2<? super p008n1.m, ? super Integer, Unit> function4;
        int i12;
        int i13;
        boolean z6;
        int i14;
        int i15;
        int i16;
        boolean z7;
        p008n1.m mVar2;
        final i3 i3Var2;
        final androidx.compose.ui.focus.k kVar2;
        final androidx.compose.ui.e eVar3;
        final d3 d3Var3;
        final Function2<? super p008n1.m, ? super Integer, Unit> function5;
        final boolean z8;
        final Function2<? super p008n1.m, ? super Integer, Unit> function6;
        w3 w3VarC;
        i3 i3Var3;
        d3 d3VarI;
        boolean z9;
        int i17;
        Function2<? super p008n1.m, ? super Integer, Unit> function2E2;
        Function2<? super p008n1.m, ? super Integer, Unit> function7;
        boolean z10;
        d3 d3Var4;
        androidx.compose.ui.e eVar4;
        int i18;
        androidx.compose.ui.focus.k kVar3;
        Object objN;
        Object objN2;
        boolean zChanged;
        Object objN3;
        s0 s0VarA;
        v1.b bVarE;
        int i19;
        boolean zP;
        p008n1.m mVarA = mVar.A(1105472031);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (mVarA.changed(i5Var) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i20 = i7 & 2;
        if (i20 == 0) {
            if ((i6 & 48) == 0) {
                eVar2 = eVar;
                i8 |= mVarA.changed(eVar2) ? 32 : 16;
            }
            if ((i6 & 384) == 0) {
                if ((i7 & 4) != 0) {
                    i19 = 128;
                } else {
                    if ((i6 & 512) == 0) {
                        zP = mVarA.changed(i3Var);
                    } else {
                        zP = mVarA.P(i3Var);
                    }
                    if (zP) {
                        i19 = 256;
                    } else {
                        i19 = 128;
                    }
                }
                i8 |= i19;
            }
            if ((i6 & 3072) == 0) {
                if ((i7 & 8) == 0) {
                    d3Var2 = d3Var;
                    int i21 = mVarA.changed(d3Var2) ? 2048 : 1024;
                    i8 |= i21;
                } else {
                    d3Var2 = d3Var;
                }
                i8 |= i21;
            } else {
                d3Var2 = d3Var;
            }
            i9 = i7 & 16;
            if (i9 != 0) {
                if ((i6 & 24576) == 0) {
                    function2E = function2;
                    if (mVarA.P(function2E)) {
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
                        if (mVarA.P(function4)) {
                            i12 = 131072;
                        } else {
                            i12 = 65536;
                        }
                        i8 |= i12;
                    }
                    i13 = i7 & 64;
                    if (i13 != 0) {
                        if ((1572864 & i6) == 0) {
                            z6 = z5;
                            if (mVarA.t(z6)) {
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
                            if (mVarA.changed(kVar)) {
                                i16 = 8388608;
                            } else {
                                i16 = 4194304;
                            }
                            i8 |= i16;
                        }
                        if ((i8 & 4793491) != 4793490) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (mVarA.e(z7, i8 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0 || mVarA.p()) {
                                if (i20 != 0) {
                                    eVar2 = androidx.compose.ui.e.INSTANCE;
                                }
                                if ((i7 & 4) != 0) {
                                    objN2 = mVarA.N();
                                    if (objN2 == p008n1.m.INSTANCE.a()) {
                                        objN2 = h3.l(h3.f13031a, null, null, null, 7, null);
                                        mVarA.G(objN2);
                                    }
                                    i3Var3 = (i3) objN2;
                                    i8 &= -897;
                                } else {
                                    i3Var3 = i3Var;
                                }
                                if ((i7 & 8) != 0) {
                                    d3VarI = h3.f13031a.i(mVarA, 6);
                                    i8 &= -7169;
                                } else {
                                    d3VarI = d3Var2;
                                }
                                if (i9 != 0) {
                                    z9 = true;
                                    function2E = v1.v.e(1655706771, true, new b(i5Var, d3VarI), mVarA, 54);
                                    i17 = 54;
                                } else {
                                    z9 = true;
                                    i17 = 54;
                                }
                                if (i11 != 0) {
                                    function2E2 = v1.v.e(1439279037, z9, new c(i5Var, i3Var3, d3VarI), mVarA, i17);
                                } else {
                                    function2E2 = function4;
                                }
                                if (i13 != 0) {
                                    z6 = true;
                                }
                                if (i15 != 0) {
                                    objN = mVarA.N();
                                    if (objN == p008n1.m.INSTANCE.a()) {
                                        objN = new androidx.compose.ui.focus.k();
                                        mVarA.G(objN);
                                    }
                                    int i22 = i8;
                                    kVar3 = (androidx.compose.ui.focus.k) objN;
                                    z10 = z6;
                                    d3Var4 = d3VarI;
                                    i18 = i22;
                                    function4 = function2E2;
                                    function7 = function2E;
                                    eVar4 = eVar2;
                                } else {
                                    function4 = function2E2;
                                    function7 = function2E;
                                    z10 = z6;
                                    d3Var4 = d3VarI;
                                    eVar4 = eVar2;
                                    i18 = i8;
                                    kVar3 = kVar;
                                }
                            } else {
                                mVarA.n();
                                if ((i7 & 4) != 0) {
                                    i8 &= -897;
                                }
                                if ((i7 & 8) != 0) {
                                    i8 &= -7169;
                                }
                                i3Var3 = i3Var;
                                i18 = i8;
                                function7 = function2E;
                                z10 = z6;
                                kVar3 = kVar;
                                eVar4 = eVar2;
                                d3Var4 = d3Var2;
                            }
                            mVarA.H();
                            if (p008n1.w.P()) {
                                p008n1.w.Y(1105472031, i18, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:190)");
                            }
                            zChanged = mVarA.changed(i5Var.getLocale());
                            objN3 = mVarA.N();
                            if (zChanged || objN3 == p008n1.m.INSTANCE.a()) {
                                if (i5Var instanceof g0) {
                                    s0VarA = ((g0) i5Var).getCalendarModel();
                                } else {
                                    s0VarA = v0.a(i5Var.getLocale());
                                }
                                objN3 = s0VarA;
                                mVarA.G(objN3);
                            }
                            s0 s0Var = (s0) objN3;
                            if (z10) {
                                mVarA.s(-690551113);
                                bVarE = v1.v.e(-1483431603, true, new d(i5Var, d3Var4), mVarA, 54);
                                mVarA.q();
                            } else {
                                mVarA.s(-690163489);
                                mVarA.q();
                                bVarE = null;
                            }
                            v1.b bVar = bVarE;
                            m1.o oVar = m1.o.f17936a;
                            TextStyle textStyleE = hj.e(oVar.o(), mVarA, 6);
                            float fM = oVar.m();
                            androidx.compose.ui.focus.k kVar4 = kVar3;
                            e eVar5 = new e(i5Var, s0Var, i3Var3, d3Var4, kVar4);
                            i3 i3Var4 = i3Var3;
                            int i23 = i18 >> 9;
                            mVar2 = mVarA;
                            H(eVar4, function7, function4, bVar, d3Var4, textStyleE, fM, v1.v.e(-1346903698, true, eVar5, mVarA, 54), mVar2, ((i18 >> 3) & 14) | 14155776 | (i23 & 112) | (i23 & 896) | ((i18 << 3) & 57344));
                            if (p008n1.w.P()) {
                                p008n1.w.X();
                            }
                            i3Var2 = i3Var4;
                            kVar2 = kVar4;
                            z8 = z10;
                            eVar3 = eVar4;
                            function5 = function7;
                            d3Var3 = d3Var4;
                        } else {
                            mVar2 = mVarA;
                            mVar2.n();
                            i3Var2 = i3Var;
                            kVar2 = kVar;
                            eVar3 = eVar2;
                            d3Var3 = d3Var2;
                            function5 = function2E;
                            z8 = z6;
                        }
                        function6 = function4;
                        w3VarC = mVar2.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.k3
                                public final Object invoke(Object obj, Object obj2) {
                                    return r4.L(i5Var, eVar3, i3Var2, d3Var3, function5, function6, z8, kVar2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 1572864;
                    z6 = z5;
                    i15 = i7 & 128;
                    if (i15 != 0) {
                        i8 |= 12582912;
                    } else if ((i6 & 12582912) == 0) {
                        if (mVarA.changed(kVar)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i8 |= i16;
                    }
                    if ((i8 & 4793491) != 4793490) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i8 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i20 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if ((i7 & 4) != 0) {
                                objN2 = mVarA.N();
                                if (objN2 == p008n1.m.INSTANCE.a()) {
                                    objN2 = h3.l(h3.f13031a, null, null, null, 7, null);
                                    mVarA.G(objN2);
                                }
                                i3Var3 = (i3) objN2;
                                i8 &= -897;
                            } else {
                                i3Var3 = i3Var;
                            }
                            if ((i7 & 8) != 0) {
                                d3VarI = h3.f13031a.i(mVarA, 6);
                                i8 &= -7169;
                            } else {
                                d3VarI = d3Var2;
                            }
                            if (i9 != 0) {
                                z9 = true;
                                function2E = v1.v.e(1655706771, true, new b(i5Var, d3VarI), mVarA, 54);
                                i17 = 54;
                            } else {
                                z9 = true;
                                i17 = 54;
                            }
                            if (i11 != 0) {
                                function2E2 = v1.v.e(1439279037, z9, new c(i5Var, i3Var3, d3VarI), mVarA, i17);
                            } else {
                                function2E2 = function4;
                            }
                            if (i13 != 0) {
                                z6 = true;
                            }
                            if (i15 != 0) {
                                objN = mVarA.N();
                                if (objN == p008n1.m.INSTANCE.a()) {
                                    objN = new androidx.compose.ui.focus.k();
                                    mVarA.G(objN);
                                }
                                int i24 = i8;
                                kVar3 = (androidx.compose.ui.focus.k) objN;
                                z10 = z6;
                                d3Var4 = d3VarI;
                                i18 = i24;
                                function4 = function2E2;
                                function7 = function2E;
                                eVar4 = eVar2;
                            } else {
                                function4 = function2E2;
                                function7 = function2E;
                                z10 = z6;
                                d3Var4 = d3VarI;
                                eVar4 = eVar2;
                                i18 = i8;
                                kVar3 = kVar;
                            }
                        } else {
                            if (i20 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if ((i7 & 4) != 0) {
                                objN2 = mVarA.N();
                                if (objN2 == p008n1.m.INSTANCE.a()) {
                                    objN2 = h3.l(h3.f13031a, null, null, null, 7, null);
                                    mVarA.G(objN2);
                                }
                                i3Var3 = (i3) objN2;
                                i8 &= -897;
                            } else {
                                i3Var3 = i3Var;
                            }
                            if ((i7 & 8) != 0) {
                                d3VarI = h3.f13031a.i(mVarA, 6);
                                i8 &= -7169;
                            } else {
                                d3VarI = d3Var2;
                            }
                            if (i9 != 0) {
                                z9 = true;
                                function2E = v1.v.e(1655706771, true, new b(i5Var, d3VarI), mVarA, 54);
                                i17 = 54;
                            } else {
                                z9 = true;
                                i17 = 54;
                            }
                            if (i11 != 0) {
                                function2E2 = v1.v.e(1439279037, z9, new c(i5Var, i3Var3, d3VarI), mVarA, i17);
                            } else {
                                function2E2 = function4;
                            }
                            if (i13 != 0) {
                                z6 = true;
                            }
                            if (i15 != 0) {
                                objN = mVarA.N();
                                if (objN == p008n1.m.INSTANCE.a()) {
                                    objN = new androidx.compose.ui.focus.k();
                                    mVarA.G(objN);
                                }
                                int i25 = i8;
                                kVar3 = (androidx.compose.ui.focus.k) objN;
                                z10 = z6;
                                d3Var4 = d3VarI;
                                i18 = i25;
                                function4 = function2E2;
                                function7 = function2E;
                                eVar4 = eVar2;
                            } else {
                                function4 = function2E2;
                                function7 = function2E;
                                z10 = z6;
                                d3Var4 = d3VarI;
                                eVar4 = eVar2;
                                i18 = i8;
                                kVar3 = kVar;
                            }
                        }
                        mVarA.H();
                        if (p008n1.w.P()) {
                            p008n1.w.Y(1105472031, i18, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:190)");
                        }
                        zChanged = mVarA.changed(i5Var.getLocale());
                        objN3 = mVarA.N();
                        if (zChanged) {
                            if (i5Var instanceof g0) {
                                s0VarA = ((g0) i5Var).getCalendarModel();
                            } else {
                                s0VarA = v0.a(i5Var.getLocale());
                            }
                            objN3 = s0VarA;
                            mVarA.G(objN3);
                        } else {
                            if (i5Var instanceof g0) {
                                s0VarA = ((g0) i5Var).getCalendarModel();
                            } else {
                                s0VarA = v0.a(i5Var.getLocale());
                            }
                            objN3 = s0VarA;
                            mVarA.G(objN3);
                        }
                        s0 s0Var2 = (s0) objN3;
                        if (z10) {
                            mVarA.s(-690551113);
                            bVarE = v1.v.e(-1483431603, true, new d(i5Var, d3Var4), mVarA, 54);
                            mVarA.q();
                        } else {
                            mVarA.s(-690163489);
                            mVarA.q();
                            bVarE = null;
                        }
                        v1.b bVar2 = bVarE;
                        m1.o oVar2 = m1.o.f17936a;
                        TextStyle textStyleE2 = hj.e(oVar2.o(), mVarA, 6);
                        float fM2 = oVar2.m();
                        androidx.compose.ui.focus.k kVar5 = kVar3;
                        e eVar6 = new e(i5Var, s0Var2, i3Var3, d3Var4, kVar5);
                        i3 i3Var5 = i3Var3;
                        int i26 = i18 >> 9;
                        mVar2 = mVarA;
                        H(eVar4, function7, function4, bVar2, d3Var4, textStyleE2, fM2, v1.v.e(-1346903698, true, eVar6, mVarA, 54), mVar2, ((i18 >> 3) & 14) | 14155776 | (i26 & 112) | (i26 & 896) | ((i18 << 3) & 57344));
                        if (p008n1.w.P()) {
                            p008n1.w.X();
                        }
                        i3Var2 = i3Var5;
                        kVar2 = kVar5;
                        z8 = z10;
                        eVar3 = eVar4;
                        function5 = function7;
                        d3Var3 = d3Var4;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        i3Var2 = i3Var;
                        kVar2 = kVar;
                        eVar3 = eVar2;
                        d3Var3 = d3Var2;
                        function5 = function2E;
                        z8 = z6;
                    }
                    function6 = function4;
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.k3
                            public final Object invoke(Object obj, Object obj2) {
                                return r4.L(i5Var, eVar3, i3Var2, d3Var3, function5, function6, z8, kVar2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 196608;
                function4 = function3;
                i13 = i7 & 64;
                if (i13 != 0) {
                    if ((1572864 & i6) == 0) {
                        z6 = z5;
                        if (mVarA.t(z6)) {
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
                        if (mVarA.changed(kVar)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i8 |= i16;
                    }
                    if ((i8 & 4793491) != 4793490) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i8 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i20 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if ((i7 & 4) != 0) {
                                objN2 = mVarA.N();
                                if (objN2 == p008n1.m.INSTANCE.a()) {
                                    objN2 = h3.l(h3.f13031a, null, null, null, 7, null);
                                    mVarA.G(objN2);
                                }
                                i3Var3 = (i3) objN2;
                                i8 &= -897;
                            } else {
                                i3Var3 = i3Var;
                            }
                            if ((i7 & 8) != 0) {
                                d3VarI = h3.f13031a.i(mVarA, 6);
                                i8 &= -7169;
                            } else {
                                d3VarI = d3Var2;
                            }
                            if (i9 != 0) {
                                z9 = true;
                                function2E = v1.v.e(1655706771, true, new b(i5Var, d3VarI), mVarA, 54);
                                i17 = 54;
                            } else {
                                z9 = true;
                                i17 = 54;
                            }
                            if (i11 != 0) {
                                function2E2 = v1.v.e(1439279037, z9, new c(i5Var, i3Var3, d3VarI), mVarA, i17);
                            } else {
                                function2E2 = function4;
                            }
                            if (i13 != 0) {
                                z6 = true;
                            }
                            if (i15 != 0) {
                                objN = mVarA.N();
                                if (objN == p008n1.m.INSTANCE.a()) {
                                    objN = new androidx.compose.ui.focus.k();
                                    mVarA.G(objN);
                                }
                                int i27 = i8;
                                kVar3 = (androidx.compose.ui.focus.k) objN;
                                z10 = z6;
                                d3Var4 = d3VarI;
                                i18 = i27;
                                function4 = function2E2;
                                function7 = function2E;
                                eVar4 = eVar2;
                            } else {
                                function4 = function2E2;
                                function7 = function2E;
                                z10 = z6;
                                d3Var4 = d3VarI;
                                eVar4 = eVar2;
                                i18 = i8;
                                kVar3 = kVar;
                            }
                        } else {
                            if (i20 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if ((i7 & 4) != 0) {
                                objN2 = mVarA.N();
                                if (objN2 == p008n1.m.INSTANCE.a()) {
                                    objN2 = h3.l(h3.f13031a, null, null, null, 7, null);
                                    mVarA.G(objN2);
                                }
                                i3Var3 = (i3) objN2;
                                i8 &= -897;
                            } else {
                                i3Var3 = i3Var;
                            }
                            if ((i7 & 8) != 0) {
                                d3VarI = h3.f13031a.i(mVarA, 6);
                                i8 &= -7169;
                            } else {
                                d3VarI = d3Var2;
                            }
                            if (i9 != 0) {
                                z9 = true;
                                function2E = v1.v.e(1655706771, true, new b(i5Var, d3VarI), mVarA, 54);
                                i17 = 54;
                            } else {
                                z9 = true;
                                i17 = 54;
                            }
                            if (i11 != 0) {
                                function2E2 = v1.v.e(1439279037, z9, new c(i5Var, i3Var3, d3VarI), mVarA, i17);
                            } else {
                                function2E2 = function4;
                            }
                            if (i13 != 0) {
                                z6 = true;
                            }
                            if (i15 != 0) {
                                objN = mVarA.N();
                                if (objN == p008n1.m.INSTANCE.a()) {
                                    objN = new androidx.compose.ui.focus.k();
                                    mVarA.G(objN);
                                }
                                int i28 = i8;
                                kVar3 = (androidx.compose.ui.focus.k) objN;
                                z10 = z6;
                                d3Var4 = d3VarI;
                                i18 = i28;
                                function4 = function2E2;
                                function7 = function2E;
                                eVar4 = eVar2;
                            } else {
                                function4 = function2E2;
                                function7 = function2E;
                                z10 = z6;
                                d3Var4 = d3VarI;
                                eVar4 = eVar2;
                                i18 = i8;
                                kVar3 = kVar;
                            }
                        }
                        mVarA.H();
                        if (p008n1.w.P()) {
                            p008n1.w.Y(1105472031, i18, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:190)");
                        }
                        zChanged = mVarA.changed(i5Var.getLocale());
                        objN3 = mVarA.N();
                        if (zChanged) {
                            if (i5Var instanceof g0) {
                                s0VarA = ((g0) i5Var).getCalendarModel();
                            } else {
                                s0VarA = v0.a(i5Var.getLocale());
                            }
                            objN3 = s0VarA;
                            mVarA.G(objN3);
                        } else {
                            if (i5Var instanceof g0) {
                                s0VarA = ((g0) i5Var).getCalendarModel();
                            } else {
                                s0VarA = v0.a(i5Var.getLocale());
                            }
                            objN3 = s0VarA;
                            mVarA.G(objN3);
                        }
                        s0 s0Var3 = (s0) objN3;
                        if (z10) {
                            mVarA.s(-690551113);
                            bVarE = v1.v.e(-1483431603, true, new d(i5Var, d3Var4), mVarA, 54);
                            mVarA.q();
                        } else {
                            mVarA.s(-690163489);
                            mVarA.q();
                            bVarE = null;
                        }
                        v1.b bVar3 = bVarE;
                        m1.o oVar3 = m1.o.f17936a;
                        TextStyle textStyleE3 = hj.e(oVar3.o(), mVarA, 6);
                        float fM3 = oVar3.m();
                        androidx.compose.ui.focus.k kVar6 = kVar3;
                        e eVar7 = new e(i5Var, s0Var3, i3Var3, d3Var4, kVar6);
                        i3 i3Var6 = i3Var3;
                        int i29 = i18 >> 9;
                        mVar2 = mVarA;
                        H(eVar4, function7, function4, bVar3, d3Var4, textStyleE3, fM3, v1.v.e(-1346903698, true, eVar7, mVarA, 54), mVar2, ((i18 >> 3) & 14) | 14155776 | (i29 & 112) | (i29 & 896) | ((i18 << 3) & 57344));
                        if (p008n1.w.P()) {
                            p008n1.w.X();
                        }
                        i3Var2 = i3Var6;
                        kVar2 = kVar6;
                        z8 = z10;
                        eVar3 = eVar4;
                        function5 = function7;
                        d3Var3 = d3Var4;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        i3Var2 = i3Var;
                        kVar2 = kVar;
                        eVar3 = eVar2;
                        d3Var3 = d3Var2;
                        function5 = function2E;
                        z8 = z6;
                    }
                    function6 = function4;
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.k3
                            public final Object invoke(Object obj, Object obj2) {
                                return r4.L(i5Var, eVar3, i3Var2, d3Var3, function5, function6, z8, kVar2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 1572864;
                z6 = z5;
                i15 = i7 & 128;
                if (i15 != 0) {
                    i8 |= 12582912;
                } else if ((i6 & 12582912) == 0) {
                    if (mVarA.changed(kVar)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i8 |= i16;
                }
                if ((i8 & 4793491) != 4793490) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i8 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i20 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if ((i7 & 4) != 0) {
                            objN2 = mVarA.N();
                            if (objN2 == p008n1.m.INSTANCE.a()) {
                                objN2 = h3.l(h3.f13031a, null, null, null, 7, null);
                                mVarA.G(objN2);
                            }
                            i3Var3 = (i3) objN2;
                            i8 &= -897;
                        } else {
                            i3Var3 = i3Var;
                        }
                        if ((i7 & 8) != 0) {
                            d3VarI = h3.f13031a.i(mVarA, 6);
                            i8 &= -7169;
                        } else {
                            d3VarI = d3Var2;
                        }
                        if (i9 != 0) {
                            z9 = true;
                            function2E = v1.v.e(1655706771, true, new b(i5Var, d3VarI), mVarA, 54);
                            i17 = 54;
                        } else {
                            z9 = true;
                            i17 = 54;
                        }
                        if (i11 != 0) {
                            function2E2 = v1.v.e(1439279037, z9, new c(i5Var, i3Var3, d3VarI), mVarA, i17);
                        } else {
                            function2E2 = function4;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if (i15 != 0) {
                            objN = mVarA.N();
                            if (objN == p008n1.m.INSTANCE.a()) {
                                objN = new androidx.compose.ui.focus.k();
                                mVarA.G(objN);
                            }
                            int i210 = i8;
                            kVar3 = (androidx.compose.ui.focus.k) objN;
                            z10 = z6;
                            d3Var4 = d3VarI;
                            i18 = i210;
                            function4 = function2E2;
                            function7 = function2E;
                            eVar4 = eVar2;
                        } else {
                            function4 = function2E2;
                            function7 = function2E;
                            z10 = z6;
                            d3Var4 = d3VarI;
                            eVar4 = eVar2;
                            i18 = i8;
                            kVar3 = kVar;
                        }
                    } else {
                        if (i20 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if ((i7 & 4) != 0) {
                            objN2 = mVarA.N();
                            if (objN2 == p008n1.m.INSTANCE.a()) {
                                objN2 = h3.l(h3.f13031a, null, null, null, 7, null);
                                mVarA.G(objN2);
                            }
                            i3Var3 = (i3) objN2;
                            i8 &= -897;
                        } else {
                            i3Var3 = i3Var;
                        }
                        if ((i7 & 8) != 0) {
                            d3VarI = h3.f13031a.i(mVarA, 6);
                            i8 &= -7169;
                        } else {
                            d3VarI = d3Var2;
                        }
                        if (i9 != 0) {
                            z9 = true;
                            function2E = v1.v.e(1655706771, true, new b(i5Var, d3VarI), mVarA, 54);
                            i17 = 54;
                        } else {
                            z9 = true;
                            i17 = 54;
                        }
                        if (i11 != 0) {
                            function2E2 = v1.v.e(1439279037, z9, new c(i5Var, i3Var3, d3VarI), mVarA, i17);
                        } else {
                            function2E2 = function4;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if (i15 != 0) {
                            objN = mVarA.N();
                            if (objN == p008n1.m.INSTANCE.a()) {
                                objN = new androidx.compose.ui.focus.k();
                                mVarA.G(objN);
                            }
                            int i211 = i8;
                            kVar3 = (androidx.compose.ui.focus.k) objN;
                            z10 = z6;
                            d3Var4 = d3VarI;
                            i18 = i211;
                            function4 = function2E2;
                            function7 = function2E;
                            eVar4 = eVar2;
                        } else {
                            function4 = function2E2;
                            function7 = function2E;
                            z10 = z6;
                            d3Var4 = d3VarI;
                            eVar4 = eVar2;
                            i18 = i8;
                            kVar3 = kVar;
                        }
                    }
                    mVarA.H();
                    if (p008n1.w.P()) {
                        p008n1.w.Y(1105472031, i18, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:190)");
                    }
                    zChanged = mVarA.changed(i5Var.getLocale());
                    objN3 = mVarA.N();
                    if (zChanged) {
                        if (i5Var instanceof g0) {
                            s0VarA = ((g0) i5Var).getCalendarModel();
                        } else {
                            s0VarA = v0.a(i5Var.getLocale());
                        }
                        objN3 = s0VarA;
                        mVarA.G(objN3);
                    } else {
                        if (i5Var instanceof g0) {
                            s0VarA = ((g0) i5Var).getCalendarModel();
                        } else {
                            s0VarA = v0.a(i5Var.getLocale());
                        }
                        objN3 = s0VarA;
                        mVarA.G(objN3);
                    }
                    s0 s0Var4 = (s0) objN3;
                    if (z10) {
                        mVarA.s(-690551113);
                        bVarE = v1.v.e(-1483431603, true, new d(i5Var, d3Var4), mVarA, 54);
                        mVarA.q();
                    } else {
                        mVarA.s(-690163489);
                        mVarA.q();
                        bVarE = null;
                    }
                    v1.b bVar4 = bVarE;
                    m1.o oVar4 = m1.o.f17936a;
                    TextStyle textStyleE4 = hj.e(oVar4.o(), mVarA, 6);
                    float fM4 = oVar4.m();
                    androidx.compose.ui.focus.k kVar7 = kVar3;
                    e eVar8 = new e(i5Var, s0Var4, i3Var3, d3Var4, kVar7);
                    i3 i3Var7 = i3Var3;
                    int i212 = i18 >> 9;
                    mVar2 = mVarA;
                    H(eVar4, function7, function4, bVar4, d3Var4, textStyleE4, fM4, v1.v.e(-1346903698, true, eVar8, mVarA, 54), mVar2, ((i18 >> 3) & 14) | 14155776 | (i212 & 112) | (i212 & 896) | ((i18 << 3) & 57344));
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    i3Var2 = i3Var7;
                    kVar2 = kVar7;
                    z8 = z10;
                    eVar3 = eVar4;
                    function5 = function7;
                    d3Var3 = d3Var4;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    i3Var2 = i3Var;
                    kVar2 = kVar;
                    eVar3 = eVar2;
                    d3Var3 = d3Var2;
                    function5 = function2E;
                    z8 = z6;
                }
                function6 = function4;
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.k3
                        public final Object invoke(Object obj, Object obj2) {
                            return r4.L(i5Var, eVar3, i3Var2, d3Var3, function5, function6, z8, kVar2, i6, i7, (m) obj, ((Integer) obj2).intValue());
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
                    if (mVarA.P(function4)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i8 |= i12;
                }
                i13 = i7 & 64;
                if (i13 != 0) {
                    if ((1572864 & i6) == 0) {
                        z6 = z5;
                        if (mVarA.t(z6)) {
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
                        if (mVarA.changed(kVar)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i8 |= i16;
                    }
                    if ((i8 & 4793491) != 4793490) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i8 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i20 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if ((i7 & 4) != 0) {
                                objN2 = mVarA.N();
                                if (objN2 == p008n1.m.INSTANCE.a()) {
                                    objN2 = h3.l(h3.f13031a, null, null, null, 7, null);
                                    mVarA.G(objN2);
                                }
                                i3Var3 = (i3) objN2;
                                i8 &= -897;
                            } else {
                                i3Var3 = i3Var;
                            }
                            if ((i7 & 8) != 0) {
                                d3VarI = h3.f13031a.i(mVarA, 6);
                                i8 &= -7169;
                            } else {
                                d3VarI = d3Var2;
                            }
                            if (i9 != 0) {
                                z9 = true;
                                function2E = v1.v.e(1655706771, true, new b(i5Var, d3VarI), mVarA, 54);
                                i17 = 54;
                            } else {
                                z9 = true;
                                i17 = 54;
                            }
                            if (i11 != 0) {
                                function2E2 = v1.v.e(1439279037, z9, new c(i5Var, i3Var3, d3VarI), mVarA, i17);
                            } else {
                                function2E2 = function4;
                            }
                            if (i13 != 0) {
                                z6 = true;
                            }
                            if (i15 != 0) {
                                objN = mVarA.N();
                                if (objN == p008n1.m.INSTANCE.a()) {
                                    objN = new androidx.compose.ui.focus.k();
                                    mVarA.G(objN);
                                }
                                int i213 = i8;
                                kVar3 = (androidx.compose.ui.focus.k) objN;
                                z10 = z6;
                                d3Var4 = d3VarI;
                                i18 = i213;
                                function4 = function2E2;
                                function7 = function2E;
                                eVar4 = eVar2;
                            } else {
                                function4 = function2E2;
                                function7 = function2E;
                                z10 = z6;
                                d3Var4 = d3VarI;
                                eVar4 = eVar2;
                                i18 = i8;
                                kVar3 = kVar;
                            }
                        } else {
                            if (i20 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if ((i7 & 4) != 0) {
                                objN2 = mVarA.N();
                                if (objN2 == p008n1.m.INSTANCE.a()) {
                                    objN2 = h3.l(h3.f13031a, null, null, null, 7, null);
                                    mVarA.G(objN2);
                                }
                                i3Var3 = (i3) objN2;
                                i8 &= -897;
                            } else {
                                i3Var3 = i3Var;
                            }
                            if ((i7 & 8) != 0) {
                                d3VarI = h3.f13031a.i(mVarA, 6);
                                i8 &= -7169;
                            } else {
                                d3VarI = d3Var2;
                            }
                            if (i9 != 0) {
                                z9 = true;
                                function2E = v1.v.e(1655706771, true, new b(i5Var, d3VarI), mVarA, 54);
                                i17 = 54;
                            } else {
                                z9 = true;
                                i17 = 54;
                            }
                            if (i11 != 0) {
                                function2E2 = v1.v.e(1439279037, z9, new c(i5Var, i3Var3, d3VarI), mVarA, i17);
                            } else {
                                function2E2 = function4;
                            }
                            if (i13 != 0) {
                                z6 = true;
                            }
                            if (i15 != 0) {
                                objN = mVarA.N();
                                if (objN == p008n1.m.INSTANCE.a()) {
                                    objN = new androidx.compose.ui.focus.k();
                                    mVarA.G(objN);
                                }
                                int i214 = i8;
                                kVar3 = (androidx.compose.ui.focus.k) objN;
                                z10 = z6;
                                d3Var4 = d3VarI;
                                i18 = i214;
                                function4 = function2E2;
                                function7 = function2E;
                                eVar4 = eVar2;
                            } else {
                                function4 = function2E2;
                                function7 = function2E;
                                z10 = z6;
                                d3Var4 = d3VarI;
                                eVar4 = eVar2;
                                i18 = i8;
                                kVar3 = kVar;
                            }
                        }
                        mVarA.H();
                        if (p008n1.w.P()) {
                            p008n1.w.Y(1105472031, i18, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:190)");
                        }
                        zChanged = mVarA.changed(i5Var.getLocale());
                        objN3 = mVarA.N();
                        if (zChanged) {
                            if (i5Var instanceof g0) {
                                s0VarA = ((g0) i5Var).getCalendarModel();
                            } else {
                                s0VarA = v0.a(i5Var.getLocale());
                            }
                            objN3 = s0VarA;
                            mVarA.G(objN3);
                        } else {
                            if (i5Var instanceof g0) {
                                s0VarA = ((g0) i5Var).getCalendarModel();
                            } else {
                                s0VarA = v0.a(i5Var.getLocale());
                            }
                            objN3 = s0VarA;
                            mVarA.G(objN3);
                        }
                        s0 s0Var5 = (s0) objN3;
                        if (z10) {
                            mVarA.s(-690551113);
                            bVarE = v1.v.e(-1483431603, true, new d(i5Var, d3Var4), mVarA, 54);
                            mVarA.q();
                        } else {
                            mVarA.s(-690163489);
                            mVarA.q();
                            bVarE = null;
                        }
                        v1.b bVar5 = bVarE;
                        m1.o oVar5 = m1.o.f17936a;
                        TextStyle textStyleE5 = hj.e(oVar5.o(), mVarA, 6);
                        float fM5 = oVar5.m();
                        androidx.compose.ui.focus.k kVar8 = kVar3;
                        e eVar9 = new e(i5Var, s0Var5, i3Var3, d3Var4, kVar8);
                        i3 i3Var8 = i3Var3;
                        int i215 = i18 >> 9;
                        mVar2 = mVarA;
                        H(eVar4, function7, function4, bVar5, d3Var4, textStyleE5, fM5, v1.v.e(-1346903698, true, eVar9, mVarA, 54), mVar2, ((i18 >> 3) & 14) | 14155776 | (i215 & 112) | (i215 & 896) | ((i18 << 3) & 57344));
                        if (p008n1.w.P()) {
                            p008n1.w.X();
                        }
                        i3Var2 = i3Var8;
                        kVar2 = kVar8;
                        z8 = z10;
                        eVar3 = eVar4;
                        function5 = function7;
                        d3Var3 = d3Var4;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        i3Var2 = i3Var;
                        kVar2 = kVar;
                        eVar3 = eVar2;
                        d3Var3 = d3Var2;
                        function5 = function2E;
                        z8 = z6;
                    }
                    function6 = function4;
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.k3
                            public final Object invoke(Object obj, Object obj2) {
                                return r4.L(i5Var, eVar3, i3Var2, d3Var3, function5, function6, z8, kVar2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 1572864;
                z6 = z5;
                i15 = i7 & 128;
                if (i15 != 0) {
                    i8 |= 12582912;
                } else if ((i6 & 12582912) == 0) {
                    if (mVarA.changed(kVar)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i8 |= i16;
                }
                if ((i8 & 4793491) != 4793490) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i8 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i20 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if ((i7 & 4) != 0) {
                            objN2 = mVarA.N();
                            if (objN2 == p008n1.m.INSTANCE.a()) {
                                objN2 = h3.l(h3.f13031a, null, null, null, 7, null);
                                mVarA.G(objN2);
                            }
                            i3Var3 = (i3) objN2;
                            i8 &= -897;
                        } else {
                            i3Var3 = i3Var;
                        }
                        if ((i7 & 8) != 0) {
                            d3VarI = h3.f13031a.i(mVarA, 6);
                            i8 &= -7169;
                        } else {
                            d3VarI = d3Var2;
                        }
                        if (i9 != 0) {
                            z9 = true;
                            function2E = v1.v.e(1655706771, true, new b(i5Var, d3VarI), mVarA, 54);
                            i17 = 54;
                        } else {
                            z9 = true;
                            i17 = 54;
                        }
                        if (i11 != 0) {
                            function2E2 = v1.v.e(1439279037, z9, new c(i5Var, i3Var3, d3VarI), mVarA, i17);
                        } else {
                            function2E2 = function4;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if (i15 != 0) {
                            objN = mVarA.N();
                            if (objN == p008n1.m.INSTANCE.a()) {
                                objN = new androidx.compose.ui.focus.k();
                                mVarA.G(objN);
                            }
                            int i216 = i8;
                            kVar3 = (androidx.compose.ui.focus.k) objN;
                            z10 = z6;
                            d3Var4 = d3VarI;
                            i18 = i216;
                            function4 = function2E2;
                            function7 = function2E;
                            eVar4 = eVar2;
                        } else {
                            function4 = function2E2;
                            function7 = function2E;
                            z10 = z6;
                            d3Var4 = d3VarI;
                            eVar4 = eVar2;
                            i18 = i8;
                            kVar3 = kVar;
                        }
                    } else {
                        if (i20 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if ((i7 & 4) != 0) {
                            objN2 = mVarA.N();
                            if (objN2 == p008n1.m.INSTANCE.a()) {
                                objN2 = h3.l(h3.f13031a, null, null, null, 7, null);
                                mVarA.G(objN2);
                            }
                            i3Var3 = (i3) objN2;
                            i8 &= -897;
                        } else {
                            i3Var3 = i3Var;
                        }
                        if ((i7 & 8) != 0) {
                            d3VarI = h3.f13031a.i(mVarA, 6);
                            i8 &= -7169;
                        } else {
                            d3VarI = d3Var2;
                        }
                        if (i9 != 0) {
                            z9 = true;
                            function2E = v1.v.e(1655706771, true, new b(i5Var, d3VarI), mVarA, 54);
                            i17 = 54;
                        } else {
                            z9 = true;
                            i17 = 54;
                        }
                        if (i11 != 0) {
                            function2E2 = v1.v.e(1439279037, z9, new c(i5Var, i3Var3, d3VarI), mVarA, i17);
                        } else {
                            function2E2 = function4;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if (i15 != 0) {
                            objN = mVarA.N();
                            if (objN == p008n1.m.INSTANCE.a()) {
                                objN = new androidx.compose.ui.focus.k();
                                mVarA.G(objN);
                            }
                            int i217 = i8;
                            kVar3 = (androidx.compose.ui.focus.k) objN;
                            z10 = z6;
                            d3Var4 = d3VarI;
                            i18 = i217;
                            function4 = function2E2;
                            function7 = function2E;
                            eVar4 = eVar2;
                        } else {
                            function4 = function2E2;
                            function7 = function2E;
                            z10 = z6;
                            d3Var4 = d3VarI;
                            eVar4 = eVar2;
                            i18 = i8;
                            kVar3 = kVar;
                        }
                    }
                    mVarA.H();
                    if (p008n1.w.P()) {
                        p008n1.w.Y(1105472031, i18, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:190)");
                    }
                    zChanged = mVarA.changed(i5Var.getLocale());
                    objN3 = mVarA.N();
                    if (zChanged) {
                        if (i5Var instanceof g0) {
                            s0VarA = ((g0) i5Var).getCalendarModel();
                        } else {
                            s0VarA = v0.a(i5Var.getLocale());
                        }
                        objN3 = s0VarA;
                        mVarA.G(objN3);
                    } else {
                        if (i5Var instanceof g0) {
                            s0VarA = ((g0) i5Var).getCalendarModel();
                        } else {
                            s0VarA = v0.a(i5Var.getLocale());
                        }
                        objN3 = s0VarA;
                        mVarA.G(objN3);
                    }
                    s0 s0Var6 = (s0) objN3;
                    if (z10) {
                        mVarA.s(-690551113);
                        bVarE = v1.v.e(-1483431603, true, new d(i5Var, d3Var4), mVarA, 54);
                        mVarA.q();
                    } else {
                        mVarA.s(-690163489);
                        mVarA.q();
                        bVarE = null;
                    }
                    v1.b bVar6 = bVarE;
                    m1.o oVar6 = m1.o.f17936a;
                    TextStyle textStyleE6 = hj.e(oVar6.o(), mVarA, 6);
                    float fM6 = oVar6.m();
                    androidx.compose.ui.focus.k kVar9 = kVar3;
                    e eVar10 = new e(i5Var, s0Var6, i3Var3, d3Var4, kVar9);
                    i3 i3Var9 = i3Var3;
                    int i218 = i18 >> 9;
                    mVar2 = mVarA;
                    H(eVar4, function7, function4, bVar6, d3Var4, textStyleE6, fM6, v1.v.e(-1346903698, true, eVar10, mVarA, 54), mVar2, ((i18 >> 3) & 14) | 14155776 | (i218 & 112) | (i218 & 896) | ((i18 << 3) & 57344));
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    i3Var2 = i3Var9;
                    kVar2 = kVar9;
                    z8 = z10;
                    eVar3 = eVar4;
                    function5 = function7;
                    d3Var3 = d3Var4;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    i3Var2 = i3Var;
                    kVar2 = kVar;
                    eVar3 = eVar2;
                    d3Var3 = d3Var2;
                    function5 = function2E;
                    z8 = z6;
                }
                function6 = function4;
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.k3
                        public final Object invoke(Object obj, Object obj2) {
                            return r4.L(i5Var, eVar3, i3Var2, d3Var3, function5, function6, z8, kVar2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 196608;
            function4 = function3;
            i13 = i7 & 64;
            if (i13 != 0) {
                if ((1572864 & i6) == 0) {
                    z6 = z5;
                    if (mVarA.t(z6)) {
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
                    if (mVarA.changed(kVar)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i8 |= i16;
                }
                if ((i8 & 4793491) != 4793490) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i8 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i20 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if ((i7 & 4) != 0) {
                            objN2 = mVarA.N();
                            if (objN2 == p008n1.m.INSTANCE.a()) {
                                objN2 = h3.l(h3.f13031a, null, null, null, 7, null);
                                mVarA.G(objN2);
                            }
                            i3Var3 = (i3) objN2;
                            i8 &= -897;
                        } else {
                            i3Var3 = i3Var;
                        }
                        if ((i7 & 8) != 0) {
                            d3VarI = h3.f13031a.i(mVarA, 6);
                            i8 &= -7169;
                        } else {
                            d3VarI = d3Var2;
                        }
                        if (i9 != 0) {
                            z9 = true;
                            function2E = v1.v.e(1655706771, true, new b(i5Var, d3VarI), mVarA, 54);
                            i17 = 54;
                        } else {
                            z9 = true;
                            i17 = 54;
                        }
                        if (i11 != 0) {
                            function2E2 = v1.v.e(1439279037, z9, new c(i5Var, i3Var3, d3VarI), mVarA, i17);
                        } else {
                            function2E2 = function4;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if (i15 != 0) {
                            objN = mVarA.N();
                            if (objN == p008n1.m.INSTANCE.a()) {
                                objN = new androidx.compose.ui.focus.k();
                                mVarA.G(objN);
                            }
                            int i219 = i8;
                            kVar3 = (androidx.compose.ui.focus.k) objN;
                            z10 = z6;
                            d3Var4 = d3VarI;
                            i18 = i219;
                            function4 = function2E2;
                            function7 = function2E;
                            eVar4 = eVar2;
                        } else {
                            function4 = function2E2;
                            function7 = function2E;
                            z10 = z6;
                            d3Var4 = d3VarI;
                            eVar4 = eVar2;
                            i18 = i8;
                            kVar3 = kVar;
                        }
                    } else {
                        if (i20 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if ((i7 & 4) != 0) {
                            objN2 = mVarA.N();
                            if (objN2 == p008n1.m.INSTANCE.a()) {
                                objN2 = h3.l(h3.f13031a, null, null, null, 7, null);
                                mVarA.G(objN2);
                            }
                            i3Var3 = (i3) objN2;
                            i8 &= -897;
                        } else {
                            i3Var3 = i3Var;
                        }
                        if ((i7 & 8) != 0) {
                            d3VarI = h3.f13031a.i(mVarA, 6);
                            i8 &= -7169;
                        } else {
                            d3VarI = d3Var2;
                        }
                        if (i9 != 0) {
                            z9 = true;
                            function2E = v1.v.e(1655706771, true, new b(i5Var, d3VarI), mVarA, 54);
                            i17 = 54;
                        } else {
                            z9 = true;
                            i17 = 54;
                        }
                        if (i11 != 0) {
                            function2E2 = v1.v.e(1439279037, z9, new c(i5Var, i3Var3, d3VarI), mVarA, i17);
                        } else {
                            function2E2 = function4;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if (i15 != 0) {
                            objN = mVarA.N();
                            if (objN == p008n1.m.INSTANCE.a()) {
                                objN = new androidx.compose.ui.focus.k();
                                mVarA.G(objN);
                            }
                            int i2110 = i8;
                            kVar3 = (androidx.compose.ui.focus.k) objN;
                            z10 = z6;
                            d3Var4 = d3VarI;
                            i18 = i2110;
                            function4 = function2E2;
                            function7 = function2E;
                            eVar4 = eVar2;
                        } else {
                            function4 = function2E2;
                            function7 = function2E;
                            z10 = z6;
                            d3Var4 = d3VarI;
                            eVar4 = eVar2;
                            i18 = i8;
                            kVar3 = kVar;
                        }
                    }
                    mVarA.H();
                    if (p008n1.w.P()) {
                        p008n1.w.Y(1105472031, i18, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:190)");
                    }
                    zChanged = mVarA.changed(i5Var.getLocale());
                    objN3 = mVarA.N();
                    if (zChanged) {
                        if (i5Var instanceof g0) {
                            s0VarA = ((g0) i5Var).getCalendarModel();
                        } else {
                            s0VarA = v0.a(i5Var.getLocale());
                        }
                        objN3 = s0VarA;
                        mVarA.G(objN3);
                    } else {
                        if (i5Var instanceof g0) {
                            s0VarA = ((g0) i5Var).getCalendarModel();
                        } else {
                            s0VarA = v0.a(i5Var.getLocale());
                        }
                        objN3 = s0VarA;
                        mVarA.G(objN3);
                    }
                    s0 s0Var7 = (s0) objN3;
                    if (z10) {
                        mVarA.s(-690551113);
                        bVarE = v1.v.e(-1483431603, true, new d(i5Var, d3Var4), mVarA, 54);
                        mVarA.q();
                    } else {
                        mVarA.s(-690163489);
                        mVarA.q();
                        bVarE = null;
                    }
                    v1.b bVar7 = bVarE;
                    m1.o oVar7 = m1.o.f17936a;
                    TextStyle textStyleE7 = hj.e(oVar7.o(), mVarA, 6);
                    float fM7 = oVar7.m();
                    androidx.compose.ui.focus.k kVar10 = kVar3;
                    e eVar11 = new e(i5Var, s0Var7, i3Var3, d3Var4, kVar10);
                    i3 i3Var10 = i3Var3;
                    int i2111 = i18 >> 9;
                    mVar2 = mVarA;
                    H(eVar4, function7, function4, bVar7, d3Var4, textStyleE7, fM7, v1.v.e(-1346903698, true, eVar11, mVarA, 54), mVar2, ((i18 >> 3) & 14) | 14155776 | (i2111 & 112) | (i2111 & 896) | ((i18 << 3) & 57344));
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    i3Var2 = i3Var10;
                    kVar2 = kVar10;
                    z8 = z10;
                    eVar3 = eVar4;
                    function5 = function7;
                    d3Var3 = d3Var4;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    i3Var2 = i3Var;
                    kVar2 = kVar;
                    eVar3 = eVar2;
                    d3Var3 = d3Var2;
                    function5 = function2E;
                    z8 = z6;
                }
                function6 = function4;
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.k3
                        public final Object invoke(Object obj, Object obj2) {
                            return r4.L(i5Var, eVar3, i3Var2, d3Var3, function5, function6, z8, kVar2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 1572864;
            z6 = z5;
            i15 = i7 & 128;
            if (i15 != 0) {
                i8 |= 12582912;
            } else if ((i6 & 12582912) == 0) {
                if (mVarA.changed(kVar)) {
                    i16 = 8388608;
                } else {
                    i16 = 4194304;
                }
                i8 |= i16;
            }
            if ((i8 & 4793491) != 4793490) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i8 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i20 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if ((i7 & 4) != 0) {
                        objN2 = mVarA.N();
                        if (objN2 == p008n1.m.INSTANCE.a()) {
                            objN2 = h3.l(h3.f13031a, null, null, null, 7, null);
                            mVarA.G(objN2);
                        }
                        i3Var3 = (i3) objN2;
                        i8 &= -897;
                    } else {
                        i3Var3 = i3Var;
                    }
                    if ((i7 & 8) != 0) {
                        d3VarI = h3.f13031a.i(mVarA, 6);
                        i8 &= -7169;
                    } else {
                        d3VarI = d3Var2;
                    }
                    if (i9 != 0) {
                        z9 = true;
                        function2E = v1.v.e(1655706771, true, new b(i5Var, d3VarI), mVarA, 54);
                        i17 = 54;
                    } else {
                        z9 = true;
                        i17 = 54;
                    }
                    if (i11 != 0) {
                        function2E2 = v1.v.e(1439279037, z9, new c(i5Var, i3Var3, d3VarI), mVarA, i17);
                    } else {
                        function2E2 = function4;
                    }
                    if (i13 != 0) {
                        z6 = true;
                    }
                    if (i15 != 0) {
                        objN = mVarA.N();
                        if (objN == p008n1.m.INSTANCE.a()) {
                            objN = new androidx.compose.ui.focus.k();
                            mVarA.G(objN);
                        }
                        int i2112 = i8;
                        kVar3 = (androidx.compose.ui.focus.k) objN;
                        z10 = z6;
                        d3Var4 = d3VarI;
                        i18 = i2112;
                        function4 = function2E2;
                        function7 = function2E;
                        eVar4 = eVar2;
                    } else {
                        function4 = function2E2;
                        function7 = function2E;
                        z10 = z6;
                        d3Var4 = d3VarI;
                        eVar4 = eVar2;
                        i18 = i8;
                        kVar3 = kVar;
                    }
                } else {
                    if (i20 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if ((i7 & 4) != 0) {
                        objN2 = mVarA.N();
                        if (objN2 == p008n1.m.INSTANCE.a()) {
                            objN2 = h3.l(h3.f13031a, null, null, null, 7, null);
                            mVarA.G(objN2);
                        }
                        i3Var3 = (i3) objN2;
                        i8 &= -897;
                    } else {
                        i3Var3 = i3Var;
                    }
                    if ((i7 & 8) != 0) {
                        d3VarI = h3.f13031a.i(mVarA, 6);
                        i8 &= -7169;
                    } else {
                        d3VarI = d3Var2;
                    }
                    if (i9 != 0) {
                        z9 = true;
                        function2E = v1.v.e(1655706771, true, new b(i5Var, d3VarI), mVarA, 54);
                        i17 = 54;
                    } else {
                        z9 = true;
                        i17 = 54;
                    }
                    if (i11 != 0) {
                        function2E2 = v1.v.e(1439279037, z9, new c(i5Var, i3Var3, d3VarI), mVarA, i17);
                    } else {
                        function2E2 = function4;
                    }
                    if (i13 != 0) {
                        z6 = true;
                    }
                    if (i15 != 0) {
                        objN = mVarA.N();
                        if (objN == p008n1.m.INSTANCE.a()) {
                            objN = new androidx.compose.ui.focus.k();
                            mVarA.G(objN);
                        }
                        int i2113 = i8;
                        kVar3 = (androidx.compose.ui.focus.k) objN;
                        z10 = z6;
                        d3Var4 = d3VarI;
                        i18 = i2113;
                        function4 = function2E2;
                        function7 = function2E;
                        eVar4 = eVar2;
                    } else {
                        function4 = function2E2;
                        function7 = function2E;
                        z10 = z6;
                        d3Var4 = d3VarI;
                        eVar4 = eVar2;
                        i18 = i8;
                        kVar3 = kVar;
                    }
                }
                mVarA.H();
                if (p008n1.w.P()) {
                    p008n1.w.Y(1105472031, i18, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:190)");
                }
                zChanged = mVarA.changed(i5Var.getLocale());
                objN3 = mVarA.N();
                if (zChanged) {
                    if (i5Var instanceof g0) {
                        s0VarA = ((g0) i5Var).getCalendarModel();
                    } else {
                        s0VarA = v0.a(i5Var.getLocale());
                    }
                    objN3 = s0VarA;
                    mVarA.G(objN3);
                } else {
                    if (i5Var instanceof g0) {
                        s0VarA = ((g0) i5Var).getCalendarModel();
                    } else {
                        s0VarA = v0.a(i5Var.getLocale());
                    }
                    objN3 = s0VarA;
                    mVarA.G(objN3);
                }
                s0 s0Var8 = (s0) objN3;
                if (z10) {
                    mVarA.s(-690551113);
                    bVarE = v1.v.e(-1483431603, true, new d(i5Var, d3Var4), mVarA, 54);
                    mVarA.q();
                } else {
                    mVarA.s(-690163489);
                    mVarA.q();
                    bVarE = null;
                }
                v1.b bVar8 = bVarE;
                m1.o oVar8 = m1.o.f17936a;
                TextStyle textStyleE8 = hj.e(oVar8.o(), mVarA, 6);
                float fM8 = oVar8.m();
                androidx.compose.ui.focus.k kVar11 = kVar3;
                e eVar12 = new e(i5Var, s0Var8, i3Var3, d3Var4, kVar11);
                i3 i3Var11 = i3Var3;
                int i2114 = i18 >> 9;
                mVar2 = mVarA;
                H(eVar4, function7, function4, bVar8, d3Var4, textStyleE8, fM8, v1.v.e(-1346903698, true, eVar12, mVarA, 54), mVar2, ((i18 >> 3) & 14) | 14155776 | (i2114 & 112) | (i2114 & 896) | ((i18 << 3) & 57344));
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
                i3Var2 = i3Var11;
                kVar2 = kVar11;
                z8 = z10;
                eVar3 = eVar4;
                function5 = function7;
                d3Var3 = d3Var4;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                i3Var2 = i3Var;
                kVar2 = kVar;
                eVar3 = eVar2;
                d3Var3 = d3Var2;
                function5 = function2E;
                z8 = z6;
            }
            function6 = function4;
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.k3
                    public final Object invoke(Object obj, Object obj2) {
                        return r4.L(i5Var, eVar3, i3Var2, d3Var3, function5, function6, z8, kVar2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 48;
        eVar2 = eVar;
        if ((i6 & 384) == 0) {
            if ((i7 & 4) != 0) {
                i19 = 128;
            } else {
                if ((i6 & 512) == 0) {
                    zP = mVarA.changed(i3Var);
                } else {
                    zP = mVarA.P(i3Var);
                }
                if (zP) {
                    i19 = 256;
                } else {
                    i19 = 128;
                }
            }
            i8 |= i19;
        }
        if ((i6 & 3072) == 0) {
            if ((i7 & 8) == 0) {
                d3Var2 = d3Var;
                if (mVarA.changed(d3Var2)) {
                }
                i8 |= i21;
            } else {
                d3Var2 = d3Var;
            }
            i8 |= i21;
        } else {
            d3Var2 = d3Var;
        }
        i9 = i7 & 16;
        if (i9 != 0) {
            if ((i6 & 24576) == 0) {
                function2E = function2;
                if (mVarA.P(function2E)) {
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
                    if (mVarA.P(function4)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i8 |= i12;
                }
                i13 = i7 & 64;
                if (i13 != 0) {
                    if ((1572864 & i6) == 0) {
                        z6 = z5;
                        if (mVarA.t(z6)) {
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
                        if (mVarA.changed(kVar)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i8 |= i16;
                    }
                    if ((i8 & 4793491) != 4793490) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i8 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i20 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if ((i7 & 4) != 0) {
                                objN2 = mVarA.N();
                                if (objN2 == p008n1.m.INSTANCE.a()) {
                                    objN2 = h3.l(h3.f13031a, null, null, null, 7, null);
                                    mVarA.G(objN2);
                                }
                                i3Var3 = (i3) objN2;
                                i8 &= -897;
                            } else {
                                i3Var3 = i3Var;
                            }
                            if ((i7 & 8) != 0) {
                                d3VarI = h3.f13031a.i(mVarA, 6);
                                i8 &= -7169;
                            } else {
                                d3VarI = d3Var2;
                            }
                            if (i9 != 0) {
                                z9 = true;
                                function2E = v1.v.e(1655706771, true, new b(i5Var, d3VarI), mVarA, 54);
                                i17 = 54;
                            } else {
                                z9 = true;
                                i17 = 54;
                            }
                            if (i11 != 0) {
                                function2E2 = v1.v.e(1439279037, z9, new c(i5Var, i3Var3, d3VarI), mVarA, i17);
                            } else {
                                function2E2 = function4;
                            }
                            if (i13 != 0) {
                                z6 = true;
                            }
                            if (i15 != 0) {
                                objN = mVarA.N();
                                if (objN == p008n1.m.INSTANCE.a()) {
                                    objN = new androidx.compose.ui.focus.k();
                                    mVarA.G(objN);
                                }
                                int i2115 = i8;
                                kVar3 = (androidx.compose.ui.focus.k) objN;
                                z10 = z6;
                                d3Var4 = d3VarI;
                                i18 = i2115;
                                function4 = function2E2;
                                function7 = function2E;
                                eVar4 = eVar2;
                            } else {
                                function4 = function2E2;
                                function7 = function2E;
                                z10 = z6;
                                d3Var4 = d3VarI;
                                eVar4 = eVar2;
                                i18 = i8;
                                kVar3 = kVar;
                            }
                        } else {
                            if (i20 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if ((i7 & 4) != 0) {
                                objN2 = mVarA.N();
                                if (objN2 == p008n1.m.INSTANCE.a()) {
                                    objN2 = h3.l(h3.f13031a, null, null, null, 7, null);
                                    mVarA.G(objN2);
                                }
                                i3Var3 = (i3) objN2;
                                i8 &= -897;
                            } else {
                                i3Var3 = i3Var;
                            }
                            if ((i7 & 8) != 0) {
                                d3VarI = h3.f13031a.i(mVarA, 6);
                                i8 &= -7169;
                            } else {
                                d3VarI = d3Var2;
                            }
                            if (i9 != 0) {
                                z9 = true;
                                function2E = v1.v.e(1655706771, true, new b(i5Var, d3VarI), mVarA, 54);
                                i17 = 54;
                            } else {
                                z9 = true;
                                i17 = 54;
                            }
                            if (i11 != 0) {
                                function2E2 = v1.v.e(1439279037, z9, new c(i5Var, i3Var3, d3VarI), mVarA, i17);
                            } else {
                                function2E2 = function4;
                            }
                            if (i13 != 0) {
                                z6 = true;
                            }
                            if (i15 != 0) {
                                objN = mVarA.N();
                                if (objN == p008n1.m.INSTANCE.a()) {
                                    objN = new androidx.compose.ui.focus.k();
                                    mVarA.G(objN);
                                }
                                int i2116 = i8;
                                kVar3 = (androidx.compose.ui.focus.k) objN;
                                z10 = z6;
                                d3Var4 = d3VarI;
                                i18 = i2116;
                                function4 = function2E2;
                                function7 = function2E;
                                eVar4 = eVar2;
                            } else {
                                function4 = function2E2;
                                function7 = function2E;
                                z10 = z6;
                                d3Var4 = d3VarI;
                                eVar4 = eVar2;
                                i18 = i8;
                                kVar3 = kVar;
                            }
                        }
                        mVarA.H();
                        if (p008n1.w.P()) {
                            p008n1.w.Y(1105472031, i18, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:190)");
                        }
                        zChanged = mVarA.changed(i5Var.getLocale());
                        objN3 = mVarA.N();
                        if (zChanged) {
                            if (i5Var instanceof g0) {
                                s0VarA = ((g0) i5Var).getCalendarModel();
                            } else {
                                s0VarA = v0.a(i5Var.getLocale());
                            }
                            objN3 = s0VarA;
                            mVarA.G(objN3);
                        } else {
                            if (i5Var instanceof g0) {
                                s0VarA = ((g0) i5Var).getCalendarModel();
                            } else {
                                s0VarA = v0.a(i5Var.getLocale());
                            }
                            objN3 = s0VarA;
                            mVarA.G(objN3);
                        }
                        s0 s0Var9 = (s0) objN3;
                        if (z10) {
                            mVarA.s(-690551113);
                            bVarE = v1.v.e(-1483431603, true, new d(i5Var, d3Var4), mVarA, 54);
                            mVarA.q();
                        } else {
                            mVarA.s(-690163489);
                            mVarA.q();
                            bVarE = null;
                        }
                        v1.b bVar9 = bVarE;
                        m1.o oVar9 = m1.o.f17936a;
                        TextStyle textStyleE9 = hj.e(oVar9.o(), mVarA, 6);
                        float fM9 = oVar9.m();
                        androidx.compose.ui.focus.k kVar12 = kVar3;
                        e eVar13 = new e(i5Var, s0Var9, i3Var3, d3Var4, kVar12);
                        i3 i3Var12 = i3Var3;
                        int i2117 = i18 >> 9;
                        mVar2 = mVarA;
                        H(eVar4, function7, function4, bVar9, d3Var4, textStyleE9, fM9, v1.v.e(-1346903698, true, eVar13, mVarA, 54), mVar2, ((i18 >> 3) & 14) | 14155776 | (i2117 & 112) | (i2117 & 896) | ((i18 << 3) & 57344));
                        if (p008n1.w.P()) {
                            p008n1.w.X();
                        }
                        i3Var2 = i3Var12;
                        kVar2 = kVar12;
                        z8 = z10;
                        eVar3 = eVar4;
                        function5 = function7;
                        d3Var3 = d3Var4;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        i3Var2 = i3Var;
                        kVar2 = kVar;
                        eVar3 = eVar2;
                        d3Var3 = d3Var2;
                        function5 = function2E;
                        z8 = z6;
                    }
                    function6 = function4;
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.k3
                            public final Object invoke(Object obj, Object obj2) {
                                return r4.L(i5Var, eVar3, i3Var2, d3Var3, function5, function6, z8, kVar2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 1572864;
                z6 = z5;
                i15 = i7 & 128;
                if (i15 != 0) {
                    i8 |= 12582912;
                } else if ((i6 & 12582912) == 0) {
                    if (mVarA.changed(kVar)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i8 |= i16;
                }
                if ((i8 & 4793491) != 4793490) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i8 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i20 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if ((i7 & 4) != 0) {
                            objN2 = mVarA.N();
                            if (objN2 == p008n1.m.INSTANCE.a()) {
                                objN2 = h3.l(h3.f13031a, null, null, null, 7, null);
                                mVarA.G(objN2);
                            }
                            i3Var3 = (i3) objN2;
                            i8 &= -897;
                        } else {
                            i3Var3 = i3Var;
                        }
                        if ((i7 & 8) != 0) {
                            d3VarI = h3.f13031a.i(mVarA, 6);
                            i8 &= -7169;
                        } else {
                            d3VarI = d3Var2;
                        }
                        if (i9 != 0) {
                            z9 = true;
                            function2E = v1.v.e(1655706771, true, new b(i5Var, d3VarI), mVarA, 54);
                            i17 = 54;
                        } else {
                            z9 = true;
                            i17 = 54;
                        }
                        if (i11 != 0) {
                            function2E2 = v1.v.e(1439279037, z9, new c(i5Var, i3Var3, d3VarI), mVarA, i17);
                        } else {
                            function2E2 = function4;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if (i15 != 0) {
                            objN = mVarA.N();
                            if (objN == p008n1.m.INSTANCE.a()) {
                                objN = new androidx.compose.ui.focus.k();
                                mVarA.G(objN);
                            }
                            int i2118 = i8;
                            kVar3 = (androidx.compose.ui.focus.k) objN;
                            z10 = z6;
                            d3Var4 = d3VarI;
                            i18 = i2118;
                            function4 = function2E2;
                            function7 = function2E;
                            eVar4 = eVar2;
                        } else {
                            function4 = function2E2;
                            function7 = function2E;
                            z10 = z6;
                            d3Var4 = d3VarI;
                            eVar4 = eVar2;
                            i18 = i8;
                            kVar3 = kVar;
                        }
                    } else {
                        if (i20 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if ((i7 & 4) != 0) {
                            objN2 = mVarA.N();
                            if (objN2 == p008n1.m.INSTANCE.a()) {
                                objN2 = h3.l(h3.f13031a, null, null, null, 7, null);
                                mVarA.G(objN2);
                            }
                            i3Var3 = (i3) objN2;
                            i8 &= -897;
                        } else {
                            i3Var3 = i3Var;
                        }
                        if ((i7 & 8) != 0) {
                            d3VarI = h3.f13031a.i(mVarA, 6);
                            i8 &= -7169;
                        } else {
                            d3VarI = d3Var2;
                        }
                        if (i9 != 0) {
                            z9 = true;
                            function2E = v1.v.e(1655706771, true, new b(i5Var, d3VarI), mVarA, 54);
                            i17 = 54;
                        } else {
                            z9 = true;
                            i17 = 54;
                        }
                        if (i11 != 0) {
                            function2E2 = v1.v.e(1439279037, z9, new c(i5Var, i3Var3, d3VarI), mVarA, i17);
                        } else {
                            function2E2 = function4;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if (i15 != 0) {
                            objN = mVarA.N();
                            if (objN == p008n1.m.INSTANCE.a()) {
                                objN = new androidx.compose.ui.focus.k();
                                mVarA.G(objN);
                            }
                            int i2119 = i8;
                            kVar3 = (androidx.compose.ui.focus.k) objN;
                            z10 = z6;
                            d3Var4 = d3VarI;
                            i18 = i2119;
                            function4 = function2E2;
                            function7 = function2E;
                            eVar4 = eVar2;
                        } else {
                            function4 = function2E2;
                            function7 = function2E;
                            z10 = z6;
                            d3Var4 = d3VarI;
                            eVar4 = eVar2;
                            i18 = i8;
                            kVar3 = kVar;
                        }
                    }
                    mVarA.H();
                    if (p008n1.w.P()) {
                        p008n1.w.Y(1105472031, i18, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:190)");
                    }
                    zChanged = mVarA.changed(i5Var.getLocale());
                    objN3 = mVarA.N();
                    if (zChanged) {
                        if (i5Var instanceof g0) {
                            s0VarA = ((g0) i5Var).getCalendarModel();
                        } else {
                            s0VarA = v0.a(i5Var.getLocale());
                        }
                        objN3 = s0VarA;
                        mVarA.G(objN3);
                    } else {
                        if (i5Var instanceof g0) {
                            s0VarA = ((g0) i5Var).getCalendarModel();
                        } else {
                            s0VarA = v0.a(i5Var.getLocale());
                        }
                        objN3 = s0VarA;
                        mVarA.G(objN3);
                    }
                    s0 s0Var10 = (s0) objN3;
                    if (z10) {
                        mVarA.s(-690551113);
                        bVarE = v1.v.e(-1483431603, true, new d(i5Var, d3Var4), mVarA, 54);
                        mVarA.q();
                    } else {
                        mVarA.s(-690163489);
                        mVarA.q();
                        bVarE = null;
                    }
                    v1.b bVar10 = bVarE;
                    m1.o oVar10 = m1.o.f17936a;
                    TextStyle textStyleE10 = hj.e(oVar10.o(), mVarA, 6);
                    float fM10 = oVar10.m();
                    androidx.compose.ui.focus.k kVar13 = kVar3;
                    e eVar14 = new e(i5Var, s0Var10, i3Var3, d3Var4, kVar13);
                    i3 i3Var13 = i3Var3;
                    int i21110 = i18 >> 9;
                    mVar2 = mVarA;
                    H(eVar4, function7, function4, bVar10, d3Var4, textStyleE10, fM10, v1.v.e(-1346903698, true, eVar14, mVarA, 54), mVar2, ((i18 >> 3) & 14) | 14155776 | (i21110 & 112) | (i21110 & 896) | ((i18 << 3) & 57344));
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    i3Var2 = i3Var13;
                    kVar2 = kVar13;
                    z8 = z10;
                    eVar3 = eVar4;
                    function5 = function7;
                    d3Var3 = d3Var4;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    i3Var2 = i3Var;
                    kVar2 = kVar;
                    eVar3 = eVar2;
                    d3Var3 = d3Var2;
                    function5 = function2E;
                    z8 = z6;
                }
                function6 = function4;
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.k3
                        public final Object invoke(Object obj, Object obj2) {
                            return r4.L(i5Var, eVar3, i3Var2, d3Var3, function5, function6, z8, kVar2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 196608;
            function4 = function3;
            i13 = i7 & 64;
            if (i13 != 0) {
                if ((1572864 & i6) == 0) {
                    z6 = z5;
                    if (mVarA.t(z6)) {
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
                    if (mVarA.changed(kVar)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i8 |= i16;
                }
                if ((i8 & 4793491) != 4793490) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i8 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i20 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if ((i7 & 4) != 0) {
                            objN2 = mVarA.N();
                            if (objN2 == p008n1.m.INSTANCE.a()) {
                                objN2 = h3.l(h3.f13031a, null, null, null, 7, null);
                                mVarA.G(objN2);
                            }
                            i3Var3 = (i3) objN2;
                            i8 &= -897;
                        } else {
                            i3Var3 = i3Var;
                        }
                        if ((i7 & 8) != 0) {
                            d3VarI = h3.f13031a.i(mVarA, 6);
                            i8 &= -7169;
                        } else {
                            d3VarI = d3Var2;
                        }
                        if (i9 != 0) {
                            z9 = true;
                            function2E = v1.v.e(1655706771, true, new b(i5Var, d3VarI), mVarA, 54);
                            i17 = 54;
                        } else {
                            z9 = true;
                            i17 = 54;
                        }
                        if (i11 != 0) {
                            function2E2 = v1.v.e(1439279037, z9, new c(i5Var, i3Var3, d3VarI), mVarA, i17);
                        } else {
                            function2E2 = function4;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if (i15 != 0) {
                            objN = mVarA.N();
                            if (objN == p008n1.m.INSTANCE.a()) {
                                objN = new androidx.compose.ui.focus.k();
                                mVarA.G(objN);
                            }
                            int i21111 = i8;
                            kVar3 = (androidx.compose.ui.focus.k) objN;
                            z10 = z6;
                            d3Var4 = d3VarI;
                            i18 = i21111;
                            function4 = function2E2;
                            function7 = function2E;
                            eVar4 = eVar2;
                        } else {
                            function4 = function2E2;
                            function7 = function2E;
                            z10 = z6;
                            d3Var4 = d3VarI;
                            eVar4 = eVar2;
                            i18 = i8;
                            kVar3 = kVar;
                        }
                    } else {
                        if (i20 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if ((i7 & 4) != 0) {
                            objN2 = mVarA.N();
                            if (objN2 == p008n1.m.INSTANCE.a()) {
                                objN2 = h3.l(h3.f13031a, null, null, null, 7, null);
                                mVarA.G(objN2);
                            }
                            i3Var3 = (i3) objN2;
                            i8 &= -897;
                        } else {
                            i3Var3 = i3Var;
                        }
                        if ((i7 & 8) != 0) {
                            d3VarI = h3.f13031a.i(mVarA, 6);
                            i8 &= -7169;
                        } else {
                            d3VarI = d3Var2;
                        }
                        if (i9 != 0) {
                            z9 = true;
                            function2E = v1.v.e(1655706771, true, new b(i5Var, d3VarI), mVarA, 54);
                            i17 = 54;
                        } else {
                            z9 = true;
                            i17 = 54;
                        }
                        if (i11 != 0) {
                            function2E2 = v1.v.e(1439279037, z9, new c(i5Var, i3Var3, d3VarI), mVarA, i17);
                        } else {
                            function2E2 = function4;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if (i15 != 0) {
                            objN = mVarA.N();
                            if (objN == p008n1.m.INSTANCE.a()) {
                                objN = new androidx.compose.ui.focus.k();
                                mVarA.G(objN);
                            }
                            int i21112 = i8;
                            kVar3 = (androidx.compose.ui.focus.k) objN;
                            z10 = z6;
                            d3Var4 = d3VarI;
                            i18 = i21112;
                            function4 = function2E2;
                            function7 = function2E;
                            eVar4 = eVar2;
                        } else {
                            function4 = function2E2;
                            function7 = function2E;
                            z10 = z6;
                            d3Var4 = d3VarI;
                            eVar4 = eVar2;
                            i18 = i8;
                            kVar3 = kVar;
                        }
                    }
                    mVarA.H();
                    if (p008n1.w.P()) {
                        p008n1.w.Y(1105472031, i18, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:190)");
                    }
                    zChanged = mVarA.changed(i5Var.getLocale());
                    objN3 = mVarA.N();
                    if (zChanged) {
                        if (i5Var instanceof g0) {
                            s0VarA = ((g0) i5Var).getCalendarModel();
                        } else {
                            s0VarA = v0.a(i5Var.getLocale());
                        }
                        objN3 = s0VarA;
                        mVarA.G(objN3);
                    } else {
                        if (i5Var instanceof g0) {
                            s0VarA = ((g0) i5Var).getCalendarModel();
                        } else {
                            s0VarA = v0.a(i5Var.getLocale());
                        }
                        objN3 = s0VarA;
                        mVarA.G(objN3);
                    }
                    s0 s0Var11 = (s0) objN3;
                    if (z10) {
                        mVarA.s(-690551113);
                        bVarE = v1.v.e(-1483431603, true, new d(i5Var, d3Var4), mVarA, 54);
                        mVarA.q();
                    } else {
                        mVarA.s(-690163489);
                        mVarA.q();
                        bVarE = null;
                    }
                    v1.b bVar11 = bVarE;
                    m1.o oVar11 = m1.o.f17936a;
                    TextStyle textStyleE11 = hj.e(oVar11.o(), mVarA, 6);
                    float fM11 = oVar11.m();
                    androidx.compose.ui.focus.k kVar14 = kVar3;
                    e eVar15 = new e(i5Var, s0Var11, i3Var3, d3Var4, kVar14);
                    i3 i3Var14 = i3Var3;
                    int i21113 = i18 >> 9;
                    mVar2 = mVarA;
                    H(eVar4, function7, function4, bVar11, d3Var4, textStyleE11, fM11, v1.v.e(-1346903698, true, eVar15, mVarA, 54), mVar2, ((i18 >> 3) & 14) | 14155776 | (i21113 & 112) | (i21113 & 896) | ((i18 << 3) & 57344));
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    i3Var2 = i3Var14;
                    kVar2 = kVar14;
                    z8 = z10;
                    eVar3 = eVar4;
                    function5 = function7;
                    d3Var3 = d3Var4;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    i3Var2 = i3Var;
                    kVar2 = kVar;
                    eVar3 = eVar2;
                    d3Var3 = d3Var2;
                    function5 = function2E;
                    z8 = z6;
                }
                function6 = function4;
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.k3
                        public final Object invoke(Object obj, Object obj2) {
                            return r4.L(i5Var, eVar3, i3Var2, d3Var3, function5, function6, z8, kVar2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 1572864;
            z6 = z5;
            i15 = i7 & 128;
            if (i15 != 0) {
                i8 |= 12582912;
            } else if ((i6 & 12582912) == 0) {
                if (mVarA.changed(kVar)) {
                    i16 = 8388608;
                } else {
                    i16 = 4194304;
                }
                i8 |= i16;
            }
            if ((i8 & 4793491) != 4793490) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i8 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i20 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if ((i7 & 4) != 0) {
                        objN2 = mVarA.N();
                        if (objN2 == p008n1.m.INSTANCE.a()) {
                            objN2 = h3.l(h3.f13031a, null, null, null, 7, null);
                            mVarA.G(objN2);
                        }
                        i3Var3 = (i3) objN2;
                        i8 &= -897;
                    } else {
                        i3Var3 = i3Var;
                    }
                    if ((i7 & 8) != 0) {
                        d3VarI = h3.f13031a.i(mVarA, 6);
                        i8 &= -7169;
                    } else {
                        d3VarI = d3Var2;
                    }
                    if (i9 != 0) {
                        z9 = true;
                        function2E = v1.v.e(1655706771, true, new b(i5Var, d3VarI), mVarA, 54);
                        i17 = 54;
                    } else {
                        z9 = true;
                        i17 = 54;
                    }
                    if (i11 != 0) {
                        function2E2 = v1.v.e(1439279037, z9, new c(i5Var, i3Var3, d3VarI), mVarA, i17);
                    } else {
                        function2E2 = function4;
                    }
                    if (i13 != 0) {
                        z6 = true;
                    }
                    if (i15 != 0) {
                        objN = mVarA.N();
                        if (objN == p008n1.m.INSTANCE.a()) {
                            objN = new androidx.compose.ui.focus.k();
                            mVarA.G(objN);
                        }
                        int i21114 = i8;
                        kVar3 = (androidx.compose.ui.focus.k) objN;
                        z10 = z6;
                        d3Var4 = d3VarI;
                        i18 = i21114;
                        function4 = function2E2;
                        function7 = function2E;
                        eVar4 = eVar2;
                    } else {
                        function4 = function2E2;
                        function7 = function2E;
                        z10 = z6;
                        d3Var4 = d3VarI;
                        eVar4 = eVar2;
                        i18 = i8;
                        kVar3 = kVar;
                    }
                } else {
                    if (i20 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if ((i7 & 4) != 0) {
                        objN2 = mVarA.N();
                        if (objN2 == p008n1.m.INSTANCE.a()) {
                            objN2 = h3.l(h3.f13031a, null, null, null, 7, null);
                            mVarA.G(objN2);
                        }
                        i3Var3 = (i3) objN2;
                        i8 &= -897;
                    } else {
                        i3Var3 = i3Var;
                    }
                    if ((i7 & 8) != 0) {
                        d3VarI = h3.f13031a.i(mVarA, 6);
                        i8 &= -7169;
                    } else {
                        d3VarI = d3Var2;
                    }
                    if (i9 != 0) {
                        z9 = true;
                        function2E = v1.v.e(1655706771, true, new b(i5Var, d3VarI), mVarA, 54);
                        i17 = 54;
                    } else {
                        z9 = true;
                        i17 = 54;
                    }
                    if (i11 != 0) {
                        function2E2 = v1.v.e(1439279037, z9, new c(i5Var, i3Var3, d3VarI), mVarA, i17);
                    } else {
                        function2E2 = function4;
                    }
                    if (i13 != 0) {
                        z6 = true;
                    }
                    if (i15 != 0) {
                        objN = mVarA.N();
                        if (objN == p008n1.m.INSTANCE.a()) {
                            objN = new androidx.compose.ui.focus.k();
                            mVarA.G(objN);
                        }
                        int i21115 = i8;
                        kVar3 = (androidx.compose.ui.focus.k) objN;
                        z10 = z6;
                        d3Var4 = d3VarI;
                        i18 = i21115;
                        function4 = function2E2;
                        function7 = function2E;
                        eVar4 = eVar2;
                    } else {
                        function4 = function2E2;
                        function7 = function2E;
                        z10 = z6;
                        d3Var4 = d3VarI;
                        eVar4 = eVar2;
                        i18 = i8;
                        kVar3 = kVar;
                    }
                }
                mVarA.H();
                if (p008n1.w.P()) {
                    p008n1.w.Y(1105472031, i18, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:190)");
                }
                zChanged = mVarA.changed(i5Var.getLocale());
                objN3 = mVarA.N();
                if (zChanged) {
                    if (i5Var instanceof g0) {
                        s0VarA = ((g0) i5Var).getCalendarModel();
                    } else {
                        s0VarA = v0.a(i5Var.getLocale());
                    }
                    objN3 = s0VarA;
                    mVarA.G(objN3);
                } else {
                    if (i5Var instanceof g0) {
                        s0VarA = ((g0) i5Var).getCalendarModel();
                    } else {
                        s0VarA = v0.a(i5Var.getLocale());
                    }
                    objN3 = s0VarA;
                    mVarA.G(objN3);
                }
                s0 s0Var12 = (s0) objN3;
                if (z10) {
                    mVarA.s(-690551113);
                    bVarE = v1.v.e(-1483431603, true, new d(i5Var, d3Var4), mVarA, 54);
                    mVarA.q();
                } else {
                    mVarA.s(-690163489);
                    mVarA.q();
                    bVarE = null;
                }
                v1.b bVar12 = bVarE;
                m1.o oVar12 = m1.o.f17936a;
                TextStyle textStyleE12 = hj.e(oVar12.o(), mVarA, 6);
                float fM12 = oVar12.m();
                androidx.compose.ui.focus.k kVar15 = kVar3;
                e eVar16 = new e(i5Var, s0Var12, i3Var3, d3Var4, kVar15);
                i3 i3Var15 = i3Var3;
                int i21116 = i18 >> 9;
                mVar2 = mVarA;
                H(eVar4, function7, function4, bVar12, d3Var4, textStyleE12, fM12, v1.v.e(-1346903698, true, eVar16, mVarA, 54), mVar2, ((i18 >> 3) & 14) | 14155776 | (i21116 & 112) | (i21116 & 896) | ((i18 << 3) & 57344));
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
                i3Var2 = i3Var15;
                kVar2 = kVar15;
                z8 = z10;
                eVar3 = eVar4;
                function5 = function7;
                d3Var3 = d3Var4;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                i3Var2 = i3Var;
                kVar2 = kVar;
                eVar3 = eVar2;
                d3Var3 = d3Var2;
                function5 = function2E;
                z8 = z6;
            }
            function6 = function4;
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.k3
                    public final Object invoke(Object obj, Object obj2) {
                        return r4.L(i5Var, eVar3, i3Var2, d3Var3, function5, function6, z8, kVar2, i6, i7, (m) obj, ((Integer) obj2).intValue());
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
                if (mVarA.P(function4)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i8 |= i12;
            }
            i13 = i7 & 64;
            if (i13 != 0) {
                if ((1572864 & i6) == 0) {
                    z6 = z5;
                    if (mVarA.t(z6)) {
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
                    if (mVarA.changed(kVar)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i8 |= i16;
                }
                if ((i8 & 4793491) != 4793490) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i8 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i20 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if ((i7 & 4) != 0) {
                            objN2 = mVarA.N();
                            if (objN2 == p008n1.m.INSTANCE.a()) {
                                objN2 = h3.l(h3.f13031a, null, null, null, 7, null);
                                mVarA.G(objN2);
                            }
                            i3Var3 = (i3) objN2;
                            i8 &= -897;
                        } else {
                            i3Var3 = i3Var;
                        }
                        if ((i7 & 8) != 0) {
                            d3VarI = h3.f13031a.i(mVarA, 6);
                            i8 &= -7169;
                        } else {
                            d3VarI = d3Var2;
                        }
                        if (i9 != 0) {
                            z9 = true;
                            function2E = v1.v.e(1655706771, true, new b(i5Var, d3VarI), mVarA, 54);
                            i17 = 54;
                        } else {
                            z9 = true;
                            i17 = 54;
                        }
                        if (i11 != 0) {
                            function2E2 = v1.v.e(1439279037, z9, new c(i5Var, i3Var3, d3VarI), mVarA, i17);
                        } else {
                            function2E2 = function4;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if (i15 != 0) {
                            objN = mVarA.N();
                            if (objN == p008n1.m.INSTANCE.a()) {
                                objN = new androidx.compose.ui.focus.k();
                                mVarA.G(objN);
                            }
                            int i21117 = i8;
                            kVar3 = (androidx.compose.ui.focus.k) objN;
                            z10 = z6;
                            d3Var4 = d3VarI;
                            i18 = i21117;
                            function4 = function2E2;
                            function7 = function2E;
                            eVar4 = eVar2;
                        } else {
                            function4 = function2E2;
                            function7 = function2E;
                            z10 = z6;
                            d3Var4 = d3VarI;
                            eVar4 = eVar2;
                            i18 = i8;
                            kVar3 = kVar;
                        }
                    } else {
                        if (i20 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if ((i7 & 4) != 0) {
                            objN2 = mVarA.N();
                            if (objN2 == p008n1.m.INSTANCE.a()) {
                                objN2 = h3.l(h3.f13031a, null, null, null, 7, null);
                                mVarA.G(objN2);
                            }
                            i3Var3 = (i3) objN2;
                            i8 &= -897;
                        } else {
                            i3Var3 = i3Var;
                        }
                        if ((i7 & 8) != 0) {
                            d3VarI = h3.f13031a.i(mVarA, 6);
                            i8 &= -7169;
                        } else {
                            d3VarI = d3Var2;
                        }
                        if (i9 != 0) {
                            z9 = true;
                            function2E = v1.v.e(1655706771, true, new b(i5Var, d3VarI), mVarA, 54);
                            i17 = 54;
                        } else {
                            z9 = true;
                            i17 = 54;
                        }
                        if (i11 != 0) {
                            function2E2 = v1.v.e(1439279037, z9, new c(i5Var, i3Var3, d3VarI), mVarA, i17);
                        } else {
                            function2E2 = function4;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if (i15 != 0) {
                            objN = mVarA.N();
                            if (objN == p008n1.m.INSTANCE.a()) {
                                objN = new androidx.compose.ui.focus.k();
                                mVarA.G(objN);
                            }
                            int i21118 = i8;
                            kVar3 = (androidx.compose.ui.focus.k) objN;
                            z10 = z6;
                            d3Var4 = d3VarI;
                            i18 = i21118;
                            function4 = function2E2;
                            function7 = function2E;
                            eVar4 = eVar2;
                        } else {
                            function4 = function2E2;
                            function7 = function2E;
                            z10 = z6;
                            d3Var4 = d3VarI;
                            eVar4 = eVar2;
                            i18 = i8;
                            kVar3 = kVar;
                        }
                    }
                    mVarA.H();
                    if (p008n1.w.P()) {
                        p008n1.w.Y(1105472031, i18, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:190)");
                    }
                    zChanged = mVarA.changed(i5Var.getLocale());
                    objN3 = mVarA.N();
                    if (zChanged) {
                        if (i5Var instanceof g0) {
                            s0VarA = ((g0) i5Var).getCalendarModel();
                        } else {
                            s0VarA = v0.a(i5Var.getLocale());
                        }
                        objN3 = s0VarA;
                        mVarA.G(objN3);
                    } else {
                        if (i5Var instanceof g0) {
                            s0VarA = ((g0) i5Var).getCalendarModel();
                        } else {
                            s0VarA = v0.a(i5Var.getLocale());
                        }
                        objN3 = s0VarA;
                        mVarA.G(objN3);
                    }
                    s0 s0Var13 = (s0) objN3;
                    if (z10) {
                        mVarA.s(-690551113);
                        bVarE = v1.v.e(-1483431603, true, new d(i5Var, d3Var4), mVarA, 54);
                        mVarA.q();
                    } else {
                        mVarA.s(-690163489);
                        mVarA.q();
                        bVarE = null;
                    }
                    v1.b bVar13 = bVarE;
                    m1.o oVar13 = m1.o.f17936a;
                    TextStyle textStyleE13 = hj.e(oVar13.o(), mVarA, 6);
                    float fM13 = oVar13.m();
                    androidx.compose.ui.focus.k kVar16 = kVar3;
                    e eVar17 = new e(i5Var, s0Var13, i3Var3, d3Var4, kVar16);
                    i3 i3Var16 = i3Var3;
                    int i21119 = i18 >> 9;
                    mVar2 = mVarA;
                    H(eVar4, function7, function4, bVar13, d3Var4, textStyleE13, fM13, v1.v.e(-1346903698, true, eVar17, mVarA, 54), mVar2, ((i18 >> 3) & 14) | 14155776 | (i21119 & 112) | (i21119 & 896) | ((i18 << 3) & 57344));
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    i3Var2 = i3Var16;
                    kVar2 = kVar16;
                    z8 = z10;
                    eVar3 = eVar4;
                    function5 = function7;
                    d3Var3 = d3Var4;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    i3Var2 = i3Var;
                    kVar2 = kVar;
                    eVar3 = eVar2;
                    d3Var3 = d3Var2;
                    function5 = function2E;
                    z8 = z6;
                }
                function6 = function4;
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.k3
                        public final Object invoke(Object obj, Object obj2) {
                            return r4.L(i5Var, eVar3, i3Var2, d3Var3, function5, function6, z8, kVar2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 1572864;
            z6 = z5;
            i15 = i7 & 128;
            if (i15 != 0) {
                i8 |= 12582912;
            } else if ((i6 & 12582912) == 0) {
                if (mVarA.changed(kVar)) {
                    i16 = 8388608;
                } else {
                    i16 = 4194304;
                }
                i8 |= i16;
            }
            if ((i8 & 4793491) != 4793490) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i8 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i20 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if ((i7 & 4) != 0) {
                        objN2 = mVarA.N();
                        if (objN2 == p008n1.m.INSTANCE.a()) {
                            objN2 = h3.l(h3.f13031a, null, null, null, 7, null);
                            mVarA.G(objN2);
                        }
                        i3Var3 = (i3) objN2;
                        i8 &= -897;
                    } else {
                        i3Var3 = i3Var;
                    }
                    if ((i7 & 8) != 0) {
                        d3VarI = h3.f13031a.i(mVarA, 6);
                        i8 &= -7169;
                    } else {
                        d3VarI = d3Var2;
                    }
                    if (i9 != 0) {
                        z9 = true;
                        function2E = v1.v.e(1655706771, true, new b(i5Var, d3VarI), mVarA, 54);
                        i17 = 54;
                    } else {
                        z9 = true;
                        i17 = 54;
                    }
                    if (i11 != 0) {
                        function2E2 = v1.v.e(1439279037, z9, new c(i5Var, i3Var3, d3VarI), mVarA, i17);
                    } else {
                        function2E2 = function4;
                    }
                    if (i13 != 0) {
                        z6 = true;
                    }
                    if (i15 != 0) {
                        objN = mVarA.N();
                        if (objN == p008n1.m.INSTANCE.a()) {
                            objN = new androidx.compose.ui.focus.k();
                            mVarA.G(objN);
                        }
                        int i211110 = i8;
                        kVar3 = (androidx.compose.ui.focus.k) objN;
                        z10 = z6;
                        d3Var4 = d3VarI;
                        i18 = i211110;
                        function4 = function2E2;
                        function7 = function2E;
                        eVar4 = eVar2;
                    } else {
                        function4 = function2E2;
                        function7 = function2E;
                        z10 = z6;
                        d3Var4 = d3VarI;
                        eVar4 = eVar2;
                        i18 = i8;
                        kVar3 = kVar;
                    }
                } else {
                    if (i20 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if ((i7 & 4) != 0) {
                        objN2 = mVarA.N();
                        if (objN2 == p008n1.m.INSTANCE.a()) {
                            objN2 = h3.l(h3.f13031a, null, null, null, 7, null);
                            mVarA.G(objN2);
                        }
                        i3Var3 = (i3) objN2;
                        i8 &= -897;
                    } else {
                        i3Var3 = i3Var;
                    }
                    if ((i7 & 8) != 0) {
                        d3VarI = h3.f13031a.i(mVarA, 6);
                        i8 &= -7169;
                    } else {
                        d3VarI = d3Var2;
                    }
                    if (i9 != 0) {
                        z9 = true;
                        function2E = v1.v.e(1655706771, true, new b(i5Var, d3VarI), mVarA, 54);
                        i17 = 54;
                    } else {
                        z9 = true;
                        i17 = 54;
                    }
                    if (i11 != 0) {
                        function2E2 = v1.v.e(1439279037, z9, new c(i5Var, i3Var3, d3VarI), mVarA, i17);
                    } else {
                        function2E2 = function4;
                    }
                    if (i13 != 0) {
                        z6 = true;
                    }
                    if (i15 != 0) {
                        objN = mVarA.N();
                        if (objN == p008n1.m.INSTANCE.a()) {
                            objN = new androidx.compose.ui.focus.k();
                            mVarA.G(objN);
                        }
                        int i211111 = i8;
                        kVar3 = (androidx.compose.ui.focus.k) objN;
                        z10 = z6;
                        d3Var4 = d3VarI;
                        i18 = i211111;
                        function4 = function2E2;
                        function7 = function2E;
                        eVar4 = eVar2;
                    } else {
                        function4 = function2E2;
                        function7 = function2E;
                        z10 = z6;
                        d3Var4 = d3VarI;
                        eVar4 = eVar2;
                        i18 = i8;
                        kVar3 = kVar;
                    }
                }
                mVarA.H();
                if (p008n1.w.P()) {
                    p008n1.w.Y(1105472031, i18, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:190)");
                }
                zChanged = mVarA.changed(i5Var.getLocale());
                objN3 = mVarA.N();
                if (zChanged) {
                    if (i5Var instanceof g0) {
                        s0VarA = ((g0) i5Var).getCalendarModel();
                    } else {
                        s0VarA = v0.a(i5Var.getLocale());
                    }
                    objN3 = s0VarA;
                    mVarA.G(objN3);
                } else {
                    if (i5Var instanceof g0) {
                        s0VarA = ((g0) i5Var).getCalendarModel();
                    } else {
                        s0VarA = v0.a(i5Var.getLocale());
                    }
                    objN3 = s0VarA;
                    mVarA.G(objN3);
                }
                s0 s0Var14 = (s0) objN3;
                if (z10) {
                    mVarA.s(-690551113);
                    bVarE = v1.v.e(-1483431603, true, new d(i5Var, d3Var4), mVarA, 54);
                    mVarA.q();
                } else {
                    mVarA.s(-690163489);
                    mVarA.q();
                    bVarE = null;
                }
                v1.b bVar14 = bVarE;
                m1.o oVar14 = m1.o.f17936a;
                TextStyle textStyleE14 = hj.e(oVar14.o(), mVarA, 6);
                float fM14 = oVar14.m();
                androidx.compose.ui.focus.k kVar17 = kVar3;
                e eVar18 = new e(i5Var, s0Var14, i3Var3, d3Var4, kVar17);
                i3 i3Var17 = i3Var3;
                int i211112 = i18 >> 9;
                mVar2 = mVarA;
                H(eVar4, function7, function4, bVar14, d3Var4, textStyleE14, fM14, v1.v.e(-1346903698, true, eVar18, mVarA, 54), mVar2, ((i18 >> 3) & 14) | 14155776 | (i211112 & 112) | (i211112 & 896) | ((i18 << 3) & 57344));
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
                i3Var2 = i3Var17;
                kVar2 = kVar17;
                z8 = z10;
                eVar3 = eVar4;
                function5 = function7;
                d3Var3 = d3Var4;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                i3Var2 = i3Var;
                kVar2 = kVar;
                eVar3 = eVar2;
                d3Var3 = d3Var2;
                function5 = function2E;
                z8 = z6;
            }
            function6 = function4;
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.k3
                    public final Object invoke(Object obj, Object obj2) {
                        return r4.L(i5Var, eVar3, i3Var2, d3Var3, function5, function6, z8, kVar2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 196608;
        function4 = function3;
        i13 = i7 & 64;
        if (i13 != 0) {
            if ((1572864 & i6) == 0) {
                z6 = z5;
                if (mVarA.t(z6)) {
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
                if (mVarA.changed(kVar)) {
                    i16 = 8388608;
                } else {
                    i16 = 4194304;
                }
                i8 |= i16;
            }
            if ((i8 & 4793491) != 4793490) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i8 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i20 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if ((i7 & 4) != 0) {
                        objN2 = mVarA.N();
                        if (objN2 == p008n1.m.INSTANCE.a()) {
                            objN2 = h3.l(h3.f13031a, null, null, null, 7, null);
                            mVarA.G(objN2);
                        }
                        i3Var3 = (i3) objN2;
                        i8 &= -897;
                    } else {
                        i3Var3 = i3Var;
                    }
                    if ((i7 & 8) != 0) {
                        d3VarI = h3.f13031a.i(mVarA, 6);
                        i8 &= -7169;
                    } else {
                        d3VarI = d3Var2;
                    }
                    if (i9 != 0) {
                        z9 = true;
                        function2E = v1.v.e(1655706771, true, new b(i5Var, d3VarI), mVarA, 54);
                        i17 = 54;
                    } else {
                        z9 = true;
                        i17 = 54;
                    }
                    if (i11 != 0) {
                        function2E2 = v1.v.e(1439279037, z9, new c(i5Var, i3Var3, d3VarI), mVarA, i17);
                    } else {
                        function2E2 = function4;
                    }
                    if (i13 != 0) {
                        z6 = true;
                    }
                    if (i15 != 0) {
                        objN = mVarA.N();
                        if (objN == p008n1.m.INSTANCE.a()) {
                            objN = new androidx.compose.ui.focus.k();
                            mVarA.G(objN);
                        }
                        int i211113 = i8;
                        kVar3 = (androidx.compose.ui.focus.k) objN;
                        z10 = z6;
                        d3Var4 = d3VarI;
                        i18 = i211113;
                        function4 = function2E2;
                        function7 = function2E;
                        eVar4 = eVar2;
                    } else {
                        function4 = function2E2;
                        function7 = function2E;
                        z10 = z6;
                        d3Var4 = d3VarI;
                        eVar4 = eVar2;
                        i18 = i8;
                        kVar3 = kVar;
                    }
                } else {
                    if (i20 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if ((i7 & 4) != 0) {
                        objN2 = mVarA.N();
                        if (objN2 == p008n1.m.INSTANCE.a()) {
                            objN2 = h3.l(h3.f13031a, null, null, null, 7, null);
                            mVarA.G(objN2);
                        }
                        i3Var3 = (i3) objN2;
                        i8 &= -897;
                    } else {
                        i3Var3 = i3Var;
                    }
                    if ((i7 & 8) != 0) {
                        d3VarI = h3.f13031a.i(mVarA, 6);
                        i8 &= -7169;
                    } else {
                        d3VarI = d3Var2;
                    }
                    if (i9 != 0) {
                        z9 = true;
                        function2E = v1.v.e(1655706771, true, new b(i5Var, d3VarI), mVarA, 54);
                        i17 = 54;
                    } else {
                        z9 = true;
                        i17 = 54;
                    }
                    if (i11 != 0) {
                        function2E2 = v1.v.e(1439279037, z9, new c(i5Var, i3Var3, d3VarI), mVarA, i17);
                    } else {
                        function2E2 = function4;
                    }
                    if (i13 != 0) {
                        z6 = true;
                    }
                    if (i15 != 0) {
                        objN = mVarA.N();
                        if (objN == p008n1.m.INSTANCE.a()) {
                            objN = new androidx.compose.ui.focus.k();
                            mVarA.G(objN);
                        }
                        int i211114 = i8;
                        kVar3 = (androidx.compose.ui.focus.k) objN;
                        z10 = z6;
                        d3Var4 = d3VarI;
                        i18 = i211114;
                        function4 = function2E2;
                        function7 = function2E;
                        eVar4 = eVar2;
                    } else {
                        function4 = function2E2;
                        function7 = function2E;
                        z10 = z6;
                        d3Var4 = d3VarI;
                        eVar4 = eVar2;
                        i18 = i8;
                        kVar3 = kVar;
                    }
                }
                mVarA.H();
                if (p008n1.w.P()) {
                    p008n1.w.Y(1105472031, i18, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:190)");
                }
                zChanged = mVarA.changed(i5Var.getLocale());
                objN3 = mVarA.N();
                if (zChanged) {
                    if (i5Var instanceof g0) {
                        s0VarA = ((g0) i5Var).getCalendarModel();
                    } else {
                        s0VarA = v0.a(i5Var.getLocale());
                    }
                    objN3 = s0VarA;
                    mVarA.G(objN3);
                } else {
                    if (i5Var instanceof g0) {
                        s0VarA = ((g0) i5Var).getCalendarModel();
                    } else {
                        s0VarA = v0.a(i5Var.getLocale());
                    }
                    objN3 = s0VarA;
                    mVarA.G(objN3);
                }
                s0 s0Var15 = (s0) objN3;
                if (z10) {
                    mVarA.s(-690551113);
                    bVarE = v1.v.e(-1483431603, true, new d(i5Var, d3Var4), mVarA, 54);
                    mVarA.q();
                } else {
                    mVarA.s(-690163489);
                    mVarA.q();
                    bVarE = null;
                }
                v1.b bVar15 = bVarE;
                m1.o oVar15 = m1.o.f17936a;
                TextStyle textStyleE15 = hj.e(oVar15.o(), mVarA, 6);
                float fM15 = oVar15.m();
                androidx.compose.ui.focus.k kVar18 = kVar3;
                e eVar19 = new e(i5Var, s0Var15, i3Var3, d3Var4, kVar18);
                i3 i3Var18 = i3Var3;
                int i211115 = i18 >> 9;
                mVar2 = mVarA;
                H(eVar4, function7, function4, bVar15, d3Var4, textStyleE15, fM15, v1.v.e(-1346903698, true, eVar19, mVarA, 54), mVar2, ((i18 >> 3) & 14) | 14155776 | (i211115 & 112) | (i211115 & 896) | ((i18 << 3) & 57344));
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
                i3Var2 = i3Var18;
                kVar2 = kVar18;
                z8 = z10;
                eVar3 = eVar4;
                function5 = function7;
                d3Var3 = d3Var4;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                i3Var2 = i3Var;
                kVar2 = kVar;
                eVar3 = eVar2;
                d3Var3 = d3Var2;
                function5 = function2E;
                z8 = z6;
            }
            function6 = function4;
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.k3
                    public final Object invoke(Object obj, Object obj2) {
                        return r4.L(i5Var, eVar3, i3Var2, d3Var3, function5, function6, z8, kVar2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 1572864;
        z6 = z5;
        i15 = i7 & 128;
        if (i15 != 0) {
            i8 |= 12582912;
        } else if ((i6 & 12582912) == 0) {
            if (mVarA.changed(kVar)) {
                i16 = 8388608;
            } else {
                i16 = 4194304;
            }
            i8 |= i16;
        }
        if ((i8 & 4793491) != 4793490) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (mVarA.e(z7, i8 & 1)) {
            mVarA.Q();
            if ((i6 & 1) != 0) {
                if (i20 != 0) {
                    eVar2 = androidx.compose.ui.e.INSTANCE;
                }
                if ((i7 & 4) != 0) {
                    objN2 = mVarA.N();
                    if (objN2 == p008n1.m.INSTANCE.a()) {
                        objN2 = h3.l(h3.f13031a, null, null, null, 7, null);
                        mVarA.G(objN2);
                    }
                    i3Var3 = (i3) objN2;
                    i8 &= -897;
                } else {
                    i3Var3 = i3Var;
                }
                if ((i7 & 8) != 0) {
                    d3VarI = h3.f13031a.i(mVarA, 6);
                    i8 &= -7169;
                } else {
                    d3VarI = d3Var2;
                }
                if (i9 != 0) {
                    z9 = true;
                    function2E = v1.v.e(1655706771, true, new b(i5Var, d3VarI), mVarA, 54);
                    i17 = 54;
                } else {
                    z9 = true;
                    i17 = 54;
                }
                if (i11 != 0) {
                    function2E2 = v1.v.e(1439279037, z9, new c(i5Var, i3Var3, d3VarI), mVarA, i17);
                } else {
                    function2E2 = function4;
                }
                if (i13 != 0) {
                    z6 = true;
                }
                if (i15 != 0) {
                    objN = mVarA.N();
                    if (objN == p008n1.m.INSTANCE.a()) {
                        objN = new androidx.compose.ui.focus.k();
                        mVarA.G(objN);
                    }
                    int i211116 = i8;
                    kVar3 = (androidx.compose.ui.focus.k) objN;
                    z10 = z6;
                    d3Var4 = d3VarI;
                    i18 = i211116;
                    function4 = function2E2;
                    function7 = function2E;
                    eVar4 = eVar2;
                } else {
                    function4 = function2E2;
                    function7 = function2E;
                    z10 = z6;
                    d3Var4 = d3VarI;
                    eVar4 = eVar2;
                    i18 = i8;
                    kVar3 = kVar;
                }
            } else {
                if (i20 != 0) {
                    eVar2 = androidx.compose.ui.e.INSTANCE;
                }
                if ((i7 & 4) != 0) {
                    objN2 = mVarA.N();
                    if (objN2 == p008n1.m.INSTANCE.a()) {
                        objN2 = h3.l(h3.f13031a, null, null, null, 7, null);
                        mVarA.G(objN2);
                    }
                    i3Var3 = (i3) objN2;
                    i8 &= -897;
                } else {
                    i3Var3 = i3Var;
                }
                if ((i7 & 8) != 0) {
                    d3VarI = h3.f13031a.i(mVarA, 6);
                    i8 &= -7169;
                } else {
                    d3VarI = d3Var2;
                }
                if (i9 != 0) {
                    z9 = true;
                    function2E = v1.v.e(1655706771, true, new b(i5Var, d3VarI), mVarA, 54);
                    i17 = 54;
                } else {
                    z9 = true;
                    i17 = 54;
                }
                if (i11 != 0) {
                    function2E2 = v1.v.e(1439279037, z9, new c(i5Var, i3Var3, d3VarI), mVarA, i17);
                } else {
                    function2E2 = function4;
                }
                if (i13 != 0) {
                    z6 = true;
                }
                if (i15 != 0) {
                    objN = mVarA.N();
                    if (objN == p008n1.m.INSTANCE.a()) {
                        objN = new androidx.compose.ui.focus.k();
                        mVarA.G(objN);
                    }
                    int i211117 = i8;
                    kVar3 = (androidx.compose.ui.focus.k) objN;
                    z10 = z6;
                    d3Var4 = d3VarI;
                    i18 = i211117;
                    function4 = function2E2;
                    function7 = function2E;
                    eVar4 = eVar2;
                } else {
                    function4 = function2E2;
                    function7 = function2E;
                    z10 = z6;
                    d3Var4 = d3VarI;
                    eVar4 = eVar2;
                    i18 = i8;
                    kVar3 = kVar;
                }
            }
            mVarA.H();
            if (p008n1.w.P()) {
                p008n1.w.Y(1105472031, i18, -1, "androidx.compose.material3.DatePicker (DatePicker.kt:190)");
            }
            zChanged = mVarA.changed(i5Var.getLocale());
            objN3 = mVarA.N();
            if (zChanged) {
                if (i5Var instanceof g0) {
                    s0VarA = ((g0) i5Var).getCalendarModel();
                } else {
                    s0VarA = v0.a(i5Var.getLocale());
                }
                objN3 = s0VarA;
                mVarA.G(objN3);
            } else {
                if (i5Var instanceof g0) {
                    s0VarA = ((g0) i5Var).getCalendarModel();
                } else {
                    s0VarA = v0.a(i5Var.getLocale());
                }
                objN3 = s0VarA;
                mVarA.G(objN3);
            }
            s0 s0Var16 = (s0) objN3;
            if (z10) {
                mVarA.s(-690551113);
                bVarE = v1.v.e(-1483431603, true, new d(i5Var, d3Var4), mVarA, 54);
                mVarA.q();
            } else {
                mVarA.s(-690163489);
                mVarA.q();
                bVarE = null;
            }
            v1.b bVar16 = bVarE;
            m1.o oVar16 = m1.o.f17936a;
            TextStyle textStyleE16 = hj.e(oVar16.o(), mVarA, 6);
            float fM16 = oVar16.m();
            androidx.compose.ui.focus.k kVar19 = kVar3;
            e eVar110 = new e(i5Var, s0Var16, i3Var3, d3Var4, kVar19);
            i3 i3Var19 = i3Var3;
            int i211118 = i18 >> 9;
            mVar2 = mVarA;
            H(eVar4, function7, function4, bVar16, d3Var4, textStyleE16, fM16, v1.v.e(-1346903698, true, eVar110, mVarA, 54), mVar2, ((i18 >> 3) & 14) | 14155776 | (i211118 & 112) | (i211118 & 896) | ((i18 << 3) & 57344));
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
            i3Var2 = i3Var19;
            kVar2 = kVar19;
            z8 = z10;
            eVar3 = eVar4;
            function5 = function7;
            d3Var3 = d3Var4;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            i3Var2 = i3Var;
            kVar2 = kVar;
            eVar3 = eVar2;
            d3Var3 = d3Var2;
            function5 = function2E;
            z8 = z6;
        }
        function6 = function4;
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.k3
                public final Object invoke(Object obj, Object obj2) {
                    return r4.L(i5Var, eVar3, i3Var2, d3Var3, function5, function6, z8, kVar2, i6, i7, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit L(i5 i5Var, androidx.compose.ui.e eVar, i3 i3Var, d3 d3Var, Function2 function2, Function2 function3, boolean z5, androidx.compose.ui.focus.k kVar, int i6, int i7, p008n1.m mVar, int i8) throws NoWhenBranchMatchedException {
        K(i5Var, eVar, i3Var, d3Var, function2, function3, z5, kVar, mVar, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void M(final Long l6, final long j6, final Function1<? super Long, Unit> function1, final Function1<? super Long, Unit> function2, final s0 s0Var, final IntRange intRange, final i3 i3Var, final qc qcVar, final d3 d3Var, p008n1.m mVar, final int i6) throws NoWhenBranchMatchedException {
        int i7;
        p008n1.m mVarA = mVar.A(-434467002);
        if ((i6 & 6) == 0) {
            i7 = (mVarA.changed(l6) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= mVarA.x(j6) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= mVarA.P(function1) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i7 |= mVarA.P(function2) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            i7 |= mVarA.P(s0Var) ? 16384 : 8192;
        }
        if ((196608 & i6) == 0) {
            i7 |= mVarA.P(intRange) ? 131072 : 65536;
        }
        if ((1572864 & i6) == 0) {
            i7 |= (2097152 & i6) == 0 ? mVarA.changed(i3Var) : mVarA.P(i3Var) ? 1048576 : 524288;
        }
        if ((12582912 & i6) == 0) {
            i7 |= mVarA.changed(qcVar) ? 8388608 : 4194304;
        }
        if ((100663296 & i6) == 0) {
            i7 |= mVarA.changed(d3Var) ? 67108864 : 33554432;
        }
        if (mVarA.e((38347923 & i7) != 38347922, i7 & 1)) {
            if (p008n1.w.P()) {
                p008n1.w.Y(-434467002, i7, -1, "androidx.compose.material3.DatePickerContent (DatePicker.kt:1537)");
            }
            CalendarMonth calendarMonthH = s0Var.h(j6);
            int iCoerceAtLeast = RangesKt.coerceAtLeast(calendarMonthH.f(intRange), 0);
            final LazyListState lazyListStateC = androidx.compose.foundation.lazy.b.c(iCoerceAtLeast, 0, mVarA, 0, 2);
            Integer numValueOf = Integer.valueOf(iCoerceAtLeast);
            boolean zChanged = mVarA.changed(lazyListStateC) | mVarA.w(iCoerceAtLeast);
            Object objN = mVarA.N();
            if (zChanged || objN == p008n1.m.INSTANCE.a()) {
                objN = new f(lazyListStateC, iCoerceAtLeast, null);
                mVarA.G(objN);
            }
            p008n1.Function0.g(numValueOf, (Function2) objN, mVarA, 0);
            Object objN2 = mVarA.N();
            p008n1.m.Companion companion = p008n1.m.INSTANCE;
            if (objN2 == companion.a()) {
                objN2 = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                mVarA.G(objN2);
            }
            final p0 p0Var = (p0) objN2;
            Object[] objArr = new Object[0];
            Object objN3 = mVarA.N();
            if (objN3 == companion.a()) {
                objN3 = new Function0() { // from class: i1.p3
                    public final Object invoke() {
                        return r4.N();
                    }
                };
                mVarA.G(objN3);
            }
            final b2 b2Var = (b2) x1.h.g(objArr, (Function0) objN3, mVarA, 48);
            androidx.compose.ui.e.Companion companion2 = androidx.compose.ui.e.INSTANCE;
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.f3631a;
            androidx.compose.foundation.layout.j.m mVarK = jVar.k();
            b2.e.Companion companion3 = b2.e.INSTANCE;
            d0 d0VarA = c0.a(mVarK, companion3.k(), mVarA, 0);
            int iA = p008n1.h.a(mVarA, 0);
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, companion2);
            z2.g.Companion companion4 = z2.g.INSTANCE;
            int i8 = i7;
            Function0<z2.g> function0A = companion4.a();
            if (mVarA.B() == null) {
                p008n1.h.d();
            }
            mVarA.k();
            if (mVarA.getInserting()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            p008n1.m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarA, companion4.e());
            z4.b(mVarA2, i0VarF, companion4.g());
            Function2<z2.g, Integer, Unit> function2B = companion4.b();
            if (mVarA2.getInserting() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iA))) {
                mVarA2.G(Integer.valueOf(iA));
                mVarA2.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA2, eVarE, companion4.f());
            g0 g0Var = g0.f3565a;
            float f6 = f14184c;
            androidx.compose.ui.e eVarP = p2.p(companion2, f6, 0.0f, 2, null);
            boolean canScrollForward = lazyListStateC.getCanScrollForward();
            boolean canScrollBackward = lazyListStateC.getCanScrollBackward();
            boolean zO = O(b2Var);
            String strB = i3Var.b(Long.valueOf(j6), s0Var.getLocale());
            if (strB == null) {
                strB = "-";
            }
            boolean zP = mVarA.P(p0Var) | mVarA.changed(lazyListStateC);
            String str = strB;
            Object objN4 = mVarA.N();
            if (zP || objN4 == companion.a()) {
                objN4 = new Function0() { // from class: i1.q3
                    public final Object invoke() {
                        return r4.Q(p0Var, lazyListStateC);
                    }
                };
                mVarA.G(objN4);
            }
            Function0 function0 = (Function0) objN4;
            boolean zP2 = mVarA.P(p0Var) | mVarA.changed(lazyListStateC);
            Object objN5 = mVarA.N();
            if (zP2 || objN5 == companion.a()) {
                objN5 = new Function0() { // from class: i1.r3
                    public final Object invoke() {
                        return r4.R(p0Var, lazyListStateC);
                    }
                };
                mVarA.G(objN5);
            }
            Function0 function3 = (Function0) objN5;
            boolean zChanged2 = mVarA.changed(b2Var);
            Object objN6 = mVarA.N();
            if (zChanged2 || objN6 == companion.a()) {
                objN6 = new Function0() { // from class: i1.s3
                    public final Object invoke() {
                        return r4.S(b2Var);
                    }
                };
                mVarA.G(objN6);
            }
            Function0 function4 = (Function0) objN6;
            int i9 = i8 & 234881024;
            i0(eVarP, canScrollForward, canScrollBackward, zO, str, function0, function3, function4, d3Var, mVarA, i9 | 6);
            d0 d0VarI = androidx.compose.foundation.layout.q.i(companion3.o(), false);
            int iA2 = p008n1.h.a(mVarA, 0);
            i0 i0VarF2 = mVarA.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA, companion2);
            Function0<z2.g> function0A2 = companion4.a();
            if (mVarA.B() == null) {
                p008n1.h.d();
            }
            mVarA.k();
            if (mVarA.getInserting()) {
                mVarA.T(function0A2);
            } else {
                mVarA.g();
            }
            p008n1.m mVarA3 = z4.a(mVarA);
            z4.b(mVarA3, d0VarI, companion4.e());
            z4.b(mVarA3, i0VarF2, companion4.g());
            Function2<z2.g, Integer, Unit> function2B2 = companion4.b();
            if (mVarA3.getInserting() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iA2))) {
                mVarA3.G(Integer.valueOf(iA2));
                mVarA3.c(Integer.valueOf(iA2), function2B2);
            }
            z4.b(mVarA3, eVarE2, companion4.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3814a;
            androidx.compose.ui.e eVarP2 = p2.p(companion2, f6, 0.0f, 2, null);
            d0 d0VarA2 = c0.a(jVar.k(), companion3.k(), mVarA, 0);
            int iA3 = p008n1.h.a(mVarA, 0);
            i0 i0VarF3 = mVarA.f();
            androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA, eVarP2);
            Function0<z2.g> function0A3 = companion4.a();
            if (mVarA.B() == null) {
                p008n1.h.d();
            }
            mVarA.k();
            if (mVarA.getInserting()) {
                mVarA.T(function0A3);
            } else {
                mVarA.g();
            }
            p008n1.m mVarA4 = z4.a(mVarA);
            z4.b(mVarA4, d0VarA2, companion4.e());
            z4.b(mVarA4, i0VarF3, companion4.g());
            Function2<z2.g, Integer, Unit> function2B3 = companion4.b();
            if (mVarA4.getInserting() || !Intrinsics.areEqual(mVarA4.N(), Integer.valueOf(iA3))) {
                mVarA4.G(Integer.valueOf(iA3));
                mVarA4.c(Integer.valueOf(iA3), function2B3);
            }
            z4.b(mVarA4, eVarE3, companion4.f());
            t0(d3Var, s0Var, mVarA, ((i8 >> 24) & 14) | ((i8 >> 9) & 112));
            b0(lazyListStateC, l6, function1, function2, s0Var, intRange, i3Var, qcVar, d3Var, mVarA, ((i8 << 3) & 112) | (i8 & 896) | (i8 & 7168) | (57344 & i8) | (458752 & i8) | (3670016 & i8) | (i8 & 29360128) | i9);
            mVarA.i();
            b0 b0Var = b0.DefaultEffects;
            h0 h0VarB = s9.b(b0Var, mVarA, 6);
            h0 h0VarB2 = s9.b(b0.FastEffects, mVarA, 6);
            h0 h0VarB3 = s9.b(b0Var, mVarA, 6);
            p010z.d.g(O(b2Var), f2.e.b(companion2), androidx.compose.animation.f.m(h0VarB3, null, false, null, 14, null).c(androidx.compose.animation.f.n(h0VarB, 0.6f)), androidx.compose.animation.f.y(h0VarB3, null, false, null, 14, null).c(androidx.compose.animation.f.q(h0VarB2, 0.0f, 2, null)), null, v1.v.e(1193716082, true, new i(j6, b2Var, p0Var, lazyListStateC, intRange, calendarMonthH, qcVar, s0Var, d3Var), mVarA, 54), mVarA, 196656, 16);
            mVarA = mVarA;
            mVarA.i();
            mVarA.i();
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.t3
                public final Object invoke(Object obj, Object obj2) {
                    return r4.T(l6, j6, function1, function2, s0Var, intRange, i3Var, qcVar, d3Var, i6, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b2 N() {
        return q4.d(Boolean.FALSE, null, 2, null);
    }

    private static final String N0(boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, p008n1.m mVar, int i6) {
        if (p008n1.w.P()) {
            p008n1.w.Y(502032503, i6, -1, "androidx.compose.material3.dayContentDescription (DatePicker.kt:1972)");
        }
        StringBuilder sb = new StringBuilder();
        if (z5) {
            mVar.s(974450583);
            if (z7) {
                mVar.s(1416909399);
                a2.Companion companion = a2.INSTANCE;
                sb.append(j1.b2.b(a2.a(wa.m3c_date_range_picker_start_headline), mVar, 0));
                mVar.q();
            } else if (z8) {
                mVar.s(1416913397);
                a2.Companion companion2 = a2.INSTANCE;
                sb.append(j1.b2.b(a2.a(wa.m3c_date_range_picker_end_headline), mVar, 0));
                mVar.q();
            } else if (z9) {
                mVar.s(1416917332);
                a2.Companion companion3 = a2.INSTANCE;
                sb.append(j1.b2.b(a2.a(wa.m3c_date_range_picker_day_in_range), mVar, 0));
                mVar.q();
            } else {
                mVar.s(974832875);
                mVar.q();
            }
            mVar.q();
        } else {
            mVar.s(974838827);
            mVar.q();
        }
        if (z6) {
            mVar.s(1416920485);
            if (sb.length() > 0) {
                sb.append(", ");
            }
            a2.Companion companion4 = a2.INSTANCE;
            sb.append(j1.b2.b(a2.a(wa.m3c_date_picker_today_description), mVar, 0));
            mVar.q();
        } else {
            mVar.s(975029291);
            mVar.q();
        }
        String string = sb.length() == 0 ? null : sb.toString();
        if (p008n1.w.P()) {
            p008n1.w.X();
        }
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean O(b2<Boolean> b2Var) {
        return b2Var.getValue().booleanValue();
    }

    public static final float O0() {
        return f14184c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P(b2<Boolean> b2Var, boolean z5) {
        b2Var.setValue(Boolean.valueOf(z5));
    }

    @NotNull
    public static final s2 P0() {
        return f14185d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Q(p0 p0Var, LazyListState lazyListState) {
        kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new g(lazyListState, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    public static final float Q0() {
        return f14182a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit R(p0 p0Var, LazyListState lazyListState) {
        kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new h(lazyListState, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    public static final int R0(@NotNull IntRange intRange) {
        return ((intRange.getLast() - intRange.getFirst()) + 1) * 12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit S(b2 b2Var) {
        P(b2Var, !O(b2Var));
        return Unit.INSTANCE;
    }

    @NotNull
    public static final i5 S0(@Nullable Long l6, @Nullable Long l7, @Nullable IntRange intRange, int i6, @Nullable qc qcVar, @Nullable p008n1.m mVar, int i7, int i8) {
        if ((i8 & 1) != 0) {
            l6 = null;
        }
        final Long l8 = l6;
        final Long l9 = (i8 & 2) != 0 ? l8 : l7;
        if ((i8 & 4) != 0) {
            intRange = h3.f13031a.o();
        }
        final IntRange intRange2 = intRange;
        if ((i8 & 8) != 0) {
            i6 = b6.INSTANCE.b();
        }
        final int i9 = i6;
        if ((i8 & 16) != 0) {
            qcVar = h3.f13031a.m();
        }
        final qc qcVar2 = qcVar;
        if (p008n1.w.P()) {
            p008n1.w.Y(2065763010, i7, -1, "androidx.compose.material3.rememberDatePickerState (DatePicker.kt:373)");
        }
        final Locale localeA = z0.a(mVar, 0);
        Object[] objArr = new Object[0];
        z<l5, Object> zVarC = l5.INSTANCE.c(qcVar2, localeA);
        boolean z5 = true;
        boolean zP = ((((i7 & 14) ^ 6) > 4 && mVar.changed(l8)) || (i7 & 6) == 4) | ((((i7 & 112) ^ 48) > 32 && mVar.changed(l9)) || (i7 & 48) == 32) | mVar.P(intRange2) | ((((i7 & 7168) ^ 3072) > 2048 && mVar.w(i9)) || (i7 & 3072) == 2048);
        if ((((57344 & i7) ^ 24576) <= 16384 || !mVar.changed(qcVar2)) && (i7 & 24576) != 16384) {
            z5 = false;
        }
        boolean zP2 = zP | z5 | mVar.P(localeA);
        Object objN = mVar.N();
        if (zP2 || objN == p008n1.m.INSTANCE.a()) {
            Object obj = new Function0() { // from class: i1.v3
                public final Object invoke() {
                    return r4.T0(l8, l9, intRange2, i9, qcVar2, localeA);
                }
            };
            mVar.G(obj);
            objN = obj;
        }
        l5 l5Var = (l5) x1.h.i(objArr, zVarC, (Function0) objN, mVar, 0);
        l5Var.j(qcVar2);
        if (p008n1.w.P()) {
            p008n1.w.X();
        }
        return l5Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit T(Long l6, long j6, Function1 function1, Function1 function2, s0 s0Var, IntRange intRange, i3 i3Var, qc qcVar, d3 d3Var, int i6, p008n1.m mVar, int i7) throws NoWhenBranchMatchedException {
        M(l6, j6, function1, function2, s0Var, intRange, i3Var, qcVar, d3Var, mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l5 T0(Long l6, Long l7, IntRange intRange, int i6, qc qcVar, Locale locale) {
        return new l5(l6, l7, intRange, i6, qcVar, locale, null);
    }

    public static final void U(@NotNull final androidx.compose.ui.e eVar, @Nullable final Function2<? super p008n1.m, ? super Integer, Unit> function2, final long j6, final long j7, final float f6, @NotNull final Function2<? super p008n1.m, ? super Integer, Unit> function3, @Nullable p008n1.m mVar, final int i6) {
        int i7;
        p008n1.m mVarA = mVar.A(2020490761);
        if ((i6 & 6) == 0) {
            i7 = (mVarA.changed(eVar) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= mVarA.P(function2) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= mVarA.x(j6) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i7 |= mVarA.x(j7) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            i7 |= mVarA.u(f6) ? 16384 : 8192;
        }
        if ((196608 & i6) == 0) {
            i7 |= mVarA.P(function3) ? 131072 : 65536;
        }
        if (mVarA.e((74899 & i7) != 74898, i7 & 1)) {
            if (p008n1.w.P()) {
                p008n1.w.Y(2020490761, i7, -1, "androidx.compose.material3.DatePickerHeader (DatePicker.kt:1677)");
            }
            androidx.compose.ui.e eVarThen = i3.h(eVar, 0.0f, 1, null).then(function2 != null ? i3.b(androidx.compose.ui.e.INSTANCE, 0.0f, f6, 1, null) : androidx.compose.ui.e.INSTANCE);
            d0 d0VarA = c0.a(androidx.compose.foundation.layout.j.f3631a.h(), b2.e.INSTANCE.k(), mVarA, 6);
            int iA = p008n1.h.a(mVarA, 0);
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarThen);
            z2.g.Companion companion = z2.g.INSTANCE;
            Function0<z2.g> function0A = companion.a();
            if (mVarA.B() == null) {
                p008n1.h.d();
            }
            mVarA.k();
            if (mVarA.getInserting()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            p008n1.m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarA, companion.e());
            z4.b(mVarA2, i0VarF, companion.g());
            Function2<z2.g, Integer, Unit> function2B = companion.b();
            if (mVarA2.getInserting() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iA))) {
                mVarA2.G(Integer.valueOf(iA));
                mVarA2.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA2, eVarE, companion.f());
            g0 g0Var = g0.f3565a;
            if (function2 != null) {
                mVarA.s(396894187);
                z1.b(j6, hj.e(m1.o.f17936a.q(), mVarA, 6), v1.v.e(1344395458, true, new j(function2), mVarA, 54), mVarA, ((i7 >> 6) & 14) | 384);
                mVarA.q();
            } else {
                mVarA.s(397163267);
                mVarA.q();
            }
            p008n1.h0.c(r2.a().d(androidx.compose.ui.graphics.i0.m(j7)), function3, mVarA, x2.f19194i | ((i7 >> 12) & 112));
            mVarA.i();
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.l4
                public final Object invoke(Object obj, Object obj2) {
                    return r4.V(eVar, function2, j6, j7, f6, function3, i6, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @Nullable
    public static final Object U0(@NotNull final LazyListState lazyListState, @NotNull Function1<? super Long, Unit> function1, @NotNull s0 s0Var, @NotNull IntRange intRange, @NotNull Continuation<? super Unit> continuation) {
        Object objCollect = j4.p(new Function0() { // from class: i1.c4
            public final Object invoke() {
                return Integer.valueOf(r4.V0(lazyListState));
            }
        }).collect(new w(lazyListState, function1, s0Var, intRange), continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit V(androidx.compose.ui.e eVar, Function2 function2, long j6, long j7, float f6, Function2 function3, int i6, p008n1.m mVar, int i7) {
        U(eVar, function2, j6, j7, f6, function3, mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int V0(LazyListState lazyListState) {
        return lazyListState.getFirstVisibleItemIndex();
    }

    private static final void W(final String str, final androidx.compose.ui.e eVar, final boolean z5, final Function0<Unit> function0, final boolean z6, final boolean z7, final boolean z8, final boolean z9, final String str2, final d3 d3Var, p008n1.m mVar, final int i6) {
        int i7;
        boolean z10;
        boolean z11;
        boolean z12;
        d3 d3Var2;
        p008n1.m mVarA = mVar.A(-945355136);
        if ((i6 & 6) == 0) {
            i7 = (mVarA.changed(str) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= mVarA.changed(eVar) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= mVarA.t(z5) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i7 |= mVarA.P(function0) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            z10 = z6;
            i7 |= mVarA.t(z10) ? 16384 : 8192;
        } else {
            z10 = z6;
        }
        if ((196608 & i6) == 0) {
            z11 = z7;
            i7 |= mVarA.t(z11) ? 131072 : 65536;
        } else {
            z11 = z7;
        }
        if ((1572864 & i6) == 0) {
            i7 |= mVarA.t(z8) ? 1048576 : 524288;
        }
        if ((12582912 & i6) == 0) {
            z12 = z9;
            i7 |= mVarA.t(z12) ? 8388608 : 4194304;
        } else {
            z12 = z9;
        }
        if ((100663296 & i6) == 0) {
            i7 |= mVarA.changed(str2) ? 67108864 : 33554432;
        }
        if ((805306368 & i6) == 0) {
            d3Var2 = d3Var;
            i7 |= mVarA.changed(d3Var2) ? 536870912 : 268435456;
        } else {
            d3Var2 = d3Var;
        }
        if (mVarA.e((306783379 & i7) != 306783378, i7 & 1)) {
            if (p008n1.w.P()) {
                p008n1.w.Y(-945355136, i7, -1, "androidx.compose.material3.Day (DatePicker.kt:2003)");
            }
            boolean z13 = (234881024 & i7) == 67108864;
            Object objN = mVarA.N();
            if (z13 || objN == p008n1.m.INSTANCE.a()) {
                objN = new Function1() { // from class: i1.f4
                    public final Object invoke(Object obj) {
                        return r4.X(str2, (p002g3.g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            androidx.compose.ui.e eVarE = p002g3.u.e(eVar, true, (Function1) objN);
            m1.o oVar = m1.o.f17936a;
            int i8 = i7 >> 6;
            gf.d(z5, function0, eVarE, z7, vc.i(oVar.d(), mVarA, 6), d3Var2.d(z5, z11, z10, mVarA, (i8 & 14) | ((i7 >> 12) & 112) | (i8 & 896) | ((i7 >> 18) & 7168)).getValue().getValue(), 0L, 0.0f, 0.0f, (!z8 || z5) ? null : androidx.compose.foundation.u.a(oVar.j(), d3Var.getTodayDateBorderColor()), null, v1.v.e(1126347158, true, new k(str, d3Var, z8, z5, z12, z7), mVarA, 54), mVarA, i8 & 7294, 48, 1472);
            mVarA = mVarA;
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.h4
                public final Object invoke(Object obj, Object obj2) {
                    return r4.Y(str, eVar, z5, function0, z6, z7, z8, z9, str2, d3Var, i6, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit X(String str, p002g3.g0 g0Var) {
        p002g3.d0.x0(g0Var, new j3.e(str, null, 2, null));
        p002g3.d0.q0(g0Var, p002g3.j.INSTANCE.a());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Y(String str, androidx.compose.ui.e eVar, boolean z5, Function0 function0, boolean z6, boolean z7, boolean z8, boolean z9, String str2, d3 d3Var, int i6, p008n1.m mVar, int i7) {
        W(str, eVar, z5, function0, z6, z7, z8, z9, str2, d3Var, mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    public static final void Z(@NotNull final androidx.compose.ui.e eVar, final int i6, @NotNull final Function1<? super b6, Unit> function1, @NotNull final d3 d3Var, @Nullable p008n1.m mVar, final int i7) {
        int i8;
        p008n1.m mVarA = mVar.A(-1461252485);
        if ((i7 & 6) == 0) {
            i8 = (mVarA.changed(eVar) ? 4 : 2) | i7;
        } else {
            i8 = i7;
        }
        if ((i7 & 48) == 0) {
            i8 |= mVarA.w(i6) ? 32 : 16;
        }
        if ((i7 & 384) == 0) {
            i8 |= mVarA.P(function1) ? 256 : 128;
        }
        if ((i7 & 3072) == 0) {
            i8 |= mVarA.changed(d3Var) ? 2048 : 1024;
        }
        if (mVarA.e((i8 & 1171) != 1170, i8 & 1)) {
            if (p008n1.w.P()) {
                p008n1.w.Y(-1461252485, i8, -1, "androidx.compose.material3.DisplayModeToggleButton (DatePicker.kt:1406)");
            }
            p008n1.h0.c(r2.a().d(androidx.compose.ui.graphics.i0.m(d3Var.getHeadlineContentColor())), v1.v.e(-1734512197, true, new l(i6, function1, eVar), mVarA, 54), mVarA, x2.f19194i | 48);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.p4
                public final Object invoke(Object obj, Object obj2) {
                    return r4.a0(eVar, i6, function1, d3Var, i7, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit a0(androidx.compose.ui.e eVar, int i6, Function1 function1, d3 d3Var, int i7, p008n1.m mVar, int i8) {
        Z(eVar, i6, function1, d3Var, mVar, b3.a(i7 | 1));
        return Unit.INSTANCE;
    }

    private static final void b0(LazyListState lazyListState, final Long l6, final Function1<? super Long, Unit> function1, final Function1<? super Long, Unit> function2, final s0 s0Var, final IntRange intRange, final i3 i3Var, final qc qcVar, final d3 d3Var, p008n1.m mVar, final int i6) {
        int i7;
        Long l7;
        Function1<? super Long, Unit> function3;
        qc qcVar2;
        d3 d3Var2;
        Object nVar;
        final LazyListState lazyListState2 = lazyListState;
        p008n1.m mVarA = mVar.A(-1994757941);
        if ((i6 & 6) == 0) {
            i7 = (mVarA.changed(lazyListState2) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            l7 = l6;
            i7 |= mVarA.changed(l7) ? 32 : 16;
        } else {
            l7 = l6;
        }
        if ((i6 & 384) == 0) {
            function3 = function1;
            i7 |= mVarA.P(function3) ? 256 : 128;
        } else {
            function3 = function1;
        }
        if ((i6 & 3072) == 0) {
            i7 |= mVarA.P(function2) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            i7 |= mVarA.P(s0Var) ? 16384 : 8192;
        }
        if ((196608 & i6) == 0) {
            i7 |= mVarA.P(intRange) ? 131072 : 65536;
        }
        if ((1572864 & i6) == 0) {
            i7 |= (2097152 & i6) == 0 ? mVarA.changed(i3Var) : mVarA.P(i3Var) ? 1048576 : 524288;
        }
        if ((12582912 & i6) == 0) {
            qcVar2 = qcVar;
            i7 |= mVarA.changed(qcVar2) ? 8388608 : 4194304;
        } else {
            qcVar2 = qcVar;
        }
        if ((100663296 & i6) == 0) {
            d3Var2 = d3Var;
            i7 |= mVarA.changed(d3Var2) ? 67108864 : 33554432;
        } else {
            d3Var2 = d3Var;
        }
        if (mVarA.e((38347923 & i7) != 38347922, i7 & 1)) {
            if (p008n1.w.P()) {
                p008n1.w.Y(-1994757941, i7, -1, "androidx.compose.material3.HorizontalMonthsList (DatePicker.kt:1711)");
            }
            CalendarDate calendarDateJ = s0Var.j();
            boolean zChanged = mVarA.changed(intRange);
            Object objN = mVarA.N();
            if (zChanged || objN == p008n1.m.INSTANCE.a()) {
                objN = s0Var.g(intRange.getFirst(), 1);
                mVarA.G(objN);
            }
            int i8 = i7;
            jg.h(hj.e(m1.o.f17936a.f(), mVarA, 6), v1.v.e(1504086906, true, new m(lazyListState2, intRange, s0Var, (CalendarMonth) objN, function3, calendarDateJ, l7, i3Var, qcVar2, d3Var2), mVarA, 54), mVarA, 48);
            int i9 = i8 & 14;
            boolean zP = (i9 == 4) | ((i8 & 7168) == 2048) | mVarA.P(s0Var) | mVarA.P(intRange);
            Object objN2 = mVarA.N();
            if (zP || objN2 == p008n1.m.INSTANCE.a()) {
                lazyListState2 = lazyListState;
                nVar = new n(lazyListState2, function2, s0Var, intRange, null);
                mVarA.G(nVar);
            } else {
                nVar = objN2;
                lazyListState2 = lazyListState;
            }
            p008n1.Function0.g(lazyListState2, (Function2) nVar, mVarA, i9);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.z3
                public final Object invoke(Object obj, Object obj2) {
                    return r4.c0(lazyListState2, l6, function1, function2, s0Var, intRange, i3Var, qcVar, d3Var, i6, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c0(LazyListState lazyListState, Long l6, Function1 function1, Function1 function2, s0 s0Var, IntRange intRange, i3 i3Var, qc qcVar, d3 d3Var, int i6, p008n1.m mVar, int i7) {
        b0(lazyListState, l6, function1, function2, s0Var, intRange, i3Var, qcVar, d3Var, mVar, b3.a(i6 | 1));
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
    public static final void d0(final Function0<Unit> function0, final m2.d dVar, final String str, androidx.compose.ui.e eVar, boolean z5, p008n1.m mVar, final int i6, final int i7) {
        Function0<Unit> function1;
        int i8;
        m2.d dVar2;
        int i9;
        int i10;
        androidx.compose.ui.e eVar2;
        int i11;
        int i12;
        boolean z6;
        int i13;
        boolean z7;
        final androidx.compose.ui.e eVar3;
        final boolean z8;
        w3 w3VarC;
        androidx.compose.ui.e eVar4;
        boolean z9;
        p008n1.m mVarA = mVar.A(-368059805);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
            function1 = function0;
        } else if ((i6 & 6) == 0) {
            function1 = function0;
            i8 = (mVarA.P(function1) ? 4 : 2) | i6;
        } else {
            function1 = function0;
            i8 = i6;
        }
        if ((i7 & 2) == 0) {
            if ((i6 & 48) == 0) {
                dVar2 = dVar;
                i8 |= mVarA.changed(dVar2) ? 32 : 16;
            }
            if ((i7 & 4) != 0) {
                i8 |= 384;
            } else if ((i6 & 384) == 0) {
                if (mVarA.changed(str)) {
                    i9 = 256;
                } else {
                    i9 = 128;
                }
                i8 |= i9;
            }
            i10 = i7 & 8;
            if (i10 != 0) {
                if ((i6 & 3072) == 0) {
                    eVar2 = eVar;
                    if (mVarA.changed(eVar2)) {
                        i11 = 2048;
                    } else {
                        i11 = 1024;
                    }
                    i8 |= i11;
                }
                i12 = i7 & 16;
                if (i12 != 0) {
                    if ((i6 & 24576) == 0) {
                        z6 = z5;
                        if (mVarA.t(z6)) {
                            i13 = 16384;
                        } else {
                            i13 = 8192;
                        }
                        i8 |= i13;
                    }
                    if ((i8 & 9363) != 9362) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i8 & 1)) {
                        if (i10 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i12 != 0) {
                            z9 = true;
                        } else {
                            z9 = z6;
                        }
                        if (p008n1.w.P()) {
                            p008n1.w.Y(-368059805, i8, -1, "androidx.compose.material3.IconButtonWithTooltip (DatePicker.kt:2279)");
                        }
                        androidx.compose.ui.e eVar5 = eVar4;
                        boolean z10 = z9;
                        ri.j(ki.f13546a.e(ii.INSTANCE.a(), 0.0f, mVarA, 390, 2), v1.v.e(-456272562, true, new o(str), mVarA, 54), ri.v(false, false, null, mVarA, 0, 7), null, null, false, false, false, v1.v.e(-1124908186, true, new p(function1, eVar5, z10, dVar2, str), mVarA, 54), mVarA, 100663344, 248);
                        mVarA = mVarA;
                        if (p008n1.w.P()) {
                            p008n1.w.X();
                        }
                        eVar3 = eVar5;
                        z8 = z10;
                    } else {
                        mVarA.n();
                        eVar3 = eVar2;
                        z8 = z6;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.u3
                            public final Object invoke(Object obj, Object obj2) {
                                return r4.e0(function0, dVar, str, eVar3, z8, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 24576;
                z6 = z5;
                if ((i8 & 9363) != 9362) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i8 & 1)) {
                    if (i10 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i12 != 0) {
                        z9 = true;
                    } else {
                        z9 = z6;
                    }
                    if (p008n1.w.P()) {
                        p008n1.w.Y(-368059805, i8, -1, "androidx.compose.material3.IconButtonWithTooltip (DatePicker.kt:2279)");
                    }
                    androidx.compose.ui.e eVar6 = eVar4;
                    boolean z11 = z9;
                    ri.j(ki.f13546a.e(ii.INSTANCE.a(), 0.0f, mVarA, 390, 2), v1.v.e(-456272562, true, new o(str), mVarA, 54), ri.v(false, false, null, mVarA, 0, 7), null, null, false, false, false, v1.v.e(-1124908186, true, new p(function1, eVar6, z11, dVar2, str), mVarA, 54), mVarA, 100663344, 248);
                    mVarA = mVarA;
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    eVar3 = eVar6;
                    z8 = z11;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    z8 = z6;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.u3
                        public final Object invoke(Object obj, Object obj2) {
                            return r4.e0(function0, dVar, str, eVar3, z8, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 3072;
            eVar2 = eVar;
            i12 = i7 & 16;
            if (i12 != 0) {
                if ((i6 & 24576) == 0) {
                    z6 = z5;
                    if (mVarA.t(z6)) {
                        i13 = 16384;
                    } else {
                        i13 = 8192;
                    }
                    i8 |= i13;
                }
                if ((i8 & 9363) != 9362) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i8 & 1)) {
                    if (i10 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i12 != 0) {
                        z9 = true;
                    } else {
                        z9 = z6;
                    }
                    if (p008n1.w.P()) {
                        p008n1.w.Y(-368059805, i8, -1, "androidx.compose.material3.IconButtonWithTooltip (DatePicker.kt:2279)");
                    }
                    androidx.compose.ui.e eVar7 = eVar4;
                    boolean z12 = z9;
                    ri.j(ki.f13546a.e(ii.INSTANCE.a(), 0.0f, mVarA, 390, 2), v1.v.e(-456272562, true, new o(str), mVarA, 54), ri.v(false, false, null, mVarA, 0, 7), null, null, false, false, false, v1.v.e(-1124908186, true, new p(function1, eVar7, z12, dVar2, str), mVarA, 54), mVarA, 100663344, 248);
                    mVarA = mVarA;
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    eVar3 = eVar7;
                    z8 = z12;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    z8 = z6;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.u3
                        public final Object invoke(Object obj, Object obj2) {
                            return r4.e0(function0, dVar, str, eVar3, z8, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 24576;
            z6 = z5;
            if ((i8 & 9363) != 9362) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i8 & 1)) {
                if (i10 != 0) {
                    eVar4 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if (i12 != 0) {
                    z9 = true;
                } else {
                    z9 = z6;
                }
                if (p008n1.w.P()) {
                    p008n1.w.Y(-368059805, i8, -1, "androidx.compose.material3.IconButtonWithTooltip (DatePicker.kt:2279)");
                }
                androidx.compose.ui.e eVar8 = eVar4;
                boolean z13 = z9;
                ri.j(ki.f13546a.e(ii.INSTANCE.a(), 0.0f, mVarA, 390, 2), v1.v.e(-456272562, true, new o(str), mVarA, 54), ri.v(false, false, null, mVarA, 0, 7), null, null, false, false, false, v1.v.e(-1124908186, true, new p(function1, eVar8, z13, dVar2, str), mVarA, 54), mVarA, 100663344, 248);
                mVarA = mVarA;
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
                eVar3 = eVar8;
                z8 = z13;
            } else {
                mVarA.n();
                eVar3 = eVar2;
                z8 = z6;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.u3
                    public final Object invoke(Object obj, Object obj2) {
                        return r4.e0(function0, dVar, str, eVar3, z8, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 48;
        dVar2 = dVar;
        if ((i7 & 4) != 0) {
            i8 |= 384;
        } else if ((i6 & 384) == 0) {
            if (mVarA.changed(str)) {
                i9 = 256;
            } else {
                i9 = 128;
            }
            i8 |= i9;
        }
        i10 = i7 & 8;
        if (i10 != 0) {
            if ((i6 & 3072) == 0) {
                eVar2 = eVar;
                if (mVarA.changed(eVar2)) {
                    i11 = 2048;
                } else {
                    i11 = 1024;
                }
                i8 |= i11;
            }
            i12 = i7 & 16;
            if (i12 != 0) {
                if ((i6 & 24576) == 0) {
                    z6 = z5;
                    if (mVarA.t(z6)) {
                        i13 = 16384;
                    } else {
                        i13 = 8192;
                    }
                    i8 |= i13;
                }
                if ((i8 & 9363) != 9362) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i8 & 1)) {
                    if (i10 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i12 != 0) {
                        z9 = true;
                    } else {
                        z9 = z6;
                    }
                    if (p008n1.w.P()) {
                        p008n1.w.Y(-368059805, i8, -1, "androidx.compose.material3.IconButtonWithTooltip (DatePicker.kt:2279)");
                    }
                    androidx.compose.ui.e eVar9 = eVar4;
                    boolean z14 = z9;
                    ri.j(ki.f13546a.e(ii.INSTANCE.a(), 0.0f, mVarA, 390, 2), v1.v.e(-456272562, true, new o(str), mVarA, 54), ri.v(false, false, null, mVarA, 0, 7), null, null, false, false, false, v1.v.e(-1124908186, true, new p(function1, eVar9, z14, dVar2, str), mVarA, 54), mVarA, 100663344, 248);
                    mVarA = mVarA;
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    eVar3 = eVar9;
                    z8 = z14;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    z8 = z6;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.u3
                        public final Object invoke(Object obj, Object obj2) {
                            return r4.e0(function0, dVar, str, eVar3, z8, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 24576;
            z6 = z5;
            if ((i8 & 9363) != 9362) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i8 & 1)) {
                if (i10 != 0) {
                    eVar4 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if (i12 != 0) {
                    z9 = true;
                } else {
                    z9 = z6;
                }
                if (p008n1.w.P()) {
                    p008n1.w.Y(-368059805, i8, -1, "androidx.compose.material3.IconButtonWithTooltip (DatePicker.kt:2279)");
                }
                androidx.compose.ui.e eVar10 = eVar4;
                boolean z15 = z9;
                ri.j(ki.f13546a.e(ii.INSTANCE.a(), 0.0f, mVarA, 390, 2), v1.v.e(-456272562, true, new o(str), mVarA, 54), ri.v(false, false, null, mVarA, 0, 7), null, null, false, false, false, v1.v.e(-1124908186, true, new p(function1, eVar10, z15, dVar2, str), mVarA, 54), mVarA, 100663344, 248);
                mVarA = mVarA;
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
                eVar3 = eVar10;
                z8 = z15;
            } else {
                mVarA.n();
                eVar3 = eVar2;
                z8 = z6;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.u3
                    public final Object invoke(Object obj, Object obj2) {
                        return r4.e0(function0, dVar, str, eVar3, z8, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 3072;
        eVar2 = eVar;
        i12 = i7 & 16;
        if (i12 != 0) {
            if ((i6 & 24576) == 0) {
                z6 = z5;
                if (mVarA.t(z6)) {
                    i13 = 16384;
                } else {
                    i13 = 8192;
                }
                i8 |= i13;
            }
            if ((i8 & 9363) != 9362) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i8 & 1)) {
                if (i10 != 0) {
                    eVar4 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if (i12 != 0) {
                    z9 = true;
                } else {
                    z9 = z6;
                }
                if (p008n1.w.P()) {
                    p008n1.w.Y(-368059805, i8, -1, "androidx.compose.material3.IconButtonWithTooltip (DatePicker.kt:2279)");
                }
                androidx.compose.ui.e eVar11 = eVar4;
                boolean z16 = z9;
                ri.j(ki.f13546a.e(ii.INSTANCE.a(), 0.0f, mVarA, 390, 2), v1.v.e(-456272562, true, new o(str), mVarA, 54), ri.v(false, false, null, mVarA, 0, 7), null, null, false, false, false, v1.v.e(-1124908186, true, new p(function1, eVar11, z16, dVar2, str), mVarA, 54), mVarA, 100663344, 248);
                mVarA = mVarA;
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
                eVar3 = eVar11;
                z8 = z16;
            } else {
                mVarA.n();
                eVar3 = eVar2;
                z8 = z6;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.u3
                    public final Object invoke(Object obj, Object obj2) {
                        return r4.e0(function0, dVar, str, eVar3, z8, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 24576;
        z6 = z5;
        if ((i8 & 9363) != 9362) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (mVarA.e(z7, i8 & 1)) {
            if (i10 != 0) {
                eVar4 = androidx.compose.ui.e.INSTANCE;
            } else {
                eVar4 = eVar2;
            }
            if (i12 != 0) {
                z9 = true;
            } else {
                z9 = z6;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(-368059805, i8, -1, "androidx.compose.material3.IconButtonWithTooltip (DatePicker.kt:2279)");
            }
            androidx.compose.ui.e eVar12 = eVar4;
            boolean z17 = z9;
            ri.j(ki.f13546a.e(ii.INSTANCE.a(), 0.0f, mVarA, 390, 2), v1.v.e(-456272562, true, new o(str), mVarA, 54), ri.v(false, false, null, mVarA, 0, 7), null, null, false, false, false, v1.v.e(-1124908186, true, new p(function1, eVar12, z17, dVar2, str), mVarA, 54), mVarA, 100663344, 248);
            mVarA = mVarA;
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
            eVar3 = eVar12;
            z8 = z17;
        } else {
            mVarA.n();
            eVar3 = eVar2;
            z8 = z6;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.u3
                public final Object invoke(Object obj, Object obj2) {
                    return r4.e0(function0, dVar, str, eVar3, z8, i6, i7, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e0(Function0 function0, m2.d dVar, String str, androidx.compose.ui.e eVar, boolean z5, int i6, int i7, p008n1.m mVar, int i8) {
        d0(function0, dVar, str, eVar, z5, mVar, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    public static final void f0(@NotNull final CalendarMonth calendarMonth, @NotNull final Function1<? super Long, Unit> function1, final long j6, @Nullable final Long l6, @Nullable final Long l7, @Nullable final rc rcVar, @NotNull final i3 i3Var, @NotNull final qc qcVar, @NotNull final d3 d3Var, @NotNull final Locale locale, @Nullable p008n1.m mVar, final int i6) {
        CalendarMonth calendarMonth2;
        int i7;
        int i8;
        Locale locale2 = locale;
        p008n1.m mVarA = mVar.A(-333300603);
        if ((i6 & 6) == 0) {
            calendarMonth2 = calendarMonth;
            i7 = (mVarA.changed(calendarMonth2) ? 4 : 2) | i6;
        } else {
            calendarMonth2 = calendarMonth;
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= mVarA.P(function1) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= mVarA.x(j6) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i7 |= mVarA.changed(l6) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            i7 |= mVarA.changed(l7) ? 16384 : 8192;
        }
        if ((196608 & i6) == 0) {
            i7 |= mVarA.changed(rcVar) ? 131072 : 65536;
        }
        if ((1572864 & i6) == 0) {
            i7 |= (2097152 & i6) == 0 ? mVarA.changed(i3Var) : mVarA.P(i3Var) ? 1048576 : 524288;
        }
        int i9 = i7;
        int i10 = (12582912 & i6) == 0 ? i9 | (mVarA.changed(qcVar) ? 8388608 : 4194304) : i9;
        if ((i6 & 100663296) == 0) {
            i10 |= mVarA.changed(d3Var) ? 67108864 : 33554432;
        }
        if ((i6 & 805306368) == 0) {
            i10 |= mVarA.P(locale2) ? 536870912 : 268435456;
        }
        if (mVarA.e((i10 & 306783379) != 306783378, i10 & 1)) {
            if (p008n1.w.P()) {
                p008n1.w.Y(-333300603, i10, -1, "androidx.compose.material3.Month (DatePicker.kt:1844)");
            }
            mVarA.s(606771165);
            mVarA.q();
            androidx.compose.ui.e.Companion companion = androidx.compose.ui.e.INSTANCE;
            androidx.compose.ui.e eVarThen = i3.l(companion, x3.h.h(f14182a * 6)).then(companion);
            d0 d0VarA = c0.a(androidx.compose.foundation.layout.j.f3631a.i(), b2.e.INSTANCE.k(), mVarA, 6);
            int iA = p008n1.h.a(mVarA, 0);
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarThen);
            z2.g.Companion companion2 = z2.g.INSTANCE;
            Function0<z2.g> function0A = companion2.a();
            if (mVarA.B() == null) {
                p008n1.h.d();
            }
            mVarA.k();
            if (mVarA.getInserting()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            p008n1.m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarA, companion2.e());
            z4.b(mVarA2, i0VarF, companion2.g());
            Function2<z2.g, Integer, Unit> function2B = companion2.b();
            if (mVarA2.getInserting() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iA))) {
                mVarA2.G(Integer.valueOf(iA));
                mVarA2.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA2, eVarE, companion2.f());
            g0 g0Var = g0.f3565a;
            mVarA.s(-680088486);
            int i11 = 0;
            int i12 = 0;
            for (int i13 = 6; i11 < i13; i13 = 6) {
                androidx.compose.ui.e eVarH = i3.h(androidx.compose.ui.e.INSTANCE, 0.0f, 1, null);
                d0 d0VarB = c3.b(androidx.compose.foundation.layout.j.f3631a.i(), b2.e.INSTANCE.i(), mVarA, 54);
                int iA2 = p008n1.h.a(mVarA, 0);
                i0 i0VarF2 = mVarA.f();
                androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA, eVarH);
                z2.g.Companion companion3 = z2.g.INSTANCE;
                int i14 = i11;
                Function0<z2.g> function0A2 = companion3.a();
                if (mVarA.B() == null) {
                    p008n1.h.d();
                }
                mVarA.k();
                if (mVarA.getInserting()) {
                    mVarA.T(function0A2);
                } else {
                    mVarA.g();
                }
                p008n1.m mVarA3 = z4.a(mVarA);
                z4.b(mVarA3, d0VarB, companion3.e());
                z4.b(mVarA3, i0VarF2, companion3.g());
                Function2<z2.g, Integer, Unit> function2B2 = companion3.b();
                if (mVarA3.getInserting() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iA2))) {
                    mVarA3.G(Integer.valueOf(iA2));
                    mVarA3.c(Integer.valueOf(iA2), function2B2);
                }
                z4.b(mVarA3, eVarE2, companion3.f());
                g3 g3Var = g3.f3568a;
                mVarA.s(1542622325);
                int i15 = i12;
                for (int i16 = 0; i16 < 7; i16++) {
                    if (i15 < calendarMonth2.getDaysFromStartOfWeekToFirstOfMonth() || i15 >= calendarMonth2.getDaysFromStartOfWeekToFirstOfMonth() + calendarMonth2.getNumberOfDays()) {
                        i8 = i10;
                        mVarA.s(576825328);
                        androidx.compose.ui.e.Companion companion4 = androidx.compose.ui.e.INSTANCE;
                        m1.o oVar = m1.o.f17936a;
                        l3.a(i3.t(i3.v(companion4, oVar.e(), oVar.c(), 0.0f, 0.0f, 12, null), ((x3.h) mVarA.l(w7.e())).getValue(), ((x3.h) mVarA.l(w7.e())).getValue()), mVarA, 0);
                        mVarA.q();
                    } else {
                        mVarA.s(577914947);
                        int daysFromStartOfWeekToFirstOfMonth = i15 - calendarMonth2.getDaysFromStartOfWeekToFirstOfMonth();
                        final long startUtcTimeMillis = calendarMonth2.getStartUtcTimeMillis() + (((long) daysFromStartOfWeekToFirstOfMonth) * 86400000);
                        boolean z5 = startUtcTimeMillis == j6;
                        boolean z6 = l6 != null && startUtcTimeMillis == l6.longValue();
                        boolean z7 = l7 != null && startUtcTimeMillis == l7.longValue();
                        mVarA.s(578890300);
                        mVarA.q();
                        i8 = i10;
                        boolean z8 = z7;
                        boolean z9 = z5;
                        p008n1.m mVar2 = mVarA;
                        String strN0 = N0(false, z9, z6, z8, false, mVar2, 0);
                        boolean z10 = z6;
                        String strC = i3Var.c(Long.valueOf(startUtcTimeMillis), locale2, true);
                        if (strC == null) {
                            strC = "";
                        }
                        int i17 = daysFromStartOfWeekToFirstOfMonth + 1;
                        mVarA = mVar2;
                        String str = strC;
                        String strC2 = a1.c(i17, 0, 0, false, locale, 7, null);
                        androidx.compose.ui.e.Companion companion5 = androidx.compose.ui.e.INSTANCE;
                        boolean z11 = z10 || z8;
                        boolean zX = ((i8 & 112) == 32) | mVarA.x(startUtcTimeMillis);
                        Object objN = mVarA.N();
                        if (zX || objN == p008n1.m.INSTANCE.a()) {
                            objN = new Function0() { // from class: i1.d4
                                public final Object invoke() {
                                    return r4.g0(function1, startUtcTimeMillis);
                                }
                            };
                            mVarA.G(objN);
                        }
                        Function0 function0 = (Function0) objN;
                        boolean zX2 = mVarA.x(startUtcTimeMillis) | ((29360128 & i8) == 8388608);
                        Object objN2 = mVarA.N();
                        if (zX2 || objN2 == p008n1.m.INSTANCE.a()) {
                            objN2 = Boolean.valueOf(qcVar.b(calendarMonth.getYear()) && qcVar.a(startUtcTimeMillis));
                            mVarA.G(objN2);
                        }
                        boolean zBooleanValue = ((Boolean) objN2).booleanValue();
                        if (strN0 != null) {
                            str = strN0 + ", " + str;
                        }
                        W(strC2, companion5, z11, function0, z10, zBooleanValue, z9, false, str, d3Var, mVarA, ((i8 << 3) & 1879048192) | 48);
                        mVarA.q();
                    }
                    calendarMonth2 = calendarMonth;
                    locale2 = locale;
                    i10 = i8;
                    i15++;
                }
                mVarA.q();
                mVarA.i();
                calendarMonth2 = calendarMonth;
                locale2 = locale;
                i11 = i14 + 1;
                i12 = i15;
            }
            mVarA.q();
            mVarA.i();
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2(function1, j6, l6, l7, rcVar, i3Var, qcVar, d3Var, locale, i6) { // from class: i1.e4

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ Function1 f12637b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ long f12638c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ Long f12639d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ Long f12640e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ i3 f12641f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ qc f12642g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ d3 f12643h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                public final /* synthetic */ Locale f12644i;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ int f12645j;

                {
                    this.f12641f = i3Var;
                    this.f12642g = qcVar;
                    this.f12643h = d3Var;
                    this.f12644i = locale;
                    this.f12645j = i6;
                }

                public final Object invoke(Object obj, Object obj2) {
                    return r4.h0(this.f12636a, this.f12637b, this.f12638c, this.f12639d, this.f12640e, null, this.f12641f, this.f12642g, this.f12643h, this.f12644i, this.f12645j, (m) obj, ((Integer) obj2).intValue());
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
    public static final Unit h0(CalendarMonth calendarMonth, Function1 function1, long j6, Long l6, Long l7, rc rcVar, i3 i3Var, qc qcVar, d3 d3Var, Locale locale, int i6, p008n1.m mVar, int i7) {
        f0(calendarMonth, function1, j6, l6, l7, rcVar, i3Var, qcVar, d3Var, locale, mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    private static final void i0(final androidx.compose.ui.e eVar, final boolean z5, final boolean z6, final boolean z7, final String str, final Function0<Unit> function0, final Function0<Unit> function1, final Function0<Unit> function2, final d3 d3Var, p008n1.m mVar, final int i6) {
        int i7;
        Function0<Unit> function3;
        p008n1.m mVarA = mVar.A(-773929258);
        if ((i6 & 6) == 0) {
            i7 = (mVarA.changed(eVar) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= mVarA.t(z5) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= mVarA.t(z6) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i7 |= mVarA.t(z7) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            i7 |= mVarA.changed(str) ? 16384 : 8192;
        }
        if ((196608 & i6) == 0) {
            i7 |= mVarA.P(function0) ? 131072 : 65536;
        }
        if ((1572864 & i6) == 0) {
            i7 |= mVarA.P(function1) ? 1048576 : 524288;
        }
        if ((12582912 & i6) == 0) {
            function3 = function2;
            i7 |= mVarA.P(function3) ? 8388608 : 4194304;
        } else {
            function3 = function2;
        }
        if ((100663296 & i6) == 0) {
            i7 |= mVarA.changed(d3Var) ? 67108864 : 33554432;
        }
        if (mVarA.e((38347923 & i7) != 38347922, i7 & 1)) {
            if (p008n1.w.P()) {
                p008n1.w.Y(-773929258, i7, -1, "androidx.compose.material3.MonthsNavigation (DatePicker.kt:2191)");
            }
            androidx.compose.ui.e eVarL = i3.l(i3.h(eVar, 0.0f, 1, null), f14183b);
            int i8 = i7;
            d0 d0VarB = c3.b(z7 ? androidx.compose.foundation.layout.j.f3631a.j() : androidx.compose.foundation.layout.j.f3631a.h(), b2.e.INSTANCE.i(), mVarA, 48);
            int iA = p008n1.h.a(mVarA, 0);
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarL);
            z2.g.Companion companion = z2.g.INSTANCE;
            Function0<z2.g> function0A = companion.a();
            if (mVarA.B() == null) {
                p008n1.h.d();
            }
            mVarA.k();
            if (mVarA.getInserting()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            p008n1.m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarB, companion.e());
            z4.b(mVarA2, i0VarF, companion.g());
            Function2<z2.g, Integer, Unit> function2B = companion.b();
            if (mVarA2.getInserting() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iA))) {
                mVarA2.G(Integer.valueOf(iA));
                mVarA2.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA2, eVarE, companion.f());
            g3 g3Var = g3.f3568a;
            B0(function3, z7, null, v1.v.e(619076006, true, new q(str, d3Var), mVarA, 54), mVarA, ((i8 >> 21) & 14) | 3072 | ((i8 >> 6) & 112), 4);
            if (z7) {
                mVarA.s(282432080);
                mVarA.q();
            } else {
                mVarA.s(281624840);
                p008n1.h0.c(r2.a().d(androidx.compose.ui.graphics.i0.m(d3Var.getNavigationContentColor())), v1.v.e(-128317193, true, new r(function1, z6, function0, z5), mVarA, 54), mVarA, 48 | x2.f19194i);
                mVarA.q();
            }
            mVarA.i();
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.y3
                public final Object invoke(Object obj, Object obj2) {
                    return r4.j0(eVar, z5, z6, z7, str, function0, function1, function2, d3Var, i6, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j0(androidx.compose.ui.e eVar, boolean z5, boolean z6, boolean z7, String str, Function0 function0, Function0 function1, Function0 function2, d3 d3Var, int i6, p008n1.m mVar, int i7) {
        i0(eVar, z5, z6, z7, str, function0, function1, function2, d3Var, mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k0(final Long l6, final long j6, final int i6, final Function1<? super Long, Unit> function1, final Function1<? super Long, Unit> function2, final s0 s0Var, final IntRange intRange, final i3 i3Var, final qc qcVar, final d3 d3Var, final androidx.compose.ui.focus.k kVar, p008n1.m mVar, final int i7, final int i8) {
        int i9;
        s0 s0Var2;
        IntRange intRange2;
        qc qcVar2;
        int i10;
        p008n1.m mVar2;
        p008n1.m mVarA = mVar.A(-2053685029);
        if ((i7 & 6) == 0) {
            i9 = (mVarA.changed(l6) ? 4 : 2) | i7;
        } else {
            i9 = i7;
        }
        if ((i7 & 48) == 0) {
            i9 |= mVarA.x(j6) ? 32 : 16;
        }
        if ((i7 & 384) == 0) {
            i9 |= mVarA.w(i6) ? 256 : 128;
        }
        if ((i7 & 3072) == 0) {
            i9 |= mVarA.P(function1) ? 2048 : 1024;
        }
        if ((i7 & 24576) == 0) {
            i9 |= mVarA.P(function2) ? 16384 : 8192;
        }
        if ((196608 & i7) == 0) {
            s0Var2 = s0Var;
            i9 |= mVarA.P(s0Var2) ? 131072 : 65536;
        } else {
            s0Var2 = s0Var;
        }
        if ((1572864 & i7) == 0) {
            intRange2 = intRange;
            i9 |= mVarA.P(intRange2) ? 1048576 : 524288;
        } else {
            intRange2 = intRange;
        }
        if ((12582912 & i7) == 0) {
            i9 |= (16777216 & i7) == 0 ? mVarA.changed(i3Var) : mVarA.P(i3Var) ? 8388608 : 4194304;
        }
        if ((100663296 & i7) == 0) {
            qcVar2 = qcVar;
            i9 |= mVarA.changed(qcVar2) ? 67108864 : 33554432;
        } else {
            qcVar2 = qcVar;
        }
        if ((i7 & 805306368) == 0) {
            i9 |= mVarA.changed(d3Var) ? 536870912 : 268435456;
        }
        if ((i8 & 6) == 0) {
            i10 = i8 | (mVarA.changed(kVar) ? 4 : 2);
        } else {
            i10 = i8;
        }
        if (mVarA.e(((i9 & 306783379) == 306783378 && (i10 & 3) == 2) ? false : true, i9 & 1)) {
            if (p008n1.w.P()) {
                p008n1.w.Y(-2053685029, i9, i10, "androidx.compose.material3.SwitchableDateEntryContent (DatePicker.kt:1443)");
            }
            final int i11 = -((x3.d) mVarA.l(g1.f())).r1(x3.h.h(48));
            final h0 h0VarB = s9.b(b0.DefaultEffects, mVarA, 6);
            final h0 h0VarB2 = s9.b(b0.FastEffects, mVarA, 6);
            int i12 = i9;
            b0 b0Var = b0.DefaultSpatial;
            final h0 h0VarB3 = s9.b(b0Var, mVarA, 6);
            final h0 h0VarB4 = s9.b(b0Var, mVarA, 6);
            b6 b6VarC = b6.c(i6);
            androidx.compose.ui.e.Companion companion = androidx.compose.ui.e.INSTANCE;
            Object objN = mVarA.N();
            p008n1.m.Companion companion2 = p008n1.m.INSTANCE;
            if (objN == companion2.a()) {
                objN = new Function1() { // from class: i1.m4
                    public final Object invoke(Object obj) {
                        return r4.l0((p002g3.g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            androidx.compose.ui.e eVarF = p002g3.u.f(companion, false, (Function1) objN, 1, null);
            boolean zP = mVarA.P(h0VarB3) | mVarA.P(h0VarB) | mVarA.P(h0VarB2) | mVarA.w(i11) | mVarA.P(h0VarB4);
            Object objN2 = mVarA.N();
            if (zP || objN2 == companion2.a()) {
                objN2 = new Function1() { // from class: i1.n4
                    public final Object invoke(Object obj) {
                        return r4.m0(h0VarB3, h0VarB, h0VarB2, i11, h0VarB4, (d) obj);
                    }
                };
                mVarA.G(objN2);
            }
            mVar2 = mVarA;
            androidx.compose.animation.a.b(b6VarC, eVarF, (Function1) objN2, null, "DatePickerDisplayModeAnimation", null, v1.v.e(1838500091, true, new s(l6, j6, function1, function2, s0Var2, intRange2, i3Var, qcVar2, d3Var, kVar), mVarA, 54), mVar2, ((i12 >> 6) & 14) | 1597440, 40);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.o4
                public final Object invoke(Object obj, Object obj2) {
                    return r4.s0(l6, j6, i6, function1, function2, s0Var, intRange, i3Var, qcVar, d3Var, kVar, i7, i8, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l0(p002g3.g0 g0Var) {
        p002g3.d0.d0(g0Var, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final p010z.i m0(h0 h0Var, h0 h0Var2, h0 h0Var3, final int i6, final h0 h0Var4, androidx.compose.animation.d dVar) {
        return dVar.a(b6.f(((b6) dVar.c()).getValue(), b6.INSTANCE.a()) ? androidx.compose.animation.a.f(androidx.compose.animation.f.C(h0Var, new Function1() { // from class: i1.q4
            public final Object invoke(Object obj) {
                return Integer.valueOf(r4.n0(((Integer) obj).intValue()));
            }
        }).c(androidx.compose.animation.f.o(h0Var2, 0.0f, 2, null)), androidx.compose.animation.f.q(h0Var3, 0.0f, 2, null).c(androidx.compose.animation.f.H(h0Var, new Function1() { // from class: i1.l3
            public final Object invoke(Object obj) {
                return Integer.valueOf(r4.o0(i6, ((Integer) obj).intValue()));
            }
        }))) : androidx.compose.animation.a.f(androidx.compose.animation.f.C(h0Var, new Function1() { // from class: i1.m3
            public final Object invoke(Object obj) {
                return Integer.valueOf(r4.p0(i6, ((Integer) obj).intValue()));
            }
        }).c(androidx.compose.animation.f.o(h0Var2, 0.0f, 2, null)), androidx.compose.animation.f.H(h0Var, new Function1() { // from class: i1.n3
            public final Object invoke(Object obj) {
                return Integer.valueOf(r4.q0(((Integer) obj).intValue()));
            }
        }).c(androidx.compose.animation.f.q(h0Var3, 0.0f, 2, null))), androidx.compose.animation.a.c(true, new Function2() { // from class: i1.o3
            public final Object invoke(Object obj, Object obj2) {
                return r4.r0(h0Var4, (r) obj, (r) obj2);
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
    public static final h0 r0(h0 h0Var, x3.r rVar, x3.r rVar2) {
        return h0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s0(Long l6, long j6, int i6, Function1 function1, Function1 function2, s0 s0Var, IntRange intRange, i3 i3Var, qc qcVar, d3 d3Var, androidx.compose.ui.focus.k kVar, int i7, int i8, p008n1.m mVar, int i9) {
        k0(l6, j6, i6, function1, function2, s0Var, intRange, i3Var, qcVar, d3Var, kVar, mVar, b3.a(i7 | 1), b3.a(i8));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v8 */
    public static final void t0(@NotNull final d3 d3Var, @NotNull final s0 s0Var, @Nullable p008n1.m mVar, final int i6) throws NoWhenBranchMatchedException {
        p008n1.m mVar2;
        p008n1.m mVarA = mVar.A(-1849465391);
        int i7 = (i6 & 6) == 0 ? (mVarA.changed(d3Var) ? 4 : 2) | i6 : i6;
        if ((i6 & 48) == 0) {
            i7 |= mVarA.P(s0Var) ? 32 : 16;
        }
        ?? r8 = 0;
        if (mVarA.e((i7 & 19) != 18, i7 & 1)) {
            if (p008n1.w.P()) {
                p008n1.w.Y(-1849465391, i7, -1, "androidx.compose.material3.WeekDays (DatePicker.kt:1782)");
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
            TextStyle textStyleE = hj.e(m1.o.f17936a.C(), mVarA, 6);
            androidx.compose.ui.e eVarH = i3.h(i3.b(androidx.compose.ui.e.INSTANCE, 0.0f, f14182a, 1, null), 0.0f, 1, null);
            d0 d0VarB = c3.b(androidx.compose.foundation.layout.j.f3631a.i(), b2.e.INSTANCE.i(), mVarA, 54);
            int iA = p008n1.h.a(mVarA, 0);
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarH);
            z2.g.Companion companion = z2.g.INSTANCE;
            Function0<z2.g> function0A = companion.a();
            if (mVarA.B() == null) {
                p008n1.h.d();
            }
            mVarA.k();
            if (mVarA.getInserting()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            p008n1.m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarB, companion.e());
            z4.b(mVarA2, i0VarF, companion.g());
            Function2<z2.g, Integer, Unit> function2B = companion.b();
            if (mVarA2.getInserting() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iA))) {
                mVarA2.G(Integer.valueOf(iA));
                mVarA2.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA2, eVarE, companion.f());
            g3 g3Var = g3.f3568a;
            mVarA.s(24563235);
            int size2 = arrayList.size();
            int i11 = 0;
            while (i11 < size2) {
                final Pair pair = (Pair) arrayList.get(i11);
                androidx.compose.ui.e.Companion companion2 = androidx.compose.ui.e.INSTANCE;
                boolean zChanged = mVarA.changed(pair);
                Object objN = mVarA.N();
                if (zChanged || objN == p008n1.m.INSTANCE.a()) {
                    objN = new Function1() { // from class: i1.w3
                        public final Object invoke(Object obj) {
                            return r4.u0(pair, (p002g3.g0) obj);
                        }
                    };
                    mVarA.G(objN);
                }
                androidx.compose.ui.e eVarC = p002g3.u.c(companion2, (Function1) objN);
                m1.o oVar = m1.o.f17936a;
                androidx.compose.ui.e eVarT = i3.t(i3.v(eVarC, oVar.e(), oVar.c(), 0.0f, 0.0f, 12, null), ((x3.h) mVarA.l(w7.e())).getValue(), ((x3.h) mVarA.l(w7.e())).getValue());
                d0 d0VarI = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.e(), r8);
                int iA2 = p008n1.h.a(mVarA, r8);
                i0 i0VarF2 = mVarA.f();
                androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA, eVarT);
                z2.g.Companion companion3 = z2.g.INSTANCE;
                Function0<z2.g> function0A2 = companion3.a();
                if (mVarA.B() == null) {
                    p008n1.h.d();
                }
                mVarA.k();
                if (mVarA.getInserting()) {
                    mVarA.T(function0A2);
                } else {
                    mVarA.g();
                }
                p008n1.m mVarA3 = z4.a(mVarA);
                z4.b(mVarA3, d0VarI, companion3.e());
                z4.b(mVarA3, i0VarF2, companion3.g());
                Function2<z2.g, Integer, Unit> function2B2 = companion3.b();
                if (mVarA3.getInserting() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iA2))) {
                    mVarA3.G(Integer.valueOf(iA2));
                    mVarA3.c(Integer.valueOf(iA2), function2B2);
                }
                z4.b(mVarA3, eVarE2, companion3.f());
                androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3814a;
                p008n1.m mVar3 = mVarA;
                jg.j((String) pair.getSecond(), i3.C(companion2, null, false, 3, null), d3Var.getWeekdayContentColor(), null, 0L, null, null, null, 0L, null, u3.j.h(u3.j.INSTANCE.a()), 0L, 0, false, 0, 0, null, textStyleE, mVar3, 48, 0, 130040);
                mVar3.i();
                i11++;
                mVarA = mVar3;
                arrayList = arrayList;
                r8 = 0;
            }
            mVar2 = mVarA;
            mVar2.q();
            mVar2.i();
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.x3
                public final Object invoke(Object obj, Object obj2) {
                    return r4.v0(d3Var, s0Var, i6, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u0(Pair pair, p002g3.g0 g0Var) {
        p002g3.d0.f0(g0Var, (String) pair.getFirst());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit v0(d3 d3Var, s0 s0Var, int i6, p008n1.m mVar, int i7) throws NoWhenBranchMatchedException {
        t0(d3Var, s0Var, mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w0(final String str, final androidx.compose.ui.e eVar, final boolean z5, final boolean z6, final Function0<Unit> function0, final boolean z7, final String str2, final d3 d3Var, p008n1.m mVar, final int i6) {
        String str3;
        int i7;
        p008n1.m mVar2;
        p008n1.m mVarA = mVar.A(-1153850597);
        if ((i6 & 6) == 0) {
            str3 = str;
            i7 = (mVarA.changed(str3) ? 4 : 2) | i6;
        } else {
            str3 = str;
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= mVarA.changed(eVar) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= mVarA.t(z5) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i7 |= mVarA.t(z6) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            i7 |= mVarA.P(function0) ? 16384 : 8192;
        }
        if ((196608 & i6) == 0) {
            i7 |= mVarA.t(z7) ? 131072 : 65536;
        }
        if ((1572864 & i6) == 0) {
            i7 |= mVarA.changed(str2) ? 1048576 : 524288;
        }
        if ((12582912 & i6) == 0) {
            i7 |= mVarA.changed(d3Var) ? 8388608 : 4194304;
        }
        if (mVarA.e((4793491 & i7) != 4793490, i7 & 1)) {
            if (p008n1.w.P()) {
                p008n1.w.Y(-1153850597, i7, -1, "androidx.compose.material3.Year (DatePicker.kt:2128)");
            }
            boolean z8 = ((i7 & 7168) == 2048) | ((i7 & 896) == 256);
            Object objN = mVarA.N();
            if (z8 || objN == p008n1.m.INSTANCE.a()) {
                objN = (!z6 || z5) ? null : androidx.compose.foundation.u.a(m1.o.f17936a.j(), d3Var.getTodayDateBorderColor());
                mVarA.G(objN);
            }
            BorderStroke borderStroke = (BorderStroke) objN;
            boolean z9 = (3670016 & i7) == 1048576;
            Object objN2 = mVarA.N();
            if (z9 || objN2 == p008n1.m.INSTANCE.a()) {
                objN2 = new Function1() { // from class: i1.i4
                    public final Object invoke(Object obj) {
                        return r4.x0(str2, (p002g3.g0) obj);
                    }
                };
                mVarA.G(objN2);
            }
            int i8 = i7 >> 6;
            int i9 = i8 & 14;
            mVar2 = mVarA;
            gf.d(z5, function0, p002g3.u.e(eVar, true, (Function1) objN2), z7, vc.i(m1.o.f17936a.z(), mVarA, 6), d3Var.o(z5, z7, mVarA, i9 | ((i7 >> 12) & 112) | ((i7 >> 15) & 896)).getValue().getValue(), 0L, 0.0f, 0.0f, borderStroke, null, v1.v.e(-564400443, true, new t(str3, d3Var, z6, z5, z7), mVarA, 54), mVar2, i9 | ((i7 >> 9) & 112) | (i8 & 7168), 48, 1472);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.j4
                public final Object invoke(Object obj, Object obj2) {
                    return r4.y0(str, eVar, z5, z6, function0, z7, str2, d3Var, i6, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x0(String str, p002g3.g0 g0Var) {
        p002g3.d0.x0(g0Var, new j3.e(str, null, 2, null));
        p002g3.d0.q0(g0Var, p002g3.j.INSTANCE.a());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y0(String str, androidx.compose.ui.e eVar, boolean z5, boolean z6, Function0 function0, boolean z7, String str2, d3 d3Var, int i6, p008n1.m mVar, int i7) {
        w0(str, eVar, z5, z6, function0, z7, str2, d3Var, mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z0(final androidx.compose.ui.e eVar, final long j6, final Function1<? super Integer, Unit> function1, final qc qcVar, final s0 s0Var, final IntRange intRange, final d3 d3Var, p008n1.m mVar, final int i6) {
        int i7;
        p008n1.m mVarA = mVar.A(-1286899812);
        if ((i6 & 6) == 0) {
            i7 = (mVarA.changed(eVar) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= mVarA.x(j6) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= mVarA.P(function1) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i7 |= mVarA.changed(qcVar) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            i7 |= mVarA.P(s0Var) ? 16384 : 8192;
        }
        if ((196608 & i6) == 0) {
            i7 |= mVarA.P(intRange) ? 131072 : 65536;
        }
        if ((1572864 & i6) == 0) {
            i7 |= mVarA.changed(d3Var) ? 1048576 : 524288;
        }
        if (mVarA.e((599187 & i7) != 599186, i7 & 1)) {
            if (p008n1.w.P()) {
                p008n1.w.Y(-1286899812, i7, -1, "androidx.compose.material3.YearPicker (DatePicker.kt:2068)");
            }
            jg.h(hj.e(m1.o.f17936a.w(), mVarA, 6), v1.v.e(1301915789, true, new u(s0Var, j6, intRange, eVar, d3Var, function1, qcVar), mVarA, 54), mVarA, 48);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.b4
                public final Object invoke(Object obj, Object obj2) {
                    return r4.A0(eVar, j6, function1, qcVar, s0Var, intRange, d3Var, i6, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
