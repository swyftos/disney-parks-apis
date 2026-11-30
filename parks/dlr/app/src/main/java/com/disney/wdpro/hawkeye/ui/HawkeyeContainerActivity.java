package com.disney.wdpro.hawkeye.ui;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import android.widget.RelativeLayout;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.hawkeye.ui.HawkeyeContainerActivity;
import com.disney.wdpro.hawkeye.ui.common.PlusButtonIconView;
import com.disney.wdpro.hawkeye.ui.di.c;
import com.disney.wdpro.hawkeye.ui.di.k;
import com.disney.wdpro.hawkeye.ui.di.l;
import com.disney.wdpro.hawkeye.ui.hub.container.dlr.b;
import com.disney.wdpro.support.activities.f;
import com.disney.wdpro.support.widget.SnowballHeader;
import gu.h;
import gu.m;
import gu.p;
import gv.a;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pu.HawkeyeHeaderIconModel;
import xu.e;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 72\u00020\u00012\u00020\u00022\u00020\u0003:\u000289B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\u0011\u0010\u0005J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001d\u0010\u0005R\"\u0010\u001f\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R\u001b\u0010-\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001b\u00100\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010*\u001a\u0004\b/\u0010\u0014R\u0018\u00102\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00106\u001a\u00020%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u00105¨\u0006:"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/HawkeyeContainerActivity;", "Lcom/disney/wdpro/support/activities/f;", "Lgv/a;", "Lcom/disney/wdpro/hawkeye/ui/di/c;", "<init>", "()V", "", "d0", "startFlow", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lpu/a;", "headerIcon", "a0", "(Lpu/a;)V", "onBackPressed", "", "getLayoutResourceId", "()I", "", "title", "w", "(Ljava/lang/String;)V", "Landroid/view/View;", "view", "showHeaderRightView", "(Landroid/view/View;)V", "removeRightView", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/commons/n;", "getParkAppConfiguration", "()Lcom/disney/wdpro/commons/n;", "setParkAppConfiguration", "(Lcom/disney/wdpro/commons/n;)V", "Lxu/e;", "_uiSubComponent", "Lxu/e;", "Lr70/a;", "backIconDrawable$delegate", "Lkotlin/Lazy;", "getBackIconDrawable", "()Lr70/a;", "backIconDrawable", "navigationIconColor$delegate", "getNavigationIconColor", "navigationIconColor", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "snowballHeaderFoundation", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "v", "()Lxu/e;", "magicBandsAndMoreSubcomponent", "Companion", "ManageParams", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeContainerActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeContainerActivity.kt\ncom/disney/wdpro/hawkeye/ui/HawkeyeContainerActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,172:1\n808#2,11:173\n1869#2,2:184\n*S KotlinDebug\n*F\n+ 1 HawkeyeContainerActivity.kt\ncom/disney/wdpro/hawkeye/ui/HawkeyeContainerActivity\n*L\n90#1:173,11\n90#1:184,2\n*E\n"})
public final class HawkeyeContainerActivity extends f implements a, c {

    @NotNull
    public static final String MANAGE_PARAM = "MANAGE_PARAM";

    @NotNull
    public static final String NAVIGATION_PARAM = "NAVIGATION_PARAM";
    private e _uiSubComponent;

