package com.disney.wdpro.hawkeye.ui.hub.manage;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import com.disney.wdpro.commercecheckout.ui.mvp.presenters.CouchbaseResourceConstants;
import com.disney.wdpro.hawkeye.domain.HawkeyeHubGuest;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ww.HawkeyeDefaultMedia;
import ww.HawkeyeManageViewGuestSelection;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0001\u0018\u00002\u00020\u0001:\u000289B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0003J\u0015\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00070\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001bR\"\u0010 \u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010&\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010!\u001a\u0004\b'\u0010#\"\u0004\b(\u0010%R\u0018\u0010*\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020,0\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010\u001bR\u0017\u00101\u001a\b\u0012\u0004\u0012\u00020\u00190.8F¢\u0006\u0006\u001a\u0004\b/\u00100R\u0017\u00103\u001a\b\u0012\u0004\u0012\u00020\u001c0.8F¢\u0006\u0006\u001a\u0004\b2\u00100R\u0017\u00105\u001a\b\u0012\u0004\u0012\u00020\u00070.8F¢\u0006\u0006\u001a\u0004\b4\u00100R\u001a\u00107\u001a\b\u0012\u0004\u0012\u00020,0.8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b6\u00100¨\u0006:"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/l;", "Landroidx/lifecycle/r1;", "<init>", "()V", "", hy.c.GUEST_ID, hy.c.PUBLIC_ID, "Lpu/b;", hy.c.CATEGORY, "", "x", "(Ljava/lang/String;Ljava/lang/String;Lpu/b;)V", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;", "newGuest", "y", "(Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;)V", "z", hy.c.MEDIA_TYPE, "D", "(Lpu/b;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/l$b;", "getProductsState", "A", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/l$b;)V", "Landroidx/lifecycle/r0;", "Lww/d;", "_guestSelectionLiveData", "Landroidx/lifecycle/r0;", "", "_updateViewPagerContentLiveData", "_selectedMediaTypeLiveData", "", "numberOfUsers", "I", "t", "()I", "B", "(I)V", "positionOfUser", "u", "C", "Lww/b;", "defaultSelectedMedia", "Lww/b;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/l$a;", "_manageDetailsUiStateLiveData", "Landroidx/lifecycle/m0;", "r", "()Landroidx/lifecycle/m0;", "guestSelectionLiveData", "w", "updateViewPagerContentLiveData", "v", "selectedMediaTypeLiveData", "s", "manageDetailsUiStateLiveData", "a", "b", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class l extends r1 {
    public static final int $stable = 8;

    @Nullable
    private HawkeyeDefaultMedia defaultSelectedMedia;

    @NotNull
    private final r0<HawkeyeManageViewGuestSelection> _guestSelectionLiveData = new r0<>();

    @NotNull
    private final r0<Boolean> _updateViewPagerContentLiveData = new r0<>();

    @NotNull
    private final r0<pu.b> _selectedMediaTypeLiveData = new r0<>();
    private int numberOfUsers = -1;
    private int positionOfUser = -1;

    @NotNull
    private final r0<a> _manageDetailsUiStateLiveData = new r0<>();

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/l$a;", "", "<init>", "()V", "b", "a", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/l$a$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/l$a$b;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class a {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.l$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/l$a$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/l$a;", "<init>", "()V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class C0055a extends a {
            public static final int $stable = 0;

            @NotNull
            public static final C0055a INSTANCE = new C0055a();

            private C0055a() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.l$a$b, reason: from toString */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/l$a$b;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/l$a;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", CouchbaseResourceConstants.PRICING_MODAL_ICON, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "message", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "a", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "b", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ProductErrorState extends a {
            public static final int $stable = 8;

            @NotNull
            private final MAAssetType icon;

            @NotNull
            private final TextWithAccessibility message;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ProductErrorState(@NotNull MAAssetType mAAssetType, @NotNull TextWithAccessibility textWithAccessibility) {
                super(null);
                Intrinsics.checkNotNullParameter(mAAssetType, CouchbaseResourceConstants.PRICING_MODAL_ICON);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "message");
                this.icon = mAAssetType;
                this.message = textWithAccessibility;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final MAAssetType getIcon() {
                return this.icon;
            }

            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public final TextWithAccessibility getMessage() {
                return this.message;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ProductErrorState)) {
                    return false;
                }
                ProductErrorState productErrorState = (ProductErrorState) other;
                return Intrinsics.areEqual(this.icon, productErrorState.icon) && Intrinsics.areEqual(this.message, productErrorState.message);
            }

            public int hashCode() {
                return (this.icon.hashCode() * 31) + this.message.hashCode();
            }

            @NotNull
            public String toString() {
                return "ProductErrorState(icon=" + this.icon + ", message=" + this.message + ")";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0002\b\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0002\t\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/l$b;", "", "<init>", "()V", "Lpu/b;", "a", "()Lpu/b;", hy.c.MEDIA_TYPE, "b", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/l$b$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/l$b$b;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class b {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.l$b$a, reason: from toString */
        @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/l$b$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/l$b;", "Lpu/b;", hy.c.MEDIA_TYPE, "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", CouchbaseResourceConstants.PRICING_MODAL_ICON, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "message", "<init>", "(Lpu/b;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lpu/b;", "a", "()Lpu/b;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "b", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "c", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ErrorWhenObtaining extends b {
            public static final int $stable = 8;

            @NotNull
            private final MAAssetType icon;

            @NotNull
            private final pu.b mediaType;

            @NotNull
            private final TextWithAccessibility message;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ErrorWhenObtaining(@NotNull pu.b bVar, @NotNull MAAssetType mAAssetType, @NotNull TextWithAccessibility textWithAccessibility) {
                super(null);
                Intrinsics.checkNotNullParameter(bVar, hy.c.MEDIA_TYPE);
                Intrinsics.checkNotNullParameter(mAAssetType, CouchbaseResourceConstants.PRICING_MODAL_ICON);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "message");
                this.mediaType = bVar;
                this.icon = mAAssetType;
                this.message = textWithAccessibility;
            }

            @Override // com.disney.wdpro.hawkeye.ui.hub.manage.l.b
            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public pu.b getMediaType() {
                return this.mediaType;
            }

            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public final MAAssetType getIcon() {
                return this.icon;
            }

            @NotNull
            /* JADX INFO: renamed from: c, reason: from getter */
            public final TextWithAccessibility getMessage() {
                return this.message;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ErrorWhenObtaining)) {
                    return false;
                }
                ErrorWhenObtaining errorWhenObtaining = (ErrorWhenObtaining) other;
                return this.mediaType == errorWhenObtaining.mediaType && Intrinsics.areEqual(this.icon, errorWhenObtaining.icon) && Intrinsics.areEqual(this.message, errorWhenObtaining.message);
            }

            public int hashCode() {
                return (((this.mediaType.hashCode() * 31) + this.icon.hashCode()) * 31) + this.message.hashCode();
            }

            @NotNull
            public String toString() {
                return "ErrorWhenObtaining(mediaType=" + this.mediaType + ", icon=" + this.icon + ", message=" + this.message + ")";
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.l$b$b, reason: collision with other inner class name and from toString */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/l$b$b;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/l$b;", "Lpu/b;", hy.c.MEDIA_TYPE, "<init>", "(Lpu/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lpu/b;", "a", "()Lpu/b;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class RetryingObtainingProducts extends b {
            public static final int $stable = 0;

            @NotNull
            private final pu.b mediaType;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RetryingObtainingProducts(@NotNull pu.b bVar) {
                super(null);
                Intrinsics.checkNotNullParameter(bVar, hy.c.MEDIA_TYPE);
                this.mediaType = bVar;
            }

            @Override // com.disney.wdpro.hawkeye.ui.hub.manage.l.b
            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public pu.b getMediaType() {
                return this.mediaType;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof RetryingObtainingProducts) && this.mediaType == ((RetryingObtainingProducts) other).mediaType;
            }

            public int hashCode() {
                return this.mediaType.hashCode();
            }

            @NotNull
            public String toString() {
                return "RetryingObtainingProducts(mediaType=" + this.mediaType + ")";
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public abstract pu.b getMediaType();

        private b() {
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void A(@NotNull b getProductsState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(getProductsState, "getProductsState");
        if (getProductsState.getMediaType() != this._selectedMediaTypeLiveData.getValue()) {
            return;
        }
        if (getProductsState instanceof b.ErrorWhenObtaining) {
            b.ErrorWhenObtaining errorWhenObtaining = (b.ErrorWhenObtaining) getProductsState;
            this._manageDetailsUiStateLiveData.setValue(new a.ProductErrorState(errorWhenObtaining.getIcon(), errorWhenObtaining.getMessage()));
        } else {
            if (!(getProductsState instanceof b.RetryingObtainingProducts)) {
                throw new NoWhenBranchMatchedException();
            }
            this._manageDetailsUiStateLiveData.setValue(a.C0055a.INSTANCE);
        }
    }

    public final void B(int i) {
        this.numberOfUsers = i;
    }

    public final void C(int i) {
        this.positionOfUser = i;
    }

    public final void D(@NotNull pu.b mediaType) {
        Intrinsics.checkNotNullParameter(mediaType, hy.c.MEDIA_TYPE);
        if (this._selectedMediaTypeLiveData.getValue() != mediaType) {
            this._selectedMediaTypeLiveData.setValue(mediaType);
        }
    }

    @NotNull
    public final m0<HawkeyeManageViewGuestSelection> r() {
        return this._guestSelectionLiveData;
    }

    @NotNull
    public final m0<a> s() {
        return this._manageDetailsUiStateLiveData;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final int getNumberOfUsers() {
        return this.numberOfUsers;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final int getPositionOfUser() {
        return this.positionOfUser;
    }

    @NotNull
    public final m0<pu.b> v() {
        return this._selectedMediaTypeLiveData;
    }

    @NotNull
    public final m0<Boolean> w() {
        return this._updateViewPagerContentLiveData;
    }

    public final void x(@NotNull String guestId, @NotNull String publicId, @NotNull pu.b category) {
        Intrinsics.checkNotNullParameter(guestId, hy.c.GUEST_ID);
        Intrinsics.checkNotNullParameter(publicId, hy.c.PUBLIC_ID);
        Intrinsics.checkNotNullParameter(category, hy.c.CATEGORY);
        this.defaultSelectedMedia = new HawkeyeDefaultMedia(guestId, publicId, category);
    }

    public final void y(@NotNull HawkeyeHubGuest newGuest) {
        Intrinsics.checkNotNullParameter(newGuest, "newGuest");
        String strB = newGuest.d().b();
        HawkeyeDefaultMedia hawkeyeDefaultMedia = this.defaultSelectedMedia;
        if (!Intrinsics.areEqual(strB, hawkeyeDefaultMedia != null ? hawkeyeDefaultMedia.getGuestId() : null)) {
            this._guestSelectionLiveData.setValue(new HawkeyeManageViewGuestSelection(newGuest, null));
        } else {
            this._guestSelectionLiveData.setValue(new HawkeyeManageViewGuestSelection(newGuest, this.defaultSelectedMedia));
            this.defaultSelectedMedia = null;
        }
    }

    public final void z() {
        this._updateViewPagerContentLiveData.setValue(Boolean.TRUE);
    }
}
