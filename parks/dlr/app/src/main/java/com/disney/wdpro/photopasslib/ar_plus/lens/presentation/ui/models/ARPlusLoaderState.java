package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLoaderState;", "", "<init>", "()V", "ShowLoader", "HideLoader", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLoaderState$HideLoader;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLoaderState$ShowLoader;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class ARPlusLoaderState {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLoaderState$HideLoader;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLoaderState;", "<init>", "()V", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class HideLoader extends ARPlusLoaderState {
        public static final int $stable = 0;

        @NotNull
        public static final HideLoader INSTANCE = new HideLoader();

        private HideLoader() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLoaderState$ShowLoader;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLoaderState;", "showWithBackground", "", "<init>", "(Z)V", "getShowWithBackground", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ShowLoader extends ARPlusLoaderState {
        public static final int $stable = 0;
        private final boolean showWithBackground;

        public ShowLoader(boolean z) {
            super(null);
            this.showWithBackground = z;
        }

        public static /* synthetic */ ShowLoader copy$default(ShowLoader showLoader, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = showLoader.showWithBackground;
            }
            return showLoader.copy(z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getShowWithBackground() {
            return this.showWithBackground;
        }

        @NotNull
        public final ShowLoader copy(boolean showWithBackground) {
            return new ShowLoader(showWithBackground);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShowLoader) && this.showWithBackground == ((ShowLoader) other).showWithBackground;
        }

        public final boolean getShowWithBackground() {
            return this.showWithBackground;
        }

        public int hashCode() {
            return Boolean.hashCode(this.showWithBackground);
        }

        @NotNull
        public String toString() {
            return "ShowLoader(showWithBackground=" + this.showWithBackground + ")";
        }
    }

    public /* synthetic */ ARPlusLoaderState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private ARPlusLoaderState() {
    }
}
