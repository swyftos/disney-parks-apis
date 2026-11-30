package com.disney.hkdlcore.views.maintenance;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import androidx.compose.foundation.layout.g3;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d0;
import androidx.compose.ui.Modifier;
import androidx.lifecycle.s;
import androidx.lifecycle.u1;
import bp.k;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.constants.CoreConstant;
import com.disney.hkdlcore.domain.entity.MaintenanceDomain;
import com.disney.hkdlcore.views.maintenance.entity.MaintenanceState;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import d.n;
import java.io.Serializable;
import k1.q0;
import k1.t;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import s1.v;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003¨\u0006\u000b"}, d2 = {"Lcom/disney/hkdlcore/views/maintenance/MaintenanceActivity;", "Ldagger/android/support/b;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", C4Constants.LogDomain.DEFAULT, "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "Companion", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nMaintenanceActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MaintenanceActivity.kt\ncom/disney/hkdlcore/views/maintenance/MaintenanceActivity\n+ 2 ViewModel.kt\nandroidx/lifecycle/viewmodel/compose/ViewModelKt__ViewModelKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,82:1\n68#2:83\n57#2,10:84\n1282#3,6:94\n1282#3,6:100\n*S KotlinDebug\n*F\n+ 1 MaintenanceActivity.kt\ncom/disney/hkdlcore/views/maintenance/MaintenanceActivity\n*L\n39#1:83\n39#1:84,10\n45#1:94,6\n66#1:100,6\n*E\n"})
public final class MaintenanceActivity extends dagger.android.support.b {
    public static final String KEY_MAINTENANCE_DOMAIN = "KEY_MAINTENANCE_DOMAIN";
    public static final String KEY_TITLE = "EXTRA_TITLE";
    public static final int $stable = 8;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0(MaintenanceDomain maintenanceDomain, String str, MaintenanceActivity maintenanceActivity, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(270809032, i, -1, "com.disney.hkdlcore.views.maintenance.MaintenanceActivity.onCreate.<anonymous> (MaintenanceActivity.kt:38)");
            }
            u1.c factory = MaintenanceViewModel.INSTANCE.getFactory();
            s sVarC = u5.b.a.c(composer, 6);
            if (sVarC == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            final MaintenanceViewModel maintenanceViewModel = (MaintenanceViewModel) u5.d.c(Reflection.getOrCreateKotlinClass(MaintenanceViewModel.class), sVarC, (String) null, factory, sVarC instanceof s ? sVarC.getDefaultViewModelCreationExtras() : t5.a.b.c, composer, 0, 0);
            maintenanceViewModel.setDomain(maintenanceDomain);
            maintenanceViewModel.setTitle(str);
            Unit unit = Unit.INSTANCE;
            boolean zR = composer.R(maintenanceViewModel) | composer.R(maintenanceActivity);
            Object objO = composer.O();
            if (zR || objO == Composer.a.a()) {
                objO = new MaintenanceActivity$onCreate$1$1$1(maintenanceViewModel, maintenanceActivity, null);
                composer.I(objO);
            }
            q0.g(unit, (Function2) objO, composer, 6);
            Modifier modifierF = g3.f(Modifier.a, BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
            MaintenanceState maintenanceState = (MaintenanceState) d0.a(maintenanceViewModel.getState(), (CoroutineContext) null, composer, 0, 1).getValue();
            String str2 = (String) d0.a(maintenanceViewModel.getTitle(), (CoroutineContext) null, composer, 0, 1).getValue();
            boolean zR2 = composer.R(maintenanceViewModel);
            Object objO2 = composer.O();
            if (zR2 || objO2 == Composer.a.a()) {
                objO2 = new Function0() { // from class: com.disney.hkdlcore.views.maintenance.b
                    public final Object invoke() {
                        return MaintenanceActivity.onCreate$lambda$0$1$0(maintenanceViewModel);
                    }
                };
                composer.I(objO2);
            }
            MaintenanceViewKt.MaintenanceView(modifierF, maintenanceState, str2, (Function0) objO2, composer, 6);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0$1$0(MaintenanceViewModel maintenanceViewModel) {
        maintenanceViewModel.close();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBackPressed() {
        try {
            Result.Companion companion = Result.Companion;
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(CoreConstant.HOME));
            startActivity(intent);
            finish();
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle savedInstanceState) {
        final MaintenanceDomain maintenanceDomain;
        super.onCreate(savedInstanceState);
        if (Build.VERSION.SDK_INT >= 33) {
            maintenanceDomain = (MaintenanceDomain) getIntent().getSerializableExtra(KEY_MAINTENANCE_DOMAIN, MaintenanceDomain.class);
        } else {
            Serializable serializableExtra = getIntent().getSerializableExtra(KEY_MAINTENANCE_DOMAIN);
            maintenanceDomain = serializableExtra instanceof MaintenanceDomain ? (MaintenanceDomain) serializableExtra : null;
        }
        k.e(this, false, 1, (Object) null);
        final String stringExtra = getIntent().getStringExtra(KEY_TITLE);
        n.b(this, (t) null, v.c(270809032, true, new Function2() { // from class: com.disney.hkdlcore.views.maintenance.a
            public final Object invoke(Object obj, Object obj2) {
                return MaintenanceActivity.onCreate$lambda$0(maintenanceDomain, stringExtra, this, (Composer) obj, ((Integer) obj2).intValue());
            }
        }), 1, (Object) null);
    }
}
