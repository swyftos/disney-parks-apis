package com.disney.wdpro.hawkeye.ui.hub.media_menu;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import androidx.lifecycle.s0;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facility.dto.ParkReservationModuleDTO;
import com.disney.wdpro.hawkeye.domain.HawkeyeHubGuest;
import com.disney.wdpro.hawkeye.ui.hub.media_menu.analytics.HawkeyeMediaTypeMenuAnalyticsData;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.view_commons.extensions.MATextViewExtensions;
import javax.inject.Inject;
import jv.l;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tu.q;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 =2\u00020\u00012\u00020\u0002:\u0002>?B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u001f\u0010\f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001a2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0005H\u0016¢\u0006\u0004\b \u0010\u0004R(\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010*\u001a\u00020)8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u0018\u00101\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u001b\u00107\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u001b\u0010<\u001a\u0002088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u00104\u001a\u0004\b:\u0010;¨\u0006@"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/HawkeyeMediaTypeMenuBottomSheet;", "Lcom/google/android/material/bottomsheet/b;", "Lcom/disney/wdpro/ma/view_commons/extensions/MATextViewExtensions;", "<init>", "()V", "", "initDependencyInjection", "initRecyclerView", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;", ParkReservationModuleDTO.GUEST_KEY, "Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/analytics/HawkeyeMediaTypeMenuAnalyticsData;", "analyticsData", "t0", "(Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/analytics/HawkeyeMediaTypeMenuAnalyticsData;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/i$a;", "state", "s0", "(Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/i$a;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/i;", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "r0", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/adater/b;", "menuItemsAdapter", "Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/adater/b;", "p0", "()Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/adater/b;", "setMenuItemsAdapter$hawkeye_ui_release", "(Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/adater/b;)V", "Ljv/l;", "binding", "Ljv/l;", "viewModel$delegate", "Lkotlin/Lazy;", "q0", "()Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/i;", "viewModel", "Lcom/disney/wdpro/hawkeye/ui/hub/party/a;", "mediaTypeSelectionViewModel$delegate", "o0", "()Lcom/disney/wdpro/hawkeye/ui/hub/party/a;", "mediaTypeSelectionViewModel", "Companion", "MediaTypeMenuArgs", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeMediaTypeMenuBottomSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMediaTypeMenuBottomSheet.kt\ncom/disney/wdpro/hawkeye/ui/hub/media_menu/HawkeyeMediaTypeMenuBottomSheet\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 4 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$1\n*L\n1#1,145:1\n1#2:146\n10#3,3:147\n13#3:151\n10#4:150\n*S KotlinDebug\n*F\n+ 1 HawkeyeMediaTypeMenuBottomSheet.kt\ncom/disney/wdpro/hawkeye/ui/hub/media_menu/HawkeyeMediaTypeMenuBottomSheet\n*L\n46#1:147,3\n46#1:151\n46#1:150\n*E\n"})
public final class HawkeyeMediaTypeMenuBottomSheet extends com.google.android.material.bottomsheet.b implements MATextViewExtensions {

    @NotNull
    private static final String ARGS_KEY = "ARGS_KEY";

    @NotNull
    public static final String TAG = "product_menu";

    @Nullable
    private l binding;

    @Inject
    public com.disney.wdpro.hawkeye.ui.hub.media_menu.adater.b menuItemsAdapter;

    @Inject
    public MAViewModelFactory<i> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.media_menu.d
        public final Object invoke() {
            return HawkeyeMediaTypeMenuBottomSheet.x0(this.a);
        }
    });

    /* JADX INFO: renamed from: mediaTypeSelectionViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mediaTypeSelectionViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.media_menu.e
        public final Object invoke() {
            return HawkeyeMediaTypeMenuBottomSheet.w0(this.a);
        }
    });

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0014\u0010\nJ\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/HawkeyeMediaTypeMenuBottomSheet$MediaTypeMenuArgs;", "Landroid/os/Parcelable;", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;", ParkReservationModuleDTO.GUEST_KEY, "Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/analytics/HawkeyeMediaTypeMenuAnalyticsData;", "analyticsData", "<init>", "(Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/analytics/HawkeyeMediaTypeMenuAnalyticsData;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;", "b", "()Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;", "Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/analytics/HawkeyeMediaTypeMenuAnalyticsData;", "a", "()Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/analytics/HawkeyeMediaTypeMenuAnalyticsData;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MediaTypeMenuArgs implements Parcelable {

        @NotNull
        private final HawkeyeMediaTypeMenuAnalyticsData analyticsData;

        @NotNull
        private final HawkeyeHubGuest guest;

        @NotNull
        public static final Parcelable.Creator<MediaTypeMenuArgs> CREATOR = new a();
        public static final int $stable = 8;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<MediaTypeMenuArgs> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final MediaTypeMenuArgs createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new MediaTypeMenuArgs(parcel.readParcelable(MediaTypeMenuArgs.class.getClassLoader()), HawkeyeMediaTypeMenuAnalyticsData.CREATOR.createFromParcel(parcel));
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final MediaTypeMenuArgs[] newArray(int i) {
                return new MediaTypeMenuArgs[i];
            }
        }

        public MediaTypeMenuArgs(@NotNull HawkeyeHubGuest hawkeyeHubGuest, @NotNull HawkeyeMediaTypeMenuAnalyticsData hawkeyeMediaTypeMenuAnalyticsData) {
            Intrinsics.checkNotNullParameter(hawkeyeHubGuest, ParkReservationModuleDTO.GUEST_KEY);
            Intrinsics.checkNotNullParameter(hawkeyeMediaTypeMenuAnalyticsData, "analyticsData");
            this.guest = hawkeyeHubGuest;
            this.analyticsData = hawkeyeMediaTypeMenuAnalyticsData;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final HawkeyeMediaTypeMenuAnalyticsData getAnalyticsData() {
            return this.analyticsData;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final HawkeyeHubGuest getGuest() {
            return this.guest;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MediaTypeMenuArgs)) {
                return false;
            }
            MediaTypeMenuArgs mediaTypeMenuArgs = (MediaTypeMenuArgs) other;
            return Intrinsics.areEqual(this.guest, mediaTypeMenuArgs.guest) && Intrinsics.areEqual(this.analyticsData, mediaTypeMenuArgs.analyticsData);
        }

        public int hashCode() {
            return (this.guest.hashCode() * 31) + this.analyticsData.hashCode();
        }

        @NotNull
        public String toString() {
            return "MediaTypeMenuArgs(guest=" + this.guest + ", analyticsData=" + this.analyticsData + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeParcelable(this.guest, flags);
            this.analyticsData.writeToParcel(dest, flags);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.media_menu.HawkeyeMediaTypeMenuBottomSheet$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/HawkeyeMediaTypeMenuBottomSheet$a;", "", "<init>", "()V", "Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/HawkeyeMediaTypeMenuBottomSheet$MediaTypeMenuArgs;", "navArgs", "Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/HawkeyeMediaTypeMenuBottomSheet;", "a", "(Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/HawkeyeMediaTypeMenuBottomSheet$MediaTypeMenuArgs;)Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/HawkeyeMediaTypeMenuBottomSheet;", "", HawkeyeMediaTypeMenuBottomSheet.ARGS_KEY, "Ljava/lang/String;", "TAG", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nHawkeyeMediaTypeMenuBottomSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMediaTypeMenuBottomSheet.kt\ncom/disney/wdpro/hawkeye/ui/hub/media_menu/HawkeyeMediaTypeMenuBottomSheet$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,145:1\n1#2:146\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final HawkeyeMediaTypeMenuBottomSheet a(@NotNull MediaTypeMenuArgs navArgs) {
            Intrinsics.checkNotNullParameter(navArgs, "navArgs");
            HawkeyeMediaTypeMenuBottomSheet hawkeyeMediaTypeMenuBottomSheet = new HawkeyeMediaTypeMenuBottomSheet();
            Bundle bundle = new Bundle();
            bundle.putParcelable(HawkeyeMediaTypeMenuBottomSheet.ARGS_KEY, navArgs);
            hawkeyeMediaTypeMenuBottomSheet.setArguments(bundle);
            return hawkeyeMediaTypeMenuBottomSheet;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/disney/wdpro/hawkeye/ui/hub/media_menu/HawkeyeMediaTypeMenuBottomSheet$b", "Landroid/view/View$AccessibilityDelegate;", "Landroid/view/View;", "host", "Landroid/view/accessibility/AccessibilityNodeInfo;", "info", "", "onInitializeAccessibilityNodeInfo", "(Landroid/view/View;Landroid/view/accessibility/AccessibilityNodeInfo;)V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends View.AccessibilityDelegate {
        final /* synthetic */ i.a $state;
        final /* synthetic */ HawkeyeMediaTypeMenuBottomSheet this$0;

        b(i.a aVar, HawkeyeMediaTypeMenuBottomSheet hawkeyeMediaTypeMenuBottomSheet) {
            this.$state = aVar;
            this.this$0 = hawkeyeMediaTypeMenuBottomSheet;
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
            TextView textView;
            TextView textView2;
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(info, "info");
            info.setContentDescription(((i.a.Loaded) this.$state).getGuestName().getAccessibilityText());
            l lVar = this.this$0.binding;
            if (lVar != null && (textView2 = lVar.guestNameTextView) != null) {
                textView2.setText(((i.a.Loaded) this.$state).getGuestName().getText());
            }
            l lVar2 = this.this$0.binding;
            if (lVar2 != null && (textView = lVar2.guestNameTextView) != null) {
                textView.setAccessibilityDelegate(null);
            }
            super.onInitializeAccessibilityNodeInfo(host, info);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class c implements s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        c(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.function;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.function.invoke(obj);
        }
    }

    private final void initDependencyInjection() {
        com.disney.wdpro.hawkeye.ui.di.c activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.hawkeye.ui.di.HawkeyeMagicBandsAndMoreSubcomponentProvider");
        activity.w0().i().a(this);
    }

    private final void initRecyclerView() {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        l lVar = this.binding;
        if (lVar != null && (recyclerView3 = lVar.guestMediaRecyclerView) != null) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            recyclerView3.addItemDecoration(new com.disney.wdpro.hawkeye.ui.hub.media_menu.adater.d(contextRequireContext));
        }
        l lVar2 = this.binding;
        if (lVar2 != null && (recyclerView2 = lVar2.guestMediaRecyclerView) != null) {
            recyclerView2.setAdapter(p0());
        }
        l lVar3 = this.binding;
        if (lVar3 == null || (recyclerView = lVar3.guestMediaRecyclerView) == null) {
            return;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
    }

    private final com.disney.wdpro.hawkeye.ui.hub.party.a o0() {
        return (com.disney.wdpro.hawkeye.ui.hub.party.a) this.mediaTypeSelectionViewModel.getValue();
    }

    private final i q0() {
        return (i) this.viewModel.getValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void s0(i.a state) throws NoWhenBranchMatchedException {
        TextView textView;
        TextView textView2;
        if (!(state instanceof i.a.Loaded)) {
            if (!Intrinsics.areEqual(state, i.a.C0073a.INSTANCE) && state != null) {
                throw new NoWhenBranchMatchedException();
            }
            return;
        }
        l lVar = this.binding;
        if (lVar != null && (textView2 = lVar.guestNameTextView) != null) {
            setTextAndContentDescription(textView2, ((i.a.Loaded) state).getGuestName());
        }
        l lVar2 = this.binding;
        if (lVar2 != null && (textView = lVar2.guestNameTextView) != null) {
            textView.setAccessibilityDelegate(new b(state, this));
        }
        p0().e0(((i.a.Loaded) state).b());
    }

    private final void t0(HawkeyeHubGuest guest, HawkeyeMediaTypeMenuAnalyticsData analyticsData) {
        q0().s().observe(this, new c(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.media_menu.b
            public final Object invoke(Object obj) {
                return HawkeyeMediaTypeMenuBottomSheet.u0(this.a, (i.SelectionData) obj);
            }
        }));
        q0().t().observe(this, new s0() { // from class: com.disney.wdpro.hawkeye.ui.hub.media_menu.c
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void onChanged(Object obj) throws NoWhenBranchMatchedException {
                HawkeyeMediaTypeMenuBottomSheet.v0(this.a, (i.a) obj);
            }
        });
        q0().u(guest, analyticsData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u0(HawkeyeMediaTypeMenuBottomSheet hawkeyeMediaTypeMenuBottomSheet, i.SelectionData bVar) {
        hawkeyeMediaTypeMenuBottomSheet.dismiss();
        hawkeyeMediaTypeMenuBottomSheet.o0().s(bVar.getGuest(), bVar.getProductTypeId(), bVar.getIsMediaLinked());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void v0(HawkeyeMediaTypeMenuBottomSheet hawkeyeMediaTypeMenuBottomSheet, i.a aVar) throws NoWhenBranchMatchedException {
        hawkeyeMediaTypeMenuBottomSheet.s0(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.disney.wdpro.hawkeye.ui.hub.party.a w0(HawkeyeMediaTypeMenuBottomSheet hawkeyeMediaTypeMenuBottomSheet) {
        return (com.disney.wdpro.hawkeye.ui.hub.party.a) v1.e(hawkeyeMediaTypeMenuBottomSheet.requireActivity()).a(com.disney.wdpro.hawkeye.ui.hub.party.a.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i x0(HawkeyeMediaTypeMenuBottomSheet hawkeyeMediaTypeMenuBottomSheet) {
        return (i) v1.d(hawkeyeMediaTypeMenuBottomSheet, hawkeyeMediaTypeMenuBottomSheet.r0()).a(i.class);
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super/*androidx.fragment.app.l*/.onCreate(savedInstanceState);
        setStyle(0, q.HawkeyeMediaTypeBottomSheetTheme);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        l lVarC = l.c(inflater, container, false);
        this.binding = lVarC;
        if (lVarC != null) {
            return lVarC.b();
        }
        return null;
    }

    public void onResume() {
        super/*androidx.fragment.app.Fragment*/.onResume();
        View view = getView();
        ViewParent parent = view != null ? view.getParent() : null;
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.setBackground(new ColorDrawable(0));
        }
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        MediaTypeMenuArgs mediaTypeMenuArgs;
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            if (!arguments.containsKey(ARGS_KEY)) {
                arguments = null;
            }
            if (arguments == null || (mediaTypeMenuArgs = (MediaTypeMenuArgs) arguments.getParcelable(ARGS_KEY)) == null) {
                return;
            }
            initDependencyInjection();
            initRecyclerView();
            t0(mediaTypeMenuArgs.getGuest(), mediaTypeMenuArgs.getAnalyticsData());
        }
    }

    @NotNull
    public final com.disney.wdpro.hawkeye.ui.hub.media_menu.adater.b p0() {
        com.disney.wdpro.hawkeye.ui.hub.media_menu.adater.b bVar = this.menuItemsAdapter;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("menuItemsAdapter");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<i> r0() {
        MAViewModelFactory<i> mAViewModelFactory = this.viewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }
}
