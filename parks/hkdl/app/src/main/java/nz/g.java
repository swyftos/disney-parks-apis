package nz;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.k0;
import androidx.lifecycle.m0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import au.x;
import c0.f0;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.LocationMediaStory;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.LocationMediaStoryError;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.LocationMediaStoryModel;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import com.google.common.base.p;
import gz.s;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mv.a$e;
import mv.k;
import mv.n;
import pu.i;
import rx.j;
import s1.v;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 42\u00020\u0001:\u000256B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00112\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u001b\u0010 \u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0018\u0010\"\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010%\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010(\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010+\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R(\u0010.\u001a\b\u0012\u0004\u0012\u00020\u001b0-8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103¨\u00067"}, d2 = {"Lnz/g;", "Luy/d;", "<init>", "()V", "Lnz/h$a;", "event", "", "S2", "(Lnz/h$a;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Lnz/h;", "viewModel$delegate", "Lkotlin/Lazy;", "Q2", "()Lnz/h;", "viewModel", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationMediaStoryModel;", "mediaStoryModel", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationMediaStoryModel;", "Lau/x;", "finderItem", "Lau/x;", "Landroid/view/accessibility/AccessibilityManager;", "accessibilityManager", "Landroid/view/accessibility/AccessibilityManager;", "Lnz/g$b;", "listener", "Lnz/g$b;", "Lpu/i;", "viewModelFactory", "Lpu/i;", "R2", "()Lpu/i;", "setViewModelFactory", "(Lpu/i;)V", "Companion", "b", "a", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderHomeMediaStoryFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderHomeMediaStoryFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/MobileOrderHomeMediaStoryFragment\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt$getViewModel$1\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,164:1\n65#2,2:165\n50#2:167\n67#2:168\n34#2,3:169\n37#2:173\n34#3:172\n1282#4,6:174\n1282#4,6:180\n1282#4,6:186\n1282#4,6:192\n*S KotlinDebug\n*F\n+ 1 MobileOrderHomeMediaStoryFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/MobileOrderHomeMediaStoryFragment\n*L\n73#1:165,2\n73#1:167\n73#1:168\n44#1:169,3\n44#1:173\n44#1:172\n90#1:174,6\n93#1:180,6\n97#1:186,6\n100#1:192,6\n*E\n"})
public final class g extends uy.d {
    private AccessibilityManager accessibilityManager;
    private x finderItem;
    private b listener;
    private LocationMediaStoryModel mediaStoryModel;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = k.a(new Function0() { // from class: nz.a
        public final Object invoke() {
            return g.Y2(this.a);
        }
    });

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: nz.g$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lnz/g$a;", "", "<init>", "()V", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationMediaStoryModel;", "mediaStory", "Lnz/g;", "b", "(Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationMediaStoryModel;)Lnz/g;", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "a", "(Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationMediaStoryModel;)Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "", "MEDIA_STORY_KEY", "Ljava/lang/String;", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final g b(LocationMediaStoryModel mediaStory) {
            Bundle bundle = new Bundle();
            g gVar = new g();
            bundle.putParcelable("mediaStory", mediaStory);
            gVar.setArguments(bundle);
            return gVar;
        }

        @JvmStatic
        public final FragmentNavigationEntry a(LocationMediaStoryModel mediaStory) {
            Intrinsics.checkNotNullParameter(mediaStory, "mediaStory");
            FragmentNavigationEntry fragmentNavigationEntryK = new FragmentNavigationEntry.b(b(mediaStory)).withAnimations(new u00.c()).k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
            return fragmentNavigationEntryK;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0011\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lnz/g$b;", "", "", "B0", "()V", "Lpz/a;", "f1", "()Lpz/a;", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void B0();

        pz.a f1();
    }

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewModelExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt$observe$1\n+ 2 MobileOrderHomeMediaStoryFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/MobileOrderHomeMediaStoryFragment\n*L\n1#1,67:1\n73#2:68\n*E\n"})
    public static final class c implements Function1<h.a, Unit> {
        public c() {
        }

        public final void a(h.a aVar) {
            g.this.S2(aVar);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(obj);
            return Unit.INSTANCE;
        }
    }

    private final h Q2() {
        return (h) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void S2(h.a event) {
        if (event instanceof h.a.C0060a) {
            this.finderItem = ((h.a.C0060a) event).getFinderItem();
            Q2().J(this.finderItem);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit T2(final g gVar, Composer composer, int i) {
        Unit unit;
        boolean z = false;
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1823796674, i, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.MobileOrderHomeMediaStoryFragment.onViewCreated.<anonymous> (MobileOrderHomeMediaStoryFragment.kt:83)");
            }
            LocationMediaStoryModel locationMediaStoryModel = gVar.mediaStoryModel;
            if (locationMediaStoryModel == null) {
                composer.v(1390480813);
                composer.t();
                unit = null;
            } else {
                composer.v(1390480814);
                AccessibilityManager accessibilityManager = gVar.accessibilityManager;
                if (accessibilityManager != null && accessibilityManager.isEnabled()) {
                    z = true;
                }
                List listD = locationMediaStoryModel.d();
                int iA = locationMediaStoryModel.a();
                LocationMediaStoryError locationMediaStoryErrorB = locationMediaStoryModel.b();
                boolean zR = composer.R(gVar);
                Object objO = composer.O();
                if (zR || objO == Composer.a.a()) {
                    objO = new Function0() { // from class: nz.c
                        public final Object invoke() {
                            return g.U2(this.a);
                        }
                    };
                    composer.I(objO);
                }
                Function0 function0 = (Function0) objO;
                boolean zR2 = composer.R(gVar);
                Object objO2 = composer.O();
                if (zR2 || objO2 == Composer.a.a()) {
                    objO2 = new Function2() { // from class: nz.d
                        public final Object invoke(Object obj, Object obj2) {
                            return g.V2(this.a, (LocationMediaStory) obj, ((Integer) obj2).intValue());
                        }
                    };
                    composer.I(objO2);
                }
                Function2 function2 = (Function2) objO2;
                boolean zR3 = composer.R(gVar);
                Object objO3 = composer.O();
                if (zR3 || objO3 == Composer.a.a()) {
                    objO3 = new Function2() { // from class: nz.e
                        public final Object invoke(Object obj, Object obj2) {
                            return g.W2(this.a, (LocationMediaStory) obj, ((Integer) obj2).intValue());
                        }
                    };
                    composer.I(objO3);
                }
                Function2 function3 = (Function2) objO3;
                boolean zR4 = composer.R(gVar);
                Object objO4 = composer.O();
                if (zR4 || objO4 == Composer.a.a()) {
                    objO4 = new Function2() { // from class: nz.f
                        public final Object invoke(Object obj, Object obj2) {
                            return g.X2(this.a, (LocationMediaStory) obj, ((Integer) obj2).intValue());
                        }
                    };
                    composer.I(objO4);
                }
                f0.i(z, listD, iA, locationMediaStoryErrorB, function0, function2, function3, (Function2) objO4, composer, LocationMediaStoryError.$stable << 9, 0);
                composer.t();
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                composer.v(321978875);
                String string = gVar.getString(j.media_story_default_error_icon);
                String string2 = gVar.getString(j.media_story_default_error_icon);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                int iC = n.c(string, string2);
                long jD = k0.d(4294441980L);
                long jE = kotlin.Function0.e();
                String string3 = gVar.getString(j.media_story_default_error_description);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                vu.d.d((Modifier) null, new vu.e(iC, jD, 0L, jE, (String) null, 0L, 0L, string3, k0.d(4294180351L), 0L, (String) null, false, (Function0) null, 7796, (DefaultConstructorMarker) null), composer, vu.e.$stable << 3, 1);
                composer.t();
            } else {
                composer.v(321948898);
                composer.t();
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit U2(g gVar) {
        b bVar = gVar.listener;
        if (bVar != null) {
            bVar.B0();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit V2(g gVar, LocationMediaStory locationMediaStory, int i) {
        Intrinsics.checkNotNullParameter(locationMediaStory, "model");
        gVar.Q2().G(gVar.finderItem, locationMediaStory, i);
        b bVar = gVar.listener;
        if (bVar != null) {
            bVar.B0();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit W2(g gVar, LocationMediaStory locationMediaStory, int i) {
        Intrinsics.checkNotNullParameter(locationMediaStory, "model");
        gVar.Q2().I(gVar.finderItem, locationMediaStory, i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit X2(g gVar, LocationMediaStory locationMediaStory, int i) {
        Intrinsics.checkNotNullParameter(locationMediaStory, "model");
        gVar.Q2().H(gVar.finderItem, locationMediaStory, i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h Y2(g gVar) {
        gVar.R2();
        return (h) v1.c(gVar, (u1.c) null).a(h.class);
    }

    public final i<h> R2() {
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // uy.d
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        p.F(context instanceof s.b, "activity must implement " + s.b.class.getName(), new Object[0]);
        this.listener = (b) context;
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        b bVar = this.listener;
        if (bVar != null) {
            bVar.f1();
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(rx.h.mobile_order_home_media_story_fragment, container, false);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x004d  */
    public void onViewCreated(View view, Bundle savedInstanceState) {
        LocationMediaStoryModel parcelable;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Context context = getContext();
        if (context != null) {
            Object systemService = context.getSystemService("accessibility");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
            this.accessibilityManager = (AccessibilityManager) systemService;
        }
        m0<h.a> m0VarF = Q2().F();
        mv.a.a(this, m0VarF);
        m0VarF.observe(this, new a$e(new c()));
        if (Build.VERSION.SDK_INT >= 33) {
            Bundle arguments = getArguments();
            if (arguments != null) {
                parcelable = (LocationMediaStoryModel) arguments.getParcelable("mediaStory", LocationMediaStoryModel.class);
            } else {
                parcelable = null;
            }
        } else {
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                parcelable = arguments2.getParcelable("mediaStory");
            } else {
                parcelable = null;
            }
        }
        this.mediaStoryModel = parcelable;
        h hVarQ2 = Q2();
        LocationMediaStoryModel locationMediaStoryModel = this.mediaStoryModel;
        hVarQ2.E(locationMediaStoryModel != null ? locationMediaStoryModel.c() : null);
        view.findViewById(rx.f.mobile_order_media_story).setContent(v.c(1823796674, true, new Function2() { // from class: nz.b
            public final Object invoke(Object obj, Object obj2) {
                return g.T2(this.a, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
    }
}
