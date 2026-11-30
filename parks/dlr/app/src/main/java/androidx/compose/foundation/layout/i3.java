package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0006\u0010\u0004\u001a\u001b\u0010\b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\b\u0010\u0004\u001a#\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u001b\u0010\f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\f\u0010\r\u001a'\u0010\u0010\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u000e\u001a\u00020\u00012\b\b\u0002\u0010\u000f\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0010\u0010\n\u001a'\u0010\u0011\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u000e\u001a\u00020\u00012\b\b\u0002\u0010\u000f\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0011\u0010\n\u001a;\u0010\u0016\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0012\u001a\u00020\u00012\b\b\u0002\u0010\u0013\u001a\u00020\u00012\b\b\u0002\u0010\u0014\u001a\u00020\u00012\b\b\u0002\u0010\u0015\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001b\u0010\u0018\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0018\u0010\u0004\u001a\u001b\u0010\u0019\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0019\u0010\u0004\u001a\u001b\u0010\u001a\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u001a\u0010\u0004\u001a#\u0010\u001b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u001b\u0010\n\u001a;\u0010\u001c\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0012\u001a\u00020\u00012\b\b\u0002\u0010\u0013\u001a\u00020\u00012\b\b\u0002\u0010\u0014\u001a\u00020\u00012\b\b\u0002\u0010\u0015\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u001c\u0010\u0017\u001a\u001d\u0010\u001f\u001a\u00020\u0000*\u00020\u00002\b\b\u0003\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b\u001f\u0010\u0004\u001a\u001d\u0010 \u001a\u00020\u0000*\u00020\u00002\b\b\u0003\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b \u0010\u0004\u001a\u001d\u0010!\u001a\u00020\u0000*\u00020\u00002\b\b\u0003\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b!\u0010\u0004\u001a'\u0010&\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010#\u001a\u00020\"2\b\b\u0002\u0010%\u001a\u00020$H\u0007¢\u0006\u0004\b&\u0010'\u001a'\u0010)\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010#\u001a\u00020(2\b\b\u0002\u0010%\u001a\u00020$H\u0007¢\u0006\u0004\b)\u0010*\u001a'\u0010,\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010#\u001a\u00020+2\b\b\u0002\u0010%\u001a\u00020$H\u0007¢\u0006\u0004\b,\u0010-\u001a'\u0010.\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0012\u001a\u00020\u00012\b\b\u0002\u0010\u0013\u001a\u00020\u0001H\u0007¢\u0006\u0004\b.\u0010\n\"\u0014\u00101\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u00100\"\u0014\u00103\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00100\"\u0014\u00104\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u00100\"\u0014\u00108\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107\"\u0014\u00109\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u00107\"\u0014\u0010;\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00107\"\u0014\u0010<\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u00107\"\u0014\u0010>\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u00107\"\u0014\u0010?\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u00107¨\u0006@"}, d2 = {"Landroidx/compose/ui/e;", "Lx3/h;", "width", "w", "(Landroidx/compose/ui/e;F)Landroidx/compose/ui/e;", "height", "i", "size", "r", "t", "(Landroidx/compose/ui/e;FF)Landroidx/compose/ui/e;", "Lx3/k;", "s", "(Landroidx/compose/ui/e;J)Landroidx/compose/ui/e;", "min", "max", "x", "j", "minWidth", "minHeight", "maxWidth", "maxHeight", "u", "(Landroidx/compose/ui/e;FFFF)Landroidx/compose/ui/e;", "q", "l", "m", "n", "o", "", "fraction", "g", "c", "e", "Lb2/e$b;", "align", "", "unbounded", "D", "(Landroidx/compose/ui/e;Lb2/e$b;Z)Landroidx/compose/ui/e;", "Lb2/e$c;", "z", "(Landroidx/compose/ui/e;Lb2/e$c;Z)Landroidx/compose/ui/e;", "Lb2/e;", "B", "(Landroidx/compose/ui/e;Lb2/e;Z)Landroidx/compose/ui/e;", "a", "Landroidx/compose/foundation/layout/FillElement;", "Landroidx/compose/foundation/layout/FillElement;", "FillWholeMaxWidth", "b", "FillWholeMaxHeight", "FillWholeMaxSize", "Landroidx/compose/foundation/layout/WrapContentElement;", "d", "Landroidx/compose/foundation/layout/WrapContentElement;", "WrapContentWidthCenter", "WrapContentWidthStart", "f", "WrapContentHeightCenter", "WrapContentHeightTop", "h", "WrapContentSizeCenter", "WrapContentSizeTopStart", "foundation-layout"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSize.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n*L\n1#1,1134:1\n110#2:1135\n110#2:1136\n110#2:1137\n110#2:1138\n110#2:1139\n110#2:1140\n110#2:1141\n110#2:1142\n110#2:1143\n110#2:1144\n110#2:1145\n110#2:1146\n110#2:1147\n110#2:1148\n*S KotlinDebug\n*F\n+ 1 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n*L\n68#1:1135\n95#1:1136\n124#1:1137\n154#1:1138\n189#1:1139\n211#1:1140\n240#1:1141\n272#1:1142\n302#1:1143\n334#1:1144\n362#1:1145\n397#1:1146\n420#1:1147\n451#1:1148\n*E\n"})
public final class i3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final FillElement f3606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static final FillElement f3607b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private static final FillElement f3608c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private static final WrapContentElement f3609d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private static final WrapContentElement f3610e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private static final WrapContentElement f3611f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private static final WrapContentElement f3612g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private static final WrapContentElement f3613h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    private static final WrapContentElement f3614i;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/y1;", "", "invoke", "(Landroidx/compose/ui/platform/y1;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n*L\n1#1,110:1\n96#2,3:111\n*E\n"})
    public static final class a extends Lambda implements Function1<androidx.compose.ui.platform.y1, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ float f3615l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(float f6) {
            super(1);
            this.f3615l = f6;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.platform.y1) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.platform.y1 y1Var) {
            y1Var.d("height");
            y1Var.e(x3.h.e(this.f3615l));
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/y1;", "", "invoke", "(Landroidx/compose/ui/platform/y1;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n*L\n1#1,110:1\n212#2,4:111\n*E\n"})
    public static final class b extends Lambda implements Function1<androidx.compose.ui.platform.y1, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ float f3616l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ float f3617p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(float f6, float f7) {
            super(1);
            this.f3616l = f6;
            this.f3617p = f7;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.platform.y1) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.platform.y1 y1Var) {
            y1Var.d("heightIn");
            y1Var.getProperties().a("min", x3.h.e(this.f3616l));
            y1Var.getProperties().a("max", x3.h.e(this.f3617p));
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/y1;", "", "invoke", "(Landroidx/compose/ui/platform/y1;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n*L\n1#1,110:1\n303#2,3:111\n*E\n"})
    public static final class c extends Lambda implements Function1<androidx.compose.ui.platform.y1, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ float f3618l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(float f6) {
            super(1);
            this.f3618l = f6;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.platform.y1) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.platform.y1 y1Var) {
            y1Var.d("requiredHeight");
            y1Var.e(x3.h.e(this.f3618l));
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/y1;", "", "invoke", "(Landroidx/compose/ui/platform/y1;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n*L\n1#1,110:1\n335#2,3:111\n*E\n"})
    public static final class d extends Lambda implements Function1<androidx.compose.ui.platform.y1, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ float f3619l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(float f6) {
            super(1);
            this.f3619l = f6;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.platform.y1) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.platform.y1 y1Var) {
            y1Var.d("requiredSize");
            y1Var.e(x3.h.e(this.f3619l));
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/y1;", "", "invoke", "(Landroidx/compose/ui/platform/y1;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n*L\n1#1,110:1\n363#2,4:111\n*E\n"})
    public static final class e extends Lambda implements Function1<androidx.compose.ui.platform.y1, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ float f3620l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ float f3621p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(float f6, float f7) {
            super(1);
            this.f3620l = f6;
            this.f3621p = f7;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.platform.y1) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.platform.y1 y1Var) {
            y1Var.d("requiredSize");
            y1Var.getProperties().a("width", x3.h.e(this.f3620l));
            y1Var.getProperties().a("height", x3.h.e(this.f3621p));
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/y1;", "", "invoke", "(Landroidx/compose/ui/platform/y1;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n*L\n1#1,110:1\n452#2,6:111\n*E\n"})
    public static final class f extends Lambda implements Function1<androidx.compose.ui.platform.y1, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ float f3622l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ float f3623p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ float f3624q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ float f3625r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(float f6, float f7, float f8, float f9) {
            super(1);
            this.f3622l = f6;
            this.f3623p = f7;
            this.f3624q = f8;
            this.f3625r = f9;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.platform.y1) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.platform.y1 y1Var) {
            y1Var.d("requiredSizeIn");
            y1Var.getProperties().a("minWidth", x3.h.e(this.f3622l));
            y1Var.getProperties().a("minHeight", x3.h.e(this.f3623p));
            y1Var.getProperties().a("maxWidth", x3.h.e(this.f3624q));
            y1Var.getProperties().a("maxHeight", x3.h.e(this.f3625r));
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/y1;", "", "invoke", "(Landroidx/compose/ui/platform/y1;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n*L\n1#1,110:1\n273#2,3:111\n*E\n"})
    public static final class g extends Lambda implements Function1<androidx.compose.ui.platform.y1, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ float f3626l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(float f6) {
            super(1);
            this.f3626l = f6;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.platform.y1) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.platform.y1 y1Var) {
            y1Var.d("requiredWidth");
            y1Var.e(x3.h.e(this.f3626l));
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/y1;", "", "invoke", "(Landroidx/compose/ui/platform/y1;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n*L\n1#1,110:1\n125#2,3:111\n*E\n"})
    public static final class h extends Lambda implements Function1<androidx.compose.ui.platform.y1, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ float f3627l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(float f6) {
            super(1);
            this.f3627l = f6;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.platform.y1) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.platform.y1 y1Var) {
            y1Var.d("size");
            y1Var.e(x3.h.e(this.f3627l));
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/y1;", "", "invoke", "(Landroidx/compose/ui/platform/y1;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n*L\n1#1,110:1\n155#2,4:111\n*E\n"})
    public static final class i extends Lambda implements Function1<androidx.compose.ui.platform.y1, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ float f3628l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ float f3629p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(float f6, float f7) {
            super(1);
            this.f3628l = f6;
            this.f3629p = f7;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.platform.y1) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.platform.y1 y1Var) {
            y1Var.d("size");
            y1Var.getProperties().a("width", x3.h.e(this.f3628l));
            y1Var.getProperties().a("height", x3.h.e(this.f3629p));
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/y1;", "", "invoke", "(Landroidx/compose/ui/platform/y1;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n*L\n1#1,110:1\n241#2,6:111\n*E\n"})
    public static final class j extends Lambda implements Function1<androidx.compose.ui.platform.y1, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ float f3630l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ float f3631p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ float f3632q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ float f3633r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(float f6, float f7, float f8, float f9) {
            super(1);
            this.f3630l = f6;
            this.f3631p = f7;
            this.f3632q = f8;
            this.f3633r = f9;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.platform.y1) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.platform.y1 y1Var) {
            y1Var.d("sizeIn");
            y1Var.getProperties().a("minWidth", x3.h.e(this.f3630l));
            y1Var.getProperties().a("minHeight", x3.h.e(this.f3631p));
            y1Var.getProperties().a("maxWidth", x3.h.e(this.f3632q));
            y1Var.getProperties().a("maxHeight", x3.h.e(this.f3633r));
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/y1;", "", "invoke", "(Landroidx/compose/ui/platform/y1;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n*L\n1#1,110:1\n69#2,3:111\n*E\n"})
    public static final class k extends Lambda implements Function1<androidx.compose.ui.platform.y1, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ float f3634l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(float f6) {
            super(1);
            this.f3634l = f6;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.platform.y1) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.platform.y1 y1Var) {
            y1Var.d("width");
            y1Var.e(x3.h.e(this.f3634l));
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/y1;", "", "invoke", "(Landroidx/compose/ui/platform/y1;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n*L\n1#1,110:1\n190#2,4:111\n*E\n"})
    public static final class l extends Lambda implements Function1<androidx.compose.ui.platform.y1, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ float f3635l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ float f3636p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(float f6, float f7) {
            super(1);
            this.f3635l = f6;
            this.f3636p = f7;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.platform.y1) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.platform.y1 y1Var) {
            y1Var.d("widthIn");
            y1Var.getProperties().a("min", x3.h.e(this.f3635l));
            y1Var.getProperties().a("max", x3.h.e(this.f3636p));
        }
    }

    static {
        FillElement.Companion aVar = FillElement.INSTANCE;
        f3606a = aVar.c(1.0f);
        f3607b = aVar.a(1.0f);
        f3608c = aVar.b(1.0f);
        WrapContentElement.Companion aVar2 = WrapContentElement.INSTANCE;
        b2.e.Companion companion = b2.e.INSTANCE;
        f3609d = aVar2.h(companion.g(), false);
        f3610e = aVar2.h(companion.k(), false);
        f3611f = aVar2.d(companion.i(), false);
        f3612g = aVar2.d(companion.l(), false);
        f3613h = aVar2.f(companion.e(), false);
        f3614i = aVar2.f(companion.o(), false);
    }

    public static /* synthetic */ androidx.compose.ui.e A(androidx.compose.ui.e eVar, b2.e.c cVar, boolean z5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            cVar = b2.e.INSTANCE.i();
        }
        if ((i6 & 2) != 0) {
            z5 = false;
        }
        return z(eVar, cVar, z5);
    }

    @NotNull
    public static final androidx.compose.ui.e B(@NotNull androidx.compose.ui.e eVar, @NotNull b2.e eVar2, boolean z5) {
        WrapContentElement wrapContentElementF;
        b2.e.Companion companion = b2.e.INSTANCE;
        if (!Intrinsics.areEqual(eVar2, companion.e()) || z5) {
            wrapContentElementF = (!Intrinsics.areEqual(eVar2, companion.o()) || z5) ? WrapContentElement.INSTANCE.f(eVar2, z5) : f3614i;
        } else {
            wrapContentElementF = f3613h;
        }
        return eVar.then(wrapContentElementF);
    }

    public static /* synthetic */ androidx.compose.ui.e C(androidx.compose.ui.e eVar, b2.e eVar2, boolean z5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            eVar2 = b2.e.INSTANCE.e();
        }
        if ((i6 & 2) != 0) {
            z5 = false;
        }
        return B(eVar, eVar2, z5);
    }

    @NotNull
    public static final androidx.compose.ui.e D(@NotNull androidx.compose.ui.e eVar, @NotNull b2.e.b bVar, boolean z5) {
        WrapContentElement wrapContentElementH;
        b2.e.Companion companion = b2.e.INSTANCE;
        if (!Intrinsics.areEqual(bVar, companion.g()) || z5) {
            wrapContentElementH = (!Intrinsics.areEqual(bVar, companion.k()) || z5) ? WrapContentElement.INSTANCE.h(bVar, z5) : f3610e;
        } else {
            wrapContentElementH = f3609d;
        }
        return eVar.then(wrapContentElementH);
    }

    public static /* synthetic */ androidx.compose.ui.e E(androidx.compose.ui.e eVar, b2.e.b bVar, boolean z5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            bVar = b2.e.INSTANCE.g();
        }
        if ((i6 & 2) != 0) {
            z5 = false;
        }
        return D(eVar, bVar, z5);
    }

    @NotNull
    public static final androidx.compose.ui.e a(@NotNull androidx.compose.ui.e eVar, float f6, float f7) {
        return eVar.then(new UnspecifiedConstraintsElement(f6, f7, null));
    }

    public static /* synthetic */ androidx.compose.ui.e b(androidx.compose.ui.e eVar, float f6, float f7, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            f6 = x3.h.INSTANCE.c();
        }
        if ((i6 & 2) != 0) {
            f7 = x3.h.INSTANCE.c();
        }
        return a(eVar, f6, f7);
    }

    @NotNull
    public static final androidx.compose.ui.e c(@NotNull androidx.compose.ui.e eVar, float f6) {
        return eVar.then(f6 == 1.0f ? f3607b : FillElement.INSTANCE.a(f6));
    }

    public static /* synthetic */ androidx.compose.ui.e d(androidx.compose.ui.e eVar, float f6, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            f6 = 1.0f;
        }
        return c(eVar, f6);
    }

    @NotNull
    public static final androidx.compose.ui.e e(@NotNull androidx.compose.ui.e eVar, float f6) {
        return eVar.then(f6 == 1.0f ? f3608c : FillElement.INSTANCE.b(f6));
    }

    public static /* synthetic */ androidx.compose.ui.e f(androidx.compose.ui.e eVar, float f6, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            f6 = 1.0f;
        }
        return e(eVar, f6);
    }

    @NotNull
    public static final androidx.compose.ui.e g(@NotNull androidx.compose.ui.e eVar, float f6) {
        return eVar.then(f6 == 1.0f ? f3606a : FillElement.INSTANCE.c(f6));
    }

    public static /* synthetic */ androidx.compose.ui.e h(androidx.compose.ui.e eVar, float f6, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            f6 = 1.0f;
        }
        return g(eVar, f6);
    }

    @NotNull
    public static final androidx.compose.ui.e i(@NotNull androidx.compose.ui.e eVar, float f6) {
        return eVar.then(new SizeElement(0.0f, f6, 0.0f, f6, true, androidx.compose.ui.platform.w1.b() ? new a(f6) : androidx.compose.ui.platform.w1.a(), 5, null));
    }

    @NotNull
    public static final androidx.compose.ui.e j(@NotNull androidx.compose.ui.e eVar, float f6, float f7) {
        return eVar.then(new SizeElement(0.0f, f6, 0.0f, f7, true, androidx.compose.ui.platform.w1.b() ? new b(f6, f7) : androidx.compose.ui.platform.w1.a(), 5, null));
    }

    public static /* synthetic */ androidx.compose.ui.e k(androidx.compose.ui.e eVar, float f6, float f7, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            f6 = x3.h.INSTANCE.c();
        }
        if ((i6 & 2) != 0) {
            f7 = x3.h.INSTANCE.c();
        }
        return j(eVar, f6, f7);
    }

    @NotNull
    public static final androidx.compose.ui.e l(@NotNull androidx.compose.ui.e eVar, float f6) {
        return eVar.then(new SizeElement(0.0f, f6, 0.0f, f6, false, androidx.compose.ui.platform.w1.b() ? new c(f6) : androidx.compose.ui.platform.w1.a(), 5, null));
    }

    @NotNull
    public static final androidx.compose.ui.e m(@NotNull androidx.compose.ui.e eVar, float f6) {
        return eVar.then(new SizeElement(f6, f6, f6, f6, false, androidx.compose.ui.platform.w1.b() ? new d(f6) : androidx.compose.ui.platform.w1.a(), null));
    }

    @NotNull
    public static final androidx.compose.ui.e n(@NotNull androidx.compose.ui.e eVar, float f6, float f7) {
        return eVar.then(new SizeElement(f6, f7, f6, f7, false, androidx.compose.ui.platform.w1.b() ? new e(f6, f7) : androidx.compose.ui.platform.w1.a(), null));
    }

    @NotNull
    public static final androidx.compose.ui.e o(@NotNull androidx.compose.ui.e eVar, float f6, float f7, float f8, float f9) {
        return eVar.then(new SizeElement(f6, f7, f8, f9, false, androidx.compose.ui.platform.w1.b() ? new f(f6, f7, f8, f9) : androidx.compose.ui.platform.w1.a(), null));
    }

    public static /* synthetic */ androidx.compose.ui.e p(androidx.compose.ui.e eVar, float f6, float f7, float f8, float f9, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            f6 = x3.h.INSTANCE.c();
        }
        if ((i6 & 2) != 0) {
            f7 = x3.h.INSTANCE.c();
        }
        if ((i6 & 4) != 0) {
            f8 = x3.h.INSTANCE.c();
        }
        if ((i6 & 8) != 0) {
            f9 = x3.h.INSTANCE.c();
        }
        return o(eVar, f6, f7, f8, f9);
    }

    @NotNull
    public static final androidx.compose.ui.e q(@NotNull androidx.compose.ui.e eVar, float f6) {
        return eVar.then(new SizeElement(f6, 0.0f, f6, 0.0f, false, androidx.compose.ui.platform.w1.b() ? new g(f6) : androidx.compose.ui.platform.w1.a(), 10, null));
    }

    @NotNull
    public static final androidx.compose.ui.e r(@NotNull androidx.compose.ui.e eVar, float f6) {
        return eVar.then(new SizeElement(f6, f6, f6, f6, true, androidx.compose.ui.platform.w1.b() ? new h(f6) : androidx.compose.ui.platform.w1.a(), null));
    }

    @NotNull
    public static final androidx.compose.ui.e s(@NotNull androidx.compose.ui.e eVar, long j6) {
        return t(eVar, x3.k.j(j6), x3.k.i(j6));
    }

    @NotNull
    public static final androidx.compose.ui.e t(@NotNull androidx.compose.ui.e eVar, float f6, float f7) {
        return eVar.then(new SizeElement(f6, f7, f6, f7, true, androidx.compose.ui.platform.w1.b() ? new i(f6, f7) : androidx.compose.ui.platform.w1.a(), null));
    }

    @NotNull
    public static final androidx.compose.ui.e u(@NotNull androidx.compose.ui.e eVar, float f6, float f7, float f8, float f9) {
        return eVar.then(new SizeElement(f6, f7, f8, f9, true, androidx.compose.ui.platform.w1.b() ? new j(f6, f7, f8, f9) : androidx.compose.ui.platform.w1.a(), null));
    }

    public static /* synthetic */ androidx.compose.ui.e v(androidx.compose.ui.e eVar, float f6, float f7, float f8, float f9, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            f6 = x3.h.INSTANCE.c();
        }
        if ((i6 & 2) != 0) {
            f7 = x3.h.INSTANCE.c();
        }
        if ((i6 & 4) != 0) {
            f8 = x3.h.INSTANCE.c();
        }
        if ((i6 & 8) != 0) {
            f9 = x3.h.INSTANCE.c();
        }
        return u(eVar, f6, f7, f8, f9);
    }

    @NotNull
    public static final androidx.compose.ui.e w(@NotNull androidx.compose.ui.e eVar, float f6) {
        return eVar.then(new SizeElement(f6, 0.0f, f6, 0.0f, true, androidx.compose.ui.platform.w1.b() ? new k(f6) : androidx.compose.ui.platform.w1.a(), 10, null));
    }

    @NotNull
    public static final androidx.compose.ui.e x(@NotNull androidx.compose.ui.e eVar, float f6, float f7) {
        return eVar.then(new SizeElement(f6, 0.0f, f7, 0.0f, true, androidx.compose.ui.platform.w1.b() ? new l(f6, f7) : androidx.compose.ui.platform.w1.a(), 10, null));
    }

    public static /* synthetic */ androidx.compose.ui.e y(androidx.compose.ui.e eVar, float f6, float f7, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            f6 = x3.h.INSTANCE.c();
        }
        if ((i6 & 2) != 0) {
            f7 = x3.h.INSTANCE.c();
        }
        return x(eVar, f6, f7);
    }

    @NotNull
    public static final androidx.compose.ui.e z(@NotNull androidx.compose.ui.e eVar, @NotNull b2.e.c cVar, boolean z5) {
        WrapContentElement wrapContentElementD;
        b2.e.Companion companion = b2.e.INSTANCE;
        if (!Intrinsics.areEqual(cVar, companion.i()) || z5) {
            wrapContentElementD = (!Intrinsics.areEqual(cVar, companion.l()) || z5) ? WrapContentElement.INSTANCE.d(cVar, z5) : f3612g;
        } else {
            wrapContentElementD = f3611f;
        }
        return eVar.then(wrapContentElementD);
    }
}
