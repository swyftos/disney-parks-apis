package co;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: co.g, reason: from toString */
/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ0\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lco/g;", "", "", "headerLoaded", "dataLoaded", "Lcom/disney/wdpro/support/views/loading/b;", "loadingViewConfiguration", "<init>", "(ZZLcom/disney/wdpro/support/views/loading/b;)V", "a", "(ZZLcom/disney/wdpro/support/views/loading/b;)Lco/g;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "d", "()Z", "c", "Lcom/disney/wdpro/support/views/loading/b;", "e", "()Lcom/disney/wdpro/support/views/loading/b;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class LoadingState {
    private final boolean dataLoaded;
    private final boolean headerLoaded;

    @Nullable
    private final com.disney.wdpro.support.views.loading.b loadingViewConfiguration;

    public LoadingState() {
        this(false, false, null, 7, null);
    }

    public static /* synthetic */ LoadingState b(LoadingState loadingState, boolean z, boolean z2, com.disney.wdpro.support.views.loading.b bVar, int i, Object obj) {
        if ((i & 1) != 0) {
            z = loadingState.headerLoaded;
        }
        if ((i & 2) != 0) {
            z2 = loadingState.dataLoaded;
        }
        if ((i & 4) != 0) {
            bVar = loadingState.loadingViewConfiguration;
        }
        return loadingState.a(z, z2, bVar);
    }

    @NotNull
    public final LoadingState a(boolean headerLoaded, boolean dataLoaded, @Nullable com.disney.wdpro.support.views.loading.b loadingViewConfiguration) {
        return new LoadingState(headerLoaded, dataLoaded, loadingViewConfiguration);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getDataLoaded() {
        return this.dataLoaded;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getHeaderLoaded() {
        return this.headerLoaded;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final com.disney.wdpro.support.views.loading.b getLoadingViewConfiguration() {
        return this.loadingViewConfiguration;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoadingState)) {
            return false;
        }
        LoadingState loadingState = (LoadingState) other;
        return this.headerLoaded == loadingState.headerLoaded && this.dataLoaded == loadingState.dataLoaded && Intrinsics.areEqual(this.loadingViewConfiguration, loadingState.loadingViewConfiguration);
    }

    public int hashCode() {
        int iHashCode = ((Boolean.hashCode(this.headerLoaded) * 31) + Boolean.hashCode(this.dataLoaded)) * 31;
        com.disney.wdpro.support.views.loading.b bVar = this.loadingViewConfiguration;
        return iHashCode + (bVar == null ? 0 : bVar.hashCode());
    }

    @NotNull
    public String toString() {
        return "LoadingState(headerLoaded=" + this.headerLoaded + ", dataLoaded=" + this.dataLoaded + ", loadingViewConfiguration=" + this.loadingViewConfiguration + ")";
    }

    public LoadingState(boolean z, boolean z2, @Nullable com.disney.wdpro.support.views.loading.b bVar) {
        this.headerLoaded = z;
        this.dataLoaded = z2;
        this.loadingViewConfiguration = bVar;
    }

    public /* synthetic */ LoadingState(boolean z, boolean z2, com.disney.wdpro.support.views.loading.b bVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? null : bVar);
    }
}
