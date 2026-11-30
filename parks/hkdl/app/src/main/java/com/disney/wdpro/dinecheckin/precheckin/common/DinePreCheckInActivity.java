package com.disney.wdpro.dinecheckin.precheckin.common;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import androidx.navigation.b;
import androidx.navigation.n0;
import androidx.navigation.o1;
import com.disney.wdpro.dinecheckin.checkin.a;
import com.disney.wdpro.dinecheckin.precheckin.common.DinePreCheckInActivity;
import com.disney.wdpro.dinecheckin.precheckin.locationservices.PreCheckInLocationServicesFragment;
import com.disney.wdpro.service.model.dining.DiningItem;
import gq.e;
import java.io.Serializable;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import op.f;
import pu.i;
import qq.d;
import uq.c;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 $2\u00020\u00012\u00020\u0002:\u0001%B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0012\u0010\rJ\u000f\u0010\u0013\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0004R\u0016\u0010\u0015\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001c\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR(\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00170\u001d8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006&"}, d2 = {"Lcom/disney/wdpro/dinecheckin/precheckin/common/DinePreCheckInActivity;", "Lcom/disney/wdpro/dinecheckin/checkin/a;", "", "<init>", "()V", "", "Y1", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "i2", "()Ljava/lang/String;", "g2", "Ljava/io/Serializable;", "f2", "()Ljava/io/Serializable;", "j2", "onBackPressed", "", "isLocationCheckOnly", "Z", "Lqq/d;", "activityViewModel$delegate", "Lkotlin/Lazy;", "Z1", "()Lqq/d;", "activityViewModel", "Lpu/i;", "activityViewModelFactory", "Lpu/i;", "c2", "()Lpu/i;", "setActivityViewModelFactory$dinecheckin_release", "(Lpu/i;)V", "Companion", "a", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDinePreCheckInActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DinePreCheckInActivity.kt\ncom/disney/wdpro/dinecheckin/precheckin/common/DinePreCheckInActivity\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$2\n*L\n1#1,148:1\n19#2,3:149\n22#2:153\n19#3:152\n*S KotlinDebug\n*F\n+ 1 DinePreCheckInActivity.kt\ncom/disney/wdpro/dinecheckin/precheckin/common/DinePreCheckInActivity\n*L\n39#1:149,3\n39#1:153\n39#1:152\n*E\n"})
public final class DinePreCheckInActivity extends a {

    /* JADX INFO: renamed from: activityViewModel$delegate, reason: from kotlin metadata */
    private final Lazy activityViewModel = e.c(new Function0() { // from class: qq.c
        public final Object invoke() {
            return DinePreCheckInActivity.W1(this.a);
        }
    });
    private boolean isLocationCheckOnly;
    public static final int $stable = 8;

    /* JADX INFO: Access modifiers changed from: private */
    public static final d W1(DinePreCheckInActivity dinePreCheckInActivity) {
        dinePreCheckInActivity.c2();
        return (d) v1.d(dinePreCheckInActivity, (u1.c) null).a(d.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Y1() {
        n0 n0VarA = b.a(this, op.d.pre_check_in_nav_host_fragment);
        o1 o1VarB = n0VarA.y().b(f.pre_check_in_navigation);
        boolean booleanExtra = getIntent().getBooleanExtra("CHECK_IN_LOCATION_CHECK_ONLY_FLAG", false);
        this.isLocationCheckOnly = booleanExtra;
        if (!booleanExtra) {
            o1VarB.W(op.d.dinePreCheckInLoadingFragment);
            n0VarA.e0(o1VarB);
            return;
        }
        DiningItem serializableExtra = getIntent().getSerializableExtra("CHECK_IN_DINING_ITEM_KEY");
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.disney.wdpro.service.model.dining.DiningItem");
        DiningItem diningItem = serializableExtra;
        String stringExtra = getIntent().getStringExtra("CHECK_IN_LOCATION_PERMISSION_TITLE_KEY");
        if (stringExtra == null) {
            P1();
            throw null;
        }
        String stringExtra2 = getIntent().getStringExtra("CHECK_IN_LOCATION_PERMISSION_SUBTITLE_KEY");
        if (stringExtra2 == null) {
            P1();
            throw null;
        }
        String stringExtra3 = getIntent().getStringExtra("CHECK_IN_LOCATION_PERMISSION_HEADER_TITLE_KEY");
        if (stringExtra3 == null) {
            P1();
            throw null;
        }
        o1VarB.W(op.d.dinePreCheckInLocationServicesFragment);
        n0VarA.f0(o1VarB, new c.a(diningItem, stringExtra, stringExtra2, stringExtra3, rq.a.MOBILE_APP).a().f());
    }

    private final d Z1() {
        return (d) this.activityViewModel.getValue();
    }

    public final i<d> c2() {
        Intrinsics.throwUninitializedPropertyAccessException("activityViewModelFactory");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Serializable f2() {
        return getIntent().getSerializableExtra("CHECK_IN_ENTRY_POINT_KEY");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String g2() {
        return getIntent().getStringExtra("CHECK_IN_FACILITY_ID_KEY");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String i2() {
        return getIntent().getStringExtra("CHECK_IN_RESERVATION_ID_KEY");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String j2() {
        return getIntent().getStringExtra("CHECK_IN_VERSION_KEY");
    }

    public void onBackPressed() {
        FragmentManager childFragmentManager;
        List listE0;
        if (gq.a.a(this)) {
            return;
        }
        Fragment fragment = (Fragment) getSupportFragmentManager().E0().get(0);
        Fragment fragment2 = (fragment == null || (childFragmentManager = fragment.getChildFragmentManager()) == null || (listE0 = childFragmentManager.E0()) == null) ? null : (Fragment) listE0.get(0);
        if (fragment2 != null && (fragment2 instanceof PreCheckInLocationServicesFragment)) {
            Z1().onBackPressed();
        }
        super.onBackPressed();
    }

    @Override // com.disney.wdpro.dinecheckin.checkin.a
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(op.e.pre_check_in_activity_layout);
        Y1();
    }
}
