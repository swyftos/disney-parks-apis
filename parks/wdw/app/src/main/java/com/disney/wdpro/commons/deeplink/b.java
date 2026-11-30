package com.disney.wdpro.commons.deeplink;

import android.net.Uri;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commerce.admissionsoverview.constants.AdmissionOverviewConstants;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\n \u0006*\u0004\u0018\u00010\u00040\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ+\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\t0\u000e¢\u0006\u0004\b\f\u0010\u0011J1\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0018\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00120\u000eH\u0004¢\u0006\u0004\b\u0013\u0010\u0011J\u001d\u0010\u0015\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00122\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0017\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00122\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0017\u0010\u0016RT\u0010\u001a\u001aB\u0012\u0004\u0012\u00020\u0004\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00120\u000e0\u0018j \u0012\u0004\u0012\u00020\u0004\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00120\u000e`\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/commons/deeplink/b;", "Lcom/disney/wdpro/commons/deeplink/c0;", "<init>", "()V", "", "path", "kotlin.jvm.PlatformType", "trimPath", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "navigationEntry", "", "register", "(Ljava/lang/String;Lcom/disney/wdpro/aligator/IntentNavigationEntry;)V", "Lkotlin/Function1;", "Landroid/net/Uri;", "navigationFunction", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Lcom/disney/wdpro/aligator/NavigationEntry;", "registerFunction", "uri", "getNavigationEntry", "(Landroid/net/Uri;)Lcom/disney/wdpro/aligator/NavigationEntry;", "getNavigationEntryForHostOnly", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "registers", "Ljava/util/HashMap;", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class b implements c0 {

    @NotNull
    private final HashMap<String, Function1<Uri, NavigationEntry<?>>> registers = new HashMap<>();

    /* JADX INFO: Access modifiers changed from: private */
    public static final NavigationEntry register$lambda$0(IntentNavigationEntry intentNavigationEntry, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "<unused var>");
        return intentNavigationEntry;
    }

    private final String trimPath(String path) {
        return com.google.common.base.e.j('/').u(path);
    }

    @Override // com.disney.wdpro.commons.deeplink.c0
    @Nullable
    public NavigationEntry<?> getNavigationEntry(@NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        String scheme = uri.getScheme();
        String host = scheme != null ? StringsKt.contains$default(scheme, AdmissionOverviewConstants.HTTP, false, 2, (Object) null) : false ? "" : uri.getHost();
        Function1<Uri, NavigationEntry<?>> function1 = this.registers.get(trimPath(host + uri.getPath()));
        if (function1 != null) {
            return (NavigationEntry) function1.invoke(uri);
        }
        return null;
    }

    @Override // com.disney.wdpro.commons.deeplink.c0
    @Nullable
    public NavigationEntry<?> getNavigationEntryForHostOnly(@NotNull Uri uri) {
        String host;
        Intrinsics.checkNotNullParameter(uri, "uri");
        String scheme = uri.getScheme();
        if (scheme != null ? StringsKt.contains$default(scheme, AdmissionOverviewConstants.HTTP, false, 2, (Object) null) : false) {
            host = uri.getPathSegments().size() > 0 ? uri.getPathSegments().get(0) : "";
        } else {
            host = uri.getHost();
        }
        Function1<Uri, NavigationEntry<?>> function1 = this.registers.get(host);
        if (function1 != null) {
            return (NavigationEntry) function1.invoke(uri);
        }
        return null;
    }

    public final void register(@NotNull String path, @NotNull final IntentNavigationEntry navigationEntry) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(navigationEntry, "navigationEntry");
        registerFunction(path, new Function1() { // from class: com.disney.wdpro.commons.deeplink.a
            public final Object invoke(Object obj) {
                return b.register$lambda$0(navigationEntry, (Uri) obj);
            }
        });
    }

    protected final void registerFunction(@NotNull String path, @NotNull Function1<? super Uri, ? extends NavigationEntry<?>> navigationFunction) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(navigationFunction, "navigationFunction");
        this.registers.put(trimPath(path), navigationFunction);
    }

    public final void register(@NotNull String path, @NotNull Function1<? super Uri, ? extends IntentNavigationEntry> navigationFunction) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(navigationFunction, "navigationFunction");
        registerFunction(path, navigationFunction);
    }
}
