package com.disney.wdpro.dinecheckin.dine.header;

import android.view.View;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0015J\u0012\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\bH&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0005H&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH&J\b\u0010\u0010\u001a\u00020\u0003H&J\n\u0010\u0011\u001a\u0004\u0018\u00010\bH&J\u0012\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0016À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "", "toggleHeaderVisibility", "", "visible", "", "updateTitle", CheckInServiceConstantsKt.PROPERTY_TITLE, "", "updateTitleContentDescription", "description", "showTitle", "show", "addRightView", "view", "Landroid/view/View;", "removeRightView", "getHeaderTitle", "setNavigationHeader", "navigationAction", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions$HeaderNavigationAction;", "HeaderNavigationAction", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface HeaderActions {

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions$HeaderNavigationAction;", "", "navigationIcon", "", "navigationIconListener", "Lkotlin/Function0;", "", "<init>", "(ILkotlin/jvm/functions/Function0;)V", "getNavigationIcon", "()I", "getNavigationIconListener", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HeaderNavigationAction {
        public static final int $stable = 0;
        private final int navigationIcon;

        @NotNull
        private final Function0<Unit> navigationIconListener;

        /* JADX WARN: Illegal instructions before constructor call */
        public HeaderNavigationAction() {
            Function0 function0 = null;
            this(0, function0, 3, function0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ HeaderNavigationAction copy$default(HeaderNavigationAction headerNavigationAction, int i, Function0 function0, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = headerNavigationAction.navigationIcon;
            }
            if ((i2 & 2) != 0) {
                function0 = headerNavigationAction.navigationIconListener;
            }
            return headerNavigationAction.copy(i, function0);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getNavigationIcon() {
            return this.navigationIcon;
        }

        @NotNull
        public final Function0<Unit> component2() {
            return this.navigationIconListener;
        }

        @NotNull
        public final HeaderNavigationAction copy(int navigationIcon, @NotNull Function0<Unit> navigationIconListener) {
            Intrinsics.checkNotNullParameter(navigationIconListener, "navigationIconListener");
            return new HeaderNavigationAction(navigationIcon, navigationIconListener);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HeaderNavigationAction)) {
                return false;
            }
            HeaderNavigationAction headerNavigationAction = (HeaderNavigationAction) other;
            return this.navigationIcon == headerNavigationAction.navigationIcon && Intrinsics.areEqual(this.navigationIconListener, headerNavigationAction.navigationIconListener);
        }

        public final int getNavigationIcon() {
            return this.navigationIcon;
        }

        @NotNull
        public final Function0<Unit> getNavigationIconListener() {
            return this.navigationIconListener;
        }

        public int hashCode() {
            return (Integer.hashCode(this.navigationIcon) * 31) + this.navigationIconListener.hashCode();
        }

        @NotNull
        public String toString() {
            return "HeaderNavigationAction(navigationIcon=" + this.navigationIcon + ", navigationIconListener=" + this.navigationIconListener + ")";
        }

        public HeaderNavigationAction(int i, @NotNull Function0<Unit> function0) {
            Intrinsics.checkNotNullParameter(function0, "navigationIconListener");
            this.navigationIcon = i;
            this.navigationIconListener = function0;
        }

        public /* synthetic */ HeaderNavigationAction(int i, Function0 function0, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? new Function0() { // from class: com.disney.wdpro.dinecheckin.dine.header.a
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            } : function0);
        }
    }

    static /* synthetic */ void toggleHeaderVisibility$default(HeaderActions headerActions, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toggleHeaderVisibility");
        }
        if ((i & 1) != 0) {
            z = true;
        }
        headerActions.toggleHeaderVisibility(z);
    }

    void addRightView(@NotNull View view);

    @Nullable
    String getHeaderTitle();

    void removeRightView();

    void setNavigationHeader(@Nullable HeaderNavigationAction navigationAction);

    void showTitle(boolean show);

    void toggleHeaderVisibility(boolean visible);

    void updateTitle(@Nullable String title);

    void updateTitleContentDescription(@NotNull String description);
}
