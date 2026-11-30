package com.disney.wdpro.dine.mvvm.common.actions;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0004\u0005\u0006\u0007\b\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\b\f\r\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/actions/ScreenAction;", "", "<init>", "()V", "UpdateModels", "EnableScreen", "DisableScreen", "ScrollScreenToPosition", "ScrollScreenToTop", "ScrollScreenToBottom", "ErrorBannerHide", "ErrorBannerShow", "Lcom/disney/wdpro/dine/mvvm/common/actions/ScreenAction$DisableScreen;", "Lcom/disney/wdpro/dine/mvvm/common/actions/ScreenAction$EnableScreen;", "Lcom/disney/wdpro/dine/mvvm/common/actions/ScreenAction$ErrorBannerHide;", "Lcom/disney/wdpro/dine/mvvm/common/actions/ScreenAction$ErrorBannerShow;", "Lcom/disney/wdpro/dine/mvvm/common/actions/ScreenAction$ScrollScreenToBottom;", "Lcom/disney/wdpro/dine/mvvm/common/actions/ScreenAction$ScrollScreenToPosition;", "Lcom/disney/wdpro/dine/mvvm/common/actions/ScreenAction$ScrollScreenToTop;", "Lcom/disney/wdpro/dine/mvvm/common/actions/ScreenAction$UpdateModels;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class ScreenAction {

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/actions/ScreenAction$DisableScreen;", "Lcom/disney/wdpro/dine/mvvm/common/actions/ScreenAction;", "positionsToExclude", "", "", "<init>", "(Ljava/util/List;)V", "getPositionsToExclude", "()Ljava/util/List;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DisableScreen extends ScreenAction {

        @NotNull
        private final List<Integer> positionsToExclude;

        /* JADX WARN: Illegal instructions before constructor call */
        public DisableScreen() {
            List list = null;
            this(list, 1, list);
        }

        @NotNull
        public final List<Integer> getPositionsToExclude() {
            return this.positionsToExclude;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DisableScreen(@NotNull List<Integer> list) {
            super(null);
            Intrinsics.checkNotNullParameter(list, "positionsToExclude");
            this.positionsToExclude = list;
        }

        public /* synthetic */ DisableScreen(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? CollectionsKt.emptyList() : list);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/actions/ScreenAction$EnableScreen;", "Lcom/disney/wdpro/dine/mvvm/common/actions/ScreenAction;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class EnableScreen extends ScreenAction {

        @NotNull
        public static final EnableScreen INSTANCE = new EnableScreen();

        private EnableScreen() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/actions/ScreenAction$ErrorBannerHide;", "Lcom/disney/wdpro/dine/mvvm/common/actions/ScreenAction;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ErrorBannerHide extends ScreenAction {

        @NotNull
        public static final ErrorBannerHide INSTANCE = new ErrorBannerHide();

        private ErrorBannerHide() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/actions/ScreenAction$ScrollScreenToBottom;", "Lcom/disney/wdpro/dine/mvvm/common/actions/ScreenAction;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ScrollScreenToBottom extends ScreenAction {

        @NotNull
        public static final ScrollScreenToBottom INSTANCE = new ScrollScreenToBottom();

        private ScrollScreenToBottom() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/actions/ScreenAction$ScrollScreenToPosition;", "Lcom/disney/wdpro/dine/mvvm/common/actions/ScreenAction;", "position", "", "<init>", "(I)V", "getPosition", "()I", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ScrollScreenToPosition extends ScreenAction {
        private final int position;

        public ScrollScreenToPosition(int i) {
            super(null);
            this.position = i;
        }

        public final int getPosition() {
            return this.position;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/actions/ScreenAction$ScrollScreenToTop;", "Lcom/disney/wdpro/dine/mvvm/common/actions/ScreenAction;", "<init>", "()V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ScrollScreenToTop extends ScreenAction {

        @NotNull
        public static final ScrollScreenToTop INSTANCE = new ScrollScreenToTop();

        private ScrollScreenToTop() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/actions/ScreenAction$UpdateModels;", "Lcom/disney/wdpro/dine/mvvm/common/actions/ScreenAction;", "", "Lcom/disney/wdpro/commons/adapter/g;", "models", "<init>", "(Ljava/util/List;)V", "Ljava/util/List;", "getModels", "()Ljava/util/List;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class UpdateModels extends ScreenAction {

        @NotNull
        private final List<g> models;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public UpdateModels(@NotNull List<? extends g> list) {
            super(null);
            Intrinsics.checkNotNullParameter(list, "models");
            this.models = list;
        }

        @NotNull
        public final List<g> getModels() {
            return this.models;
        }
    }

    public /* synthetic */ ScreenAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private ScreenAction() {
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\t\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\t\u0010\u0010\u001a\u0004\b\t\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/actions/ScreenAction$ErrorBannerShow;", "Lcom/disney/wdpro/dine/mvvm/common/actions/ScreenAction;", "", "title", "message", "", "retry", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "listener", "isTransactional", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;Z)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getMessage", "Z", "getRetry", "()Z", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "getListener", "()Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ErrorBannerShow extends ScreenAction {
        private final boolean isTransactional;

        @Nullable
        private final ErrorBannerFragment.d listener;

        @NotNull
        private final String message;
        private final boolean retry;

        @Nullable
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ErrorBannerShow(@Nullable String str, @NotNull String str2, boolean z, @Nullable ErrorBannerFragment.d dVar, boolean z2) {
            super(null);
            Intrinsics.checkNotNullParameter(str2, "message");
            this.title = str;
            this.message = str2;
            this.retry = z;
            this.listener = dVar;
            this.isTransactional = z2;
        }

        @Nullable
        public final ErrorBannerFragment.d getListener() {
            return this.listener;
        }

        @NotNull
        public final String getMessage() {
            return this.message;
        }

        public final boolean getRetry() {
            return this.retry;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: isTransactional, reason: from getter */
        public final boolean getIsTransactional() {
            return this.isTransactional;
        }

        public /* synthetic */ ErrorBannerShow(String str, String str2, boolean z, ErrorBannerFragment.d dVar, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i & 4) != 0 ? false : z, (i & 8) != 0 ? null : dVar, (i & 16) != 0 ? false : z2);
        }
    }
}
