package com.disney.wdpro.photopasslib.extension.ui;

import com.disney.wdpro.photopass.services.dto.CBLinkedText;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/photopasslib/extension/ui/ExtensionNavigationEvent;", "", "<init>", "()V", "NavigateToGallery", "NavigateFromLinkedText", "Lcom/disney/wdpro/photopasslib/extension/ui/ExtensionNavigationEvent$NavigateFromLinkedText;", "Lcom/disney/wdpro/photopasslib/extension/ui/ExtensionNavigationEvent$NavigateToGallery;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class ExtensionNavigationEvent {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/photopasslib/extension/ui/ExtensionNavigationEvent$NavigateFromLinkedText;", "Lcom/disney/wdpro/photopasslib/extension/ui/ExtensionNavigationEvent;", "linkedText", "Lcom/disney/wdpro/photopass/services/dto/CBLinkedText;", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBLinkedText;)V", "getLinkedText", "()Lcom/disney/wdpro/photopass/services/dto/CBLinkedText;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class NavigateFromLinkedText extends ExtensionNavigationEvent {
        public static final int $stable = 8;

        @NotNull
        private final CBLinkedText linkedText;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NavigateFromLinkedText(@NotNull CBLinkedText cBLinkedText) {
            super(null);
            Intrinsics.checkNotNullParameter(cBLinkedText, "linkedText");
            this.linkedText = cBLinkedText;
        }

        public static /* synthetic */ NavigateFromLinkedText copy$default(NavigateFromLinkedText navigateFromLinkedText, CBLinkedText cBLinkedText, int i, Object obj) {
            if ((i & 1) != 0) {
                cBLinkedText = navigateFromLinkedText.linkedText;
            }
            return navigateFromLinkedText.copy(cBLinkedText);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final CBLinkedText getLinkedText() {
            return this.linkedText;
        }

        @NotNull
        public final NavigateFromLinkedText copy(@NotNull CBLinkedText linkedText) {
            Intrinsics.checkNotNullParameter(linkedText, "linkedText");
            return new NavigateFromLinkedText(linkedText);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NavigateFromLinkedText) && Intrinsics.areEqual(this.linkedText, ((NavigateFromLinkedText) other).linkedText);
        }

        @NotNull
        public final CBLinkedText getLinkedText() {
            return this.linkedText;
        }

        public int hashCode() {
            return this.linkedText.hashCode();
        }

        @NotNull
        public String toString() {
            return "NavigateFromLinkedText(linkedText=" + this.linkedText + ")";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/photopasslib/extension/ui/ExtensionNavigationEvent$NavigateToGallery;", "Lcom/disney/wdpro/photopasslib/extension/ui/ExtensionNavigationEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class NavigateToGallery extends ExtensionNavigationEvent {
        public static final int $stable = 0;

        @NotNull
        public static final NavigateToGallery INSTANCE = new NavigateToGallery();

        private NavigateToGallery() {
            super(null);
        }

        public boolean equals(@Nullable Object other) {
            return this == other || (other instanceof NavigateToGallery);
        }

        public int hashCode() {
            return -1132773351;
        }

        @NotNull
        public String toString() {
            return "NavigateToGallery";
        }
    }

    public /* synthetic */ ExtensionNavigationEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private ExtensionNavigationEvent() {
    }
}
