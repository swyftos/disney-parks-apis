package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0006\u0010\u0004\u001a\u001b\u0010\b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\b\u0010\u0004\u001a#\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u001b\u0010\f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\f\u0010\r\u001a'\u0010\u0010\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u000e\u001a\u00020\u00012\b\b\u0002\u0010\u000f\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0010\u0010\n\u001a'\u0010\u0011\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u000e\u001a\u00020\u00012\b\b\u0002\u0010\u000f\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0011\u0010\n\u001a;\u0010\u0016\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0012\u001a\u00020\u00012\b\b\u0002\u0010\u0013\u001a\u00020\u00012\b\b\u0002\u0010\u0014\u001a\u00020\u00012\b\b\u0002\u0010\u0015\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001b\u0010\u0018\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0018\u0010\u0004\u001a\u001b\u0010\u0019\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0019\u0010\u0004\u001a\u001b\u0010\u001a\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u001a\u0010\u0004\u001a#\u0010\u001b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u001b\u0010\n\u001a;\u0010\u001c\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0012\u001a\u00020\u00012\b\b\u0002\u0010\u0013\u001a\u00020\u00012\b\b\u0002\u0010\u0014\u001a\u00020\u00012\b\b\u0002\u0010\u0015\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u001c\u0010\u0017\u001a\u001d\u0010\u001f\u001a\u00020\u0000*\u00020\u00002\b\b\u0003\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b\u001f\u0010\u0004\u001a\u001d\u0010 \u001a\u00020\u0000*\u00020\u00002\b\b\u0003\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b \u0010\u0004\u001a\u001d\u0010!\u001a\u00020\u0000*\u00020\u00002\b\b\u0003\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b!\u0010\u0004\u001a'\u0010&\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010#\u001a\u00020\"2\b\b\u0002\u0010%\u001a\u00020$H\u0007¢\u0006\u0004\b&\u0010'\u001a'\u0010)\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010#\u001a\u00020(2\b\b\u0002\u0010%\u001a\u00020$H\u0007¢\u0006\u0004\b)\u0010*\u001a'\u0010,\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010#\u001a\u00020+2\b\b\u0002\u0010%\u001a\u00020$H\u0007¢\u0006\u0004\b,\u0010-\u001a'\u0010.\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0012\u001a\u00020\u00012\b\b\u0002\u0010\u0013\u001a\u00020\u0001H\u0007¢\u0006\u0004\b.\u0010\n\"\u0014\u00101\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u00100\"\u0014\u00103\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00100\"\u0014\u00104\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u00100\"\u0014\u00108\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107\"\u0014\u00109\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u00107\"\u0014\u0010;\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00107\"\u0014\u0010<\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u00107\"\u0014\u0010>\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u00107\"\u0014\u0010?\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u00107¨\u0006@"}, d2 = {"Landroidx/compose/ui/Modifier;", "Lu3/h;", "width", "w", "(Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;", "height", "i", "size", "r", "t", "(Landroidx/compose/ui/Modifier;FF)Landroidx/compose/ui/Modifier;", "Lu3/k;", "s", "(Landroidx/compose/ui/Modifier;J)Landroidx/compose/ui/Modifier;", "min", "max", "x", "j", "minWidth", "minHeight", "maxWidth", "maxHeight", "u", "(Landroidx/compose/ui/Modifier;FFFF)Landroidx/compose/ui/Modifier;", "q", "l", "m", "n", "o", "", "fraction", "g", "c", "e", "Ly1/e$b;", "align", "", "unbounded", "D", "(Landroidx/compose/ui/Modifier;Ly1/e$b;Z)Landroidx/compose/ui/Modifier;", "Ly1/e$c;", "z", "(Landroidx/compose/ui/Modifier;Ly1/e$c;Z)Landroidx/compose/ui/Modifier;", "Ly1/e;", "B", "(Landroidx/compose/ui/Modifier;Ly1/e;Z)Landroidx/compose/ui/Modifier;", "a", "Landroidx/compose/foundation/layout/FillElement;", "Landroidx/compose/foundation/layout/FillElement;", "FillWholeMaxWidth", "b", "FillWholeMaxHeight", "FillWholeMaxSize", "Landroidx/compose/foundation/layout/WrapContentElement;", "d", "Landroidx/compose/foundation/layout/WrapContentElement;", "WrapContentWidthCenter", "WrapContentWidthStart", "f", "WrapContentHeightCenter", "WrapContentHeightTop", "h", "WrapContentSizeCenter", "WrapContentSizeTopStart", "foundation-layout"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSize.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n*L\n1#1,1134:1\n110#2:1135\n110#2:1136\n110#2:1137\n110#2:1138\n110#2:1139\n110#2:1140\n110#2:1141\n110#2:1142\n110#2:1143\n110#2:1144\n110#2:1145\n110#2:1146\n110#2:1147\n110#2:1148\n*S KotlinDebug\n*F\n+ 1 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n*L\n68#1:1135\n95#1:1136\n124#1:1137\n154#1:1138\n189#1:1139\n211#1:1140\n240#1:1141\n272#1:1142\n302#1:1143\n334#1:1144\n362#1:1145\n397#1:1146\n420#1:1147\n451#1:1148\n*E\n"})
public final class g3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final FillElement f3394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final FillElement f3395b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final FillElement f3396c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final WrapContentElement f3397d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final WrapContentElement f3398e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final WrapContentElement f3399f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final WrapContentElement f3400g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final WrapContentElement f3401h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final WrapContentElement f3402i;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/y1;", "", "invoke", "(Landroidx/compose/ui/platform/y1;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n*L\n1#1,110:1\n96#2,3:111\n*E\n"})
    public static final class a extends Lambda implements Function1<androidx.compose.ui.platform.y1, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f3403a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(float f6) {
            super(1);
            this.f3403a = f6;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.platform.y1) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.platform.y1 y1Var) {
            y1Var.d("height");
            y1Var.e(u3.h.e(this.f3403a));
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/y1;", "", "invoke", "(Landroidx/compose/ui/platform/y1;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n*L\n1#1,110:1\n212#2,4:111\n*E\n"})
    public static final class b extends Lambda implements Function1<androidx.compose.ui.platform.y1, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f3404a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f3405b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(float f6, float f7) {
            super(1);
            this.f3404a = f6;
            this.f3405b = f7;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.platform.y1) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.platform.y1 y1Var) {
            y1Var.d("heightIn");
            y1Var.getProperties().a("min", u3.h.e(this.f3404a));
            y1Var.getProperties().a("max", u3.h.e(this.f3405b));
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/y1;", "", "invoke", "(Landroidx/compose/ui/platform/y1;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n*L\n1#1,110:1\n303#2,3:111\n*E\n"})
    public static final class c extends Lambda implements Function1<androidx.compose.ui.platform.y1, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f3406a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(float f6) {
            super(1);
            this.f3406a = f6;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.platform.y1) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.platform.y1 y1Var) {
            y1Var.d("requiredHeight");
            y1Var.e(u3.h.e(this.f3406a));
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/y1;", "", "invoke", "(Landroidx/compose/ui/platform/y1;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n*L\n1#1,110:1\n335#2,3:111\n*E\n"})
    public static final class d extends Lambda implements Function1<androidx.compose.ui.platform.y1, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f3407a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(float f6) {
            super(1);
            this.f3407a = f6;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.platform.y1) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.platform.y1 y1Var) {
            y1Var.d("requiredSize");
            y1Var.e(u3.h.e(this.f3407a));
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/y1;", "", "invoke", "(Landroidx/compose/ui/platform/y1;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n*L\n1#1,110:1\n363#2,4:111\n*E\n"})
    public static final class e extends Lambda implements Function1<androidx.compose.ui.platform.y1, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f3408a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f3409b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(float f6, float f7) {
            super(1);
            this.f3408a = f6;
            this.f3409b = f7;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.platform.y1) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.platform.y1 y1Var) {
            y1Var.d("requiredSize");
            y1Var.getProperties().a("width", u3.h.e(this.f3408a));
            y1Var.getProperties().a("height", u3.h.e(this.f3409b));
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/y1;", "", "invoke", "(Landroidx/compose/ui/platform/y1;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n*L\n1#1,110:1\n452#2,6:111\n*E\n"})
    public static final class f extends Lambda implements Function1<androidx.compose.ui.platform.y1, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f3410a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f3411b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f3412c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f3413d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(float f6, float f7, float f8, float f9) {
            super(1);
            this.f3410a = f6;
            this.f3411b = f7;
            this.f3412c = f8;
            this.f3413d = f9;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.platform.y1) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.platform.y1 y1Var) {
            y1Var.d("requiredSizeIn");
            y1Var.getProperties().a("minWidth", u3.h.e(this.f3410a));
            y1Var.getProperties().a("minHeight", u3.h.e(this.f3411b));
            y1Var.getProperties().a("maxWidth", u3.h.e(this.f3412c));
            y1Var.getProperties().a("maxHeight", u3.h.e(this.f3413d));
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/y1;", "", "invoke", "(Landroidx/compose/ui/platform/y1;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n*L\n1#1,110:1\n273#2,3:111\n*E\n"})
    public static final class g extends Lambda implements Function1<androidx.compose.ui.platform.y1, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f3414a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(float f6) {
            super(1);
            this.f3414a = f6;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.platform.y1) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.platform.y1 y1Var) {
            y1Var.d("requiredWidth");
            y1Var.e(u3.h.e(this.f3414a));
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/y1;", "", "invoke", "(Landroidx/compose/ui/platform/y1;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n*L\n1#1,110:1\n125#2,3:111\n*E\n"})
    public static final class h extends Lambda implements Function1<androidx.compose.ui.platform.y1, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f3415a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(float f6) {
            super(1);
            this.f3415a = f6;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.platform.y1) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.platform.y1 y1Var) {
            y1Var.d("size");
            y1Var.e(u3.h.e(this.f3415a));
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/y1;", "", "invoke", "(Landroidx/compose/ui/platform/y1;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n*L\n1#1,110:1\n155#2,4:111\n*E\n"})
    public static final class i extends Lambda implements Function1<androidx.compose.ui.platform.y1, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f3416a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f3417b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(float f6, float f7) {
            super(1);
            this.f3416a = f6;
            this.f3417b = f7;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.platform.y1) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.platform.y1 y1Var) {
            y1Var.d("size");
            y1Var.getProperties().a("width", u3.h.e(this.f3416a));
            y1Var.getProperties().a("height", u3.h.e(this.f3417b));
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/y1;", "", "invoke", "(Landroidx/compose/ui/platform/y1;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n*L\n1#1,110:1\n241#2,6:111\n*E\n"})
    public static final class j extends Lambda implements Function1<androidx.compose.ui.platform.y1, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f3418a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f3419b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f3420c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f3421d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(float f6, float f7, float f8, float f9) {
            super(1);
            this.f3418a = f6;
            this.f3419b = f7;
            this.f3420c = f8;
            this.f3421d = f9;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.platform.y1) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.platform.y1 y1Var) {
            y1Var.d("sizeIn");
            y1Var.getProperties().a("minWidth", u3.h.e(this.f3418a));
            y1Var.getProperties().a("minHeight", u3.h.e(this.f3419b));
            y1Var.getProperties().a("maxWidth", u3.h.e(this.f3420c));
            y1Var.getProperties().a("maxHeight", u3.h.e(this.f3421d));
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/y1;", "", "invoke", "(Landroidx/compose/ui/platform/y1;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n*L\n1#1,110:1\n69#2,3:111\n*E\n"})
    public static final class k extends Lambda implements Function1<androidx.compose.ui.platform.y1, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f3422a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(float f6) {
            super(1);
            this.f3422a = f6;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.platform.y1) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.platform.y1 y1Var) {
            y1Var.d("width");
            y1Var.e(u3.h.e(this.f3422a));
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/y1;", "", "invoke", "(Landroidx/compose/ui/platform/y1;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n*L\n1#1,110:1\n190#2,4:111\n*E\n"})
    public static final class l extends Lambda implements Function1<androidx.compose.ui.platform.y1, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f3423a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f3424b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(float f6, float f7) {
            super(1);
            this.f3423a = f6;
            this.f3424b = f7;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.platform.y1) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.platform.y1 y1Var) {
            y1Var.d("widthIn");
            y1Var.getProperties().a("min", u3.h.e(this.f3423a));
            y1Var.getProperties().a("max", u3.h.e(this.f3424b));
        }
    }

    static {
        FillElement.Companion aVar = FillElement.INSTANCE;
        f3394a = aVar.c(1.0f);
        f3395b = aVar.a(1.0f);
        f3396c = aVar.b(1.0f);
        WrapContentElement.Companion aVar2 = WrapContentElement.INSTANCE;
        y1.e.Companion companion = y1.e.INSTANCE;
        f3397d = aVar2.h(companion.g(), false);
        f3398e = aVar2.h(companion.k(), false);
        f3399f = aVar2.d(companion.i(), false);
        f3400g = aVar2.d(companion.l(), false);
        f3401h = aVar2.f(companion.e(), false);
        f3402i = aVar2.f(companion.o(), false);
    }

    public static /* synthetic */ Modifier A(Modifier modifier, y1.e.c cVar, boolean z6, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            cVar = y1.e.INSTANCE.i();
        }
        if ((i6 & 2) != 0) {
            z6 = false;
        }
        return z(modifier, cVar, z6);
    }

    public static final Modifier B(Modifier modifier, y1.e eVar, boolean z6) {
        WrapContentElement wrapContentElementF;
        y1.e.Companion companion = y1.e.INSTANCE;
        if (!Intrinsics.areEqual(eVar, companion.e()) || z6) {
            wrapContentElementF = (!Intrinsics.areEqual(eVar, companion.o()) || z6) ? WrapContentElement.INSTANCE.f(eVar, z6) : f3402i;
        } else {
            wrapContentElementF = f3401h;
        }
        return modifier.then(wrapContentElementF);
    }

    public static /* synthetic */ Modifier C(Modifier modifier, y1.e eVar, boolean z6, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            eVar = y1.e.INSTANCE.e();
        }
        if ((i6 & 2) != 0) {
            z6 = false;
        }
        return B(modifier, eVar, z6);
    }

    public static final Modifier D(Modifier modifier, y1.e.b bVar, boolean z6) {
        WrapContentElement wrapContentElementH;
        y1.e.Companion companion = y1.e.INSTANCE;
        if (!Intrinsics.areEqual(bVar, companion.g()) || z6) {
            wrapContentElementH = (!Intrinsics.areEqual(bVar, companion.k()) || z6) ? WrapContentElement.INSTANCE.h(bVar, z6) : f3398e;
        } else {
            wrapContentElementH = f3397d;
        }
        return modifier.then(wrapContentElementH);
    }

    public static /* synthetic */ Modifier E(Modifier modifier, y1.e.b bVar, boolean z6, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            bVar = y1.e.INSTANCE.g();
        }
        if ((i6 & 2) != 0) {
            z6 = false;
        }
        return D(modifier, bVar, z6);
    }

    public static final Modifier a(Modifier modifier, float f6, float f7) {
        return modifier.then(new UnspecifiedConstraintsElement(f6, f7, null));
    }

    public static /* synthetic */ Modifier b(Modifier modifier, float f6, float f7, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            f6 = u3.h.INSTANCE.c();
        }
        if ((i6 & 2) != 0) {
            f7 = u3.h.INSTANCE.c();
        }
        return a(modifier, f6, f7);
    }

    public static final Modifier c(Modifier modifier, float f6) {
        return modifier.then(f6 == 1.0f ? f3395b : FillElement.INSTANCE.a(f6));
    }

    public static /* synthetic */ Modifier d(Modifier modifier, float f6, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            f6 = 1.0f;
        }
        return c(modifier, f6);
    }

    public static final Modifier e(Modifier modifier, float f6) {
        return modifier.then(f6 == 1.0f ? f3396c : FillElement.INSTANCE.b(f6));
    }

    public static /* synthetic */ Modifier f(Modifier modifier, float f6, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            f6 = 1.0f;
        }
        return e(modifier, f6);
    }

    public static final Modifier g(Modifier modifier, float f6) {
        return modifier.then(f6 == 1.0f ? f3394a : FillElement.INSTANCE.c(f6));
    }

    public static /* synthetic */ Modifier h(Modifier modifier, float f6, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            f6 = 1.0f;
        }
        return g(modifier, f6);
    }

    public static final Modifier i(Modifier modifier, float f6) {
        return modifier.then(new SizeElement(0.0f, f6, 0.0f, f6, true, androidx.compose.ui.platform.w1.b() ? new a(f6) : androidx.compose.ui.platform.w1.a(), 5, null));
    }

    public static final Modifier j(Modifier modifier, float f6, float f7) {
        return modifier.then(new SizeElement(0.0f, f6, 0.0f, f7, true, androidx.compose.ui.platform.w1.b() ? new b(f6, f7) : androidx.compose.ui.platform.w1.a(), 5, null));
    }

    public static /* synthetic */ Modifier k(Modifier modifier, float f6, float f7, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            f6 = u3.h.INSTANCE.c();
        }
        if ((i6 & 2) != 0) {
            f7 = u3.h.INSTANCE.c();
        }
        return j(modifier, f6, f7);
    }

    public static final Modifier l(Modifier modifier, float f6) {
        return modifier.then(new SizeElement(0.0f, f6, 0.0f, f6, false, androidx.compose.ui.platform.w1.b() ? new c(f6) : androidx.compose.ui.platform.w1.a(), 5, null));
    }

    public static final Modifier m(Modifier modifier, float f6) {
        return modifier.then(new SizeElement(f6, f6, f6, f6, false, androidx.compose.ui.platform.w1.b() ? new d(f6) : androidx.compose.ui.platform.w1.a(), null));
    }

    public static final Modifier n(Modifier modifier, float f6, float f7) {
        return modifier.then(new SizeElement(f6, f7, f6, f7, false, androidx.compose.ui.platform.w1.b() ? new e(f6, f7) : androidx.compose.ui.platform.w1.a(), null));
    }

    public static final Modifier o(Modifier modifier, float f6, float f7, float f8, float f9) {
        return modifier.then(new SizeElement(f6, f7, f8, f9, false, androidx.compose.ui.platform.w1.b() ? new f(f6, f7, f8, f9) : androidx.compose.ui.platform.w1.a(), null));
    }

    public static /* synthetic */ Modifier p(Modifier modifier, float f6, float f7, float f8, float f9, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            f6 = u3.h.INSTANCE.c();
        }
        if ((i6 & 2) != 0) {
            f7 = u3.h.INSTANCE.c();
        }
        if ((i6 & 4) != 0) {
            f8 = u3.h.INSTANCE.c();
        }
        if ((i6 & 8) != 0) {
            f9 = u3.h.INSTANCE.c();
        }
        return o(modifier, f6, f7, f8, f9);
    }

    public static final Modifier q(Modifier modifier, float f6) {
        return modifier.then(new SizeElement(f6, 0.0f, f6, 0.0f, false, androidx.compose.ui.platform.w1.b() ? new g(f6) : androidx.compose.ui.platform.w1.a(), 10, null));
    }

    public static final Modifier r(Modifier modifier, float f6) {
        return modifier.then(new SizeElement(f6, f6, f6, f6, true, androidx.compose.ui.platform.w1.b() ? new h(f6) : androidx.compose.ui.platform.w1.a(), null));
    }

    public static final Modifier s(Modifier modifier, long j6) {
        return t(modifier, u3.k.h(j6), u3.k.g(j6));
    }

    public static final Modifier t(Modifier modifier, float f6, float f7) {
        return modifier.then(new SizeElement(f6, f7, f6, f7, true, androidx.compose.ui.platform.w1.b() ? new i(f6, f7) : androidx.compose.ui.platform.w1.a(), null));
    }

    public static final Modifier u(Modifier modifier, float f6, float f7, float f8, float f9) {
        return modifier.then(new SizeElement(f6, f7, f8, f9, true, androidx.compose.ui.platform.w1.b() ? new j(f6, f7, f8, f9) : androidx.compose.ui.platform.w1.a(), null));
    }

    public static /* synthetic */ Modifier v(Modifier modifier, float f6, float f7, float f8, float f9, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            f6 = u3.h.INSTANCE.c();
        }
        if ((i6 & 2) != 0) {
            f7 = u3.h.INSTANCE.c();
        }
        if ((i6 & 4) != 0) {
            f8 = u3.h.INSTANCE.c();
        }
        if ((i6 & 8) != 0) {
            f9 = u3.h.INSTANCE.c();
        }
        return u(modifier, f6, f7, f8, f9);
    }

    public static final Modifier w(Modifier modifier, float f6) {
        return modifier.then(new SizeElement(f6, 0.0f, f6, 0.0f, true, androidx.compose.ui.platform.w1.b() ? new k(f6) : androidx.compose.ui.platform.w1.a(), 10, null));
    }

    public static final Modifier x(Modifier modifier, float f6, float f7) {
        return modifier.then(new SizeElement(f6, 0.0f, f7, 0.0f, true, androidx.compose.ui.platform.w1.b() ? new l(f6, f7) : androidx.compose.ui.platform.w1.a(), 10, null));
    }

    public static /* synthetic */ Modifier y(Modifier modifier, float f6, float f7, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            f6 = u3.h.INSTANCE.c();
        }
        if ((i6 & 2) != 0) {
            f7 = u3.h.INSTANCE.c();
        }
        return x(modifier, f6, f7);
    }

    public static final Modifier z(Modifier modifier, y1.e.c cVar, boolean z6) {
        WrapContentElement wrapContentElementD;
        y1.e.Companion companion = y1.e.INSTANCE;
        if (!Intrinsics.areEqual(cVar, companion.i()) || z6) {
            wrapContentElementD = (!Intrinsics.areEqual(cVar, companion.l()) || z6) ? WrapContentElement.INSTANCE.d(cVar, z6) : f3400g;
        } else {
            wrapContentElementD = f3399f;
        }
        return modifier.then(wrapContentElementD);
    }
}
