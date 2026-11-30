package com.disney.wdpro.commons.deeplink;

import android.net.Uri;
import com.disney.wdpro.aligator.NavigationEntry;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\nR\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/commons/deeplink/h0;", "Lcom/disney/wdpro/commons/deeplink/a0;", "", "providers", "<init>", "(Ljava/util/List;)V", "Landroid/net/Uri;", "uri", "Lcom/disney/wdpro/aligator/NavigationEntry;", "getNavigationEntry", "(Landroid/net/Uri;)Lcom/disney/wdpro/aligator/NavigationEntry;", "getNavigationEntryForHostOnly", "Ljava/util/List;", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDeepLinkProviderComposite.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeepLinkProviderComposite.kt\ncom/disney/wdpro/commons/deeplink/DeepLinkProviderComposite\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,34:1\n1869#2,2:35\n1869#2,2:37\n*S KotlinDebug\n*F\n+ 1 DeepLinkProviderComposite.kt\ncom/disney/wdpro/commons/deeplink/DeepLinkProviderComposite\n*L\n15#1:35,2\n25#1:37,2\n*E\n"})
public final class h0 implements a0 {

    @NotNull
    private final List<a0> providers;

    /* JADX WARN: Multi-variable type inference failed */
    public h0(@NotNull List<? extends a0> list) {
        Intrinsics.checkNotNullParameter(list, "providers");
        this.providers = list;
    }

    @Override // com.disney.wdpro.commons.deeplink.a0
    @Nullable
    public NavigationEntry<?> getNavigationEntry(@NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Iterator<T> it = this.providers.iterator();
        while (it.hasNext()) {
            NavigationEntry<?> navigationEntry = ((a0) it.next()).getNavigationEntry(uri);
            if (navigationEntry != null) {
                return navigationEntry;
            }
        }
        return getNavigationEntryForHostOnly(uri);
    }

    @Override // com.disney.wdpro.commons.deeplink.a0
    @Nullable
    public NavigationEntry<?> getNavigationEntryForHostOnly(@NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Iterator<T> it = this.providers.iterator();
        while (it.hasNext()) {
            NavigationEntry<?> navigationEntryForHostOnly = ((a0) it.next()).getNavigationEntryForHostOnly(uri);
            if (navigationEntryForHostOnly != null) {
                return navigationEntryForHostOnly;
            }
        }
        return null;
    }
}
