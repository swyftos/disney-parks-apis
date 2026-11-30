package com.disney.wdpro.commons.deeplink;

import android.net.Uri;
import com.disney.wdpro.aligator.NavigationEntry;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.commons.deeplink.f, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/commons/deeplink/f;", "Lcom/disney/wdpro/commons/deeplink/a0;", "deepLinkProviderComposite", "<init>", "(Lcom/disney/wdpro/commons/deeplink/a0;)V", "Landroid/net/Uri;", "uri", "Lcom/disney/wdpro/aligator/NavigationEntry;", "getNavigationEntry", "(Landroid/net/Uri;)Lcom/disney/wdpro/aligator/NavigationEntry;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/commons/deeplink/a0;", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DeepLinkConfig implements a0 {

    @NotNull
    private final a0 deepLinkProviderComposite;

    public DeepLinkConfig(@NotNull a0 a0Var) {
        Intrinsics.checkNotNullParameter(a0Var, "deepLinkProviderComposite");
        this.deepLinkProviderComposite = a0Var;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DeepLinkConfig) && Intrinsics.areEqual(this.deepLinkProviderComposite, ((DeepLinkConfig) other).deepLinkProviderComposite);
    }

    @Override // com.disney.wdpro.commons.deeplink.a0
    @Nullable
    public NavigationEntry<?> getNavigationEntry(@NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return this.deepLinkProviderComposite.getNavigationEntry(uri);
    }

    @Override // com.disney.wdpro.commons.deeplink.a0
    @Nullable
    public /* bridge */ NavigationEntry<?> getNavigationEntryForHostOnly(@NotNull Uri uri) {
        return super.getNavigationEntryForHostOnly(uri);
    }

    public int hashCode() {
        return this.deepLinkProviderComposite.hashCode();
    }

    @NotNull
    public String toString() {
        return "DeepLinkConfig(deepLinkProviderComposite=" + this.deepLinkProviderComposite + ")";
    }
}