    /* JADX INFO: renamed from: backIconDrawable$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy backIconDrawable = LazyKt.lazy(new Function0() { // from class: gu.a
        public final Object invoke() {
            return HawkeyeContainerActivity.c0(this.a);
        }
    });

    /* JADX INFO: renamed from: navigationIconColor$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy navigationIconColor = LazyKt.lazy(new Function0() { // from class: gu.b
        public final Object invoke() {
            return Integer.valueOf(HawkeyeContainerActivity.e0(this.a));
        }
    });

    @Inject
    public n parkAppConfiguration;

    @Nullable
    private SnowballHeader snowballHeaderFoundation;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0013\u0010\nJ\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u0012R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001b\u0010\u0012R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001c\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/HawkeyeContainerActivity$ManageParams;", "Landroid/os/Parcelable;", "", "guestId", "category", "publicId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getGuestId", "a", "b", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ManageParams implements Parcelable {

        @Nullable
        private final String category;

        @Nullable
        private final String guestId;

        @Nullable
        private final String publicId;

        @NotNull
        public static final Parcelable.Creator<ManageParams> CREATOR = new a();
        public static final int $stable = 8;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<ManageParams> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ManageParams createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new ManageParams(parcel.readString(), parcel.readString(), parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ManageParams[] newArray(int i) {
                return new ManageParams[i];
            }
        }

        public ManageParams(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            this.guestId = str;
            this.category = str2;
            this.publicId = str3;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getCategory() {
            return this.category;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getPublicId() {
            return this.publicId;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ManageParams)) {
                return false;
            }
            ManageParams manageParams = (ManageParams) other;
            return Intrinsics.areEqual(this.guestId, manageParams.guestId) && Intrinsics.areEqual(this.category, manageParams.category) && Intrinsics.areEqual(this.publicId, manageParams.publicId);
        }

        @Nullable
        public final String getGuestId() {
            return this.guestId;
        }

        public int hashCode() {
            String str = this.guestId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.category;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.publicId;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ManageParams(guestId=" + this.guestId + ", category=" + this.category + ", publicId=" + this.publicId + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.guestId);
            dest.writeString(this.category);
            dest.writeString(this.publicId);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.HawkeyeContainerActivity$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u000bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/HawkeyeContainerActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/hawkeye/ui/HawkeyeContainerActivity$a$a;", "goToManageScreen", "Lcom/disney/wdpro/hawkeye/ui/HawkeyeContainerActivity$ManageParams;", "manageParams", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "a", "(Landroid/content/Context;Lcom/disney/wdpro/hawkeye/ui/HawkeyeContainerActivity$a$a;Lcom/disney/wdpro/hawkeye/ui/HawkeyeContainerActivity$ManageParams;)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "", HawkeyeContainerActivity.NAVIGATION_PARAM, "Ljava/lang/String;", HawkeyeContainerActivity.MANAGE_PARAM, "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.HawkeyeContainerActivity$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/HawkeyeContainerActivity$a$a;", "", "<init>", "(Ljava/lang/String;I)V", "NAVIGATE_TO_MANAGE_DETAILS", "NAVIGATE_TO_MAGIC_BAND_AND_MORE", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public enum EnumC0002a {
            NAVIGATE_TO_MANAGE_DETAILS,
            NAVIGATE_TO_MAGIC_BAND_AND_MORE;

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

            @NotNull
            public static EnumEntries<EnumC0002a> getEntries() {
                return $ENTRIES;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ IntentNavigationEntry b(Companion companion, Context context, EnumC0002a enumC0002a, ManageParams manageParams, int i, Object obj) {
            if ((i & 4) != 0) {
                manageParams = null;
            }
            return companion.a(context, enumC0002a, manageParams);
        }

        @NotNull
        public final IntentNavigationEntry a(@NotNull Context context, @NotNull EnumC0002a goToManageScreen, @Nullable ManageParams manageParams) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(goToManageScreen, "goToManageScreen");
            Intent intent = new Intent(context, (Class<?>) HawkeyeContainerActivity.class);
            intent.putExtra("aligator_extra_activity_type", (Serializable) d.FOUNDATION);
            intent.putExtra(HawkeyeContainerActivity.NAVIGATION_PARAM, goToManageScreen);
            if (manageParams != null) {
                intent.putExtra(HawkeyeContainerActivity.MANAGE_PARAM, manageParams);
            }
            IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(intent).withLoginCheck().q().withAnimations(new com.disney.wdpro.support.anim.c()).m();
            Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
            return intentNavigationEntryM;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b0(HawkeyeHeaderIconModel hawkeyeHeaderIconModel, View view) {
        hawkeyeHeaderIconModel.b().invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final r70.a c0(HawkeyeContainerActivity hawkeyeContainerActivity) {
        return new r70.a(hawkeyeContainerActivity, 0, p.hawkeye_peptacia_icon_back_arrow, hawkeyeContainerActivity.getResources().getInteger(m.hawkeye_close_icon_size), (Integer) null, 18, (DefaultConstructorMarker) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void d0() {
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.hawkeye.ui.di.HawkeyeUiSubComponentProvider");
        k kVarH = ((l) application).h();
        com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.d) this).navigator;
        Intrinsics.checkNotNullExpressionValue(cVar, "navigator");
        e eVarE = kVarH.e(new xu.a(cVar, this));
        this._uiSubComponent = eVarE;
        if (eVarE == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_uiSubComponent");
            eVarE = null;
        }
        eVarE.j(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final int e0(HawkeyeContainerActivity hawkeyeContainerActivity) {
        return hawkeyeContainerActivity.getColor(h.hyperion_color_blue_700);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void startFlow() {
        Serializable serializableExtra = getIntent().getSerializableExtra(NAVIGATION_PARAM);
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.disney.wdpro.hawkeye.ui.HawkeyeContainerActivity.Companion.NavigationScreen");
        Companion.EnumC0002a enumC0002a = (Companion.EnumC0002a) serializableExtra;
        ((com.disney.wdpro.commons.d) this).navigator.o(Intrinsics.areEqual(getParkAppConfiguration().h(), "WDW") ? com.disney.wdpro.hawkeye.ui.hub.container.c.Companion.a((ManageParams) getIntent().getParcelableExtra(MANAGE_PARAM), enumC0002a) : b.Companion.a(enumC0002a));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View, com.disney.wdpro.hawkeye.ui.common.PlusButtonIconView] */
    public final void a0(@NotNull final HawkeyeHeaderIconModel headerIcon) {
        Intrinsics.checkNotNullParameter(headerIcon, "headerIcon");
        ?? plusButtonIconView = new PlusButtonIconView(this, null, 0, 6, null);
        String accessibilityDescription = headerIcon.getAccessibilityDescription();
        Context context = plusButtonIconView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        plusButtonIconView.setUpView(new PlusButtonIconView.Config(new r70.a(context, gu.k.peptasia, headerIcon.getPeptasiaString(), plusButtonIconView.getResources().getInteger(m.hawkeye_add_magic_bands_icon_size), (Integer) null, 16, (DefaultConstructorMarker) null), accessibilityDescription, new View.OnClickListener() { // from class: gu.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HawkeyeContainerActivity.b0(headerIcon, view);
            }
        }));
        showHeaderRightView(plusButtonIconView);
    }

    public int getLayoutResourceId() {
        return gu.n.hawkeye_activity_foundation;
    }

    @NotNull
    public final n getParkAppConfiguration() {
        n nVar = this.parkAppConfiguration;
        if (nVar != null) {
            return nVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("parkAppConfiguration");
        return null;
    }

    @Deprecated(message = "Deprecated in Java")
    public void onBackPressed() {
        List listE0 = getSupportFragmentManager().E0();
        Intrinsics.checkNotNullExpressionValue(listE0, "getFragments(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : listE0) {
            if (obj instanceof gu.f) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((gu.f) it.next()).onBackPressed();
        }
        super.onBackPressed();
    }

    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.snowballHeaderFoundation = findViewById(gu.l.toolbar);
        d0();
        startFlow();
    }

    @Override // gv.a
    public void removeRightView() {
        RelativeLayout rightViewContainer;
        SnowballHeader snowballHeader = this.snowballHeaderFoundation;
        if (snowballHeader == null || (rightViewContainer = snowballHeader.getRightViewContainer()) == null) {
            return;
        }
        rightViewContainer.removeAllViews();
    }

    public void showHeaderRightView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        SnowballHeader snowballHeader = this.snowballHeaderFoundation;
        if (snowballHeader != null) {
            removeRightView();
            snowballHeader.addRightView(view);
        }
    }

    @Override // com.disney.wdpro.hawkeye.ui.di.c
    @NotNull
    public e v() {
        e eVar = this._uiSubComponent;
        if (eVar != null) {
            return eVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("_uiSubComponent");
        return null;
    }

    @Override // gv.a
    public void w(@NotNull String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        SnowballHeader snowballHeader = this.snowballHeaderFoundation;
        if (snowballHeader != null) {
            snowballHeader.setHeaderTitle(title);
        }
    }
}
