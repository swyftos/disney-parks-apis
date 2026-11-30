package com.disney.wdpro.android.mdx.activities.myplans;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.android.mdx.fragments.add_guest.AddAGuestActivity;
import com.disney.wdpro.android.mdx.models.DetailViewModel;
import com.disney.wdpro.commons.d;
import com.disney.wdpro.support.anim.e;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.google.android.material.appbar.AppBarLayout;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001b2\u00020\u00012\u00020\u0002:\u0001\u001cB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0012\u001a\u00020\u00052\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0019\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/android/mdx/activities/myplans/ChangePartyActivity;", "Lkl/a;", "Lcom/disney/wdpro/android/mdx/fragments/my_plans/non_bookable_detail/b$a;", "<init>", "()V", C4Constants.LogDomain.DEFAULT, "r1", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", C4Constants.LogDomain.DEFAULT, "overlapToolbar", "()Z", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "selectedMembers", "hasNewAddedGuests", "n", "(Ljava/util/List;Z)V", "Landroidx/fragment/app/Fragment;", "fragment", "h", "(Landroidx/fragment/app/Fragment;)V", "Lcom/disney/wdpro/android/mdx/models/DetailViewModel;", "detailViewModel", "Lcom/disney/wdpro/android/mdx/models/DetailViewModel;", "Companion", "a", "wdw-bundle-8.26.1-unsigned_20261022.2_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nChangePartyActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChangePartyActivity.kt\ncom/disney/wdpro/android/mdx/activities/myplans/ChangePartyActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,81:1\n1#2:82\n*E\n"})
public final class ChangePartyActivity extends kl.a implements com.disney.wdpro.android.mdx.fragments.my_plans.non_bookable_detail.b.a {
    private DetailViewModel detailViewModel;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    public static final int CHANGE_PARTY_REQUEST_CODE = C4Constants.WebSocketError.GOING_AWAY;

    @JvmField
    @NotNull
    public static final String SELECTED_MEMBERS_EXTRA = "changePartySelectedMembersExtra";

    @NotNull
    private static final String DETAIL_VIEW_MODEL_EXTRA = "changePartyDetailViewModelExtra";

    /* JADX INFO: renamed from: com.disney.wdpro.android.mdx.activities.myplans.ChangePartyActivity$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0006X\u0087D¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0006X\u0087D¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/android/mdx/activities/myplans/ChangePartyActivity$a;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lcom/disney/wdpro/android/mdx/models/DetailViewModel;", "detailViewModel", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Lcom/disney/wdpro/android/mdx/models/DetailViewModel;)Landroid/content/Intent;", C4Constants.LogDomain.DEFAULT, "CHANGE_PARTY_REQUEST_CODE", "I", C4Constants.LogDomain.DEFAULT, "SELECTED_MEMBERS_EXTRA", "Ljava/lang/String;", "DETAIL_VIEW_MODEL_EXTRA", "wdw-bundle-8.26.1-unsigned_20261022.2_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Intent a(@NotNull Context context, @NotNull DetailViewModel detailViewModel) {
            Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
            Intrinsics.checkNotNullParameter(detailViewModel, "detailViewModel");
            Intent intent = new Intent(context, (Class<?>) ChangePartyActivity.class);
            intent.putExtra(ChangePartyActivity.DETAIL_VIEW_MODEL_EXTRA, (Serializable) detailViewModel);
            return intent;
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent q1(@NotNull Context context, @NotNull DetailViewModel detailViewModel) {
        return INSTANCE.a(context, detailViewModel);
    }

    private final void r1() {
        SnowballHeader snowballHeader = getSnowballHeader();
        ViewGroup.LayoutParams layoutParams = snowballHeader != null ? snowballHeader.getLayoutParams() : null;
        AppBarLayout.e eVar = layoutParams instanceof AppBarLayout.e ? (AppBarLayout.e) layoutParams : null;
        if (eVar != null) {
            eVar.g(5);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void h(@Nullable Fragment fragment) {
        ((d) this).navigator.w(AddAGuestActivity.q1(this)).r(fragment).v(C4Constants.WebSocketError.NORMAL).withAnimations(new e()).navigate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void n(@Nullable List<String> selectedMembers, boolean hasNewAddedGuests) {
        Intent intent = new Intent();
        intent.putStringArrayListExtra(SELECTED_MEMBERS_EXTRA, selectedMembers != null ? new ArrayList<>(selectedMembers) : null);
        setResult(-1, intent);
        finish();
        overridePendingTransition(h80.a.do_nothing, h80.a.slide_out);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kl.a
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        Bundle extras;
        DetailViewModel serializable;
        super.onCreate(savedInstanceState);
        r1();
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null || (serializable = extras.getSerializable(DETAIL_VIEW_MODEL_EXTRA)) == null) {
            return;
        }
        DetailViewModel detailViewModel = serializable;
        this.detailViewModel = detailViewModel;
        com.disney.wdpro.android.mdx.fragments.my_plans.non_bookable_detail.b bVarM0 = com.disney.wdpro.android.mdx.fragments.my_plans.non_bookable_detail.b.m0(detailViewModel);
        if (bVarM0 != null) {
            o1(bVarM0);
        }
    }

    protected boolean overlapToolbar() {
        return true;
    }
}
