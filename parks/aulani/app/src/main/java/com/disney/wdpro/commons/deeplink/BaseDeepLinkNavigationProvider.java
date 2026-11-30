package com.disney.wdpro.commons.deeplink;

import android.net.Uri;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.bridge.BridgeResult;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.google.common.base.CharMatcher;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: BaseDeepLinkNavigationProvider.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\n\u001a\b\u0012\u0002\b\u0003\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\u0007H\u0016J\u0016\u0010\f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\u0007H\u0016J$\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0006J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0011J*\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\u0018\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\b0\u0006H\u0004J\u0018\u0010\u0014\u001a\n \u0015*\u0004\u0018\u00010\u00050\u00052\u0006\u0010\u000f\u001a\u00020\u0005H\u0002RN\u0010\u0003\u001aB\u0012\u0004\u0012\u00020\u0005\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\b0\u00060\u0004j \u0012\u0004\u0012\u00020\u0005\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\b0\u0006`\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/commons/deeplink/BaseDeepLinkNavigationProvider;", "Lcom/disney/wdpro/commons/deeplink/DeepLinkNavigationProvider;", "()V", "registers", "Ljava/util/HashMap;", "", "Lkotlin/Function1;", "Landroid/net/Uri;", "Lcom/disney/wdpro/aligator/NavigationEntry;", "Lkotlin/collections/HashMap;", "getNavigationEntry", "uri", "getNavigationEntryForHostOnly", BridgeResult.REGISTER, "", "path", "navigationFunction", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "navigationEntry", "registerFunction", "trimPath", "kotlin.jvm.PlatformType", "android-ref-commons_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public class BaseDeepLinkNavigationProvider implements DeepLinkNavigationProvider {
    private final HashMap<String, Function1<Uri, NavigationEntry<?>>> registers = new HashMap<>();

    public final void register(String path, final IntentNavigationEntry navigationEntry) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(navigationEntry, "navigationEntry");
        registerFunction(path, new Function1<Uri, NavigationEntry<?>>() { // from class: com.disney.wdpro.commons.deeplink.BaseDeepLinkNavigationProvider.register.1
            {
                super(1);
            }

            public final NavigationEntry<?> invoke(Uri uri) {
                Intrinsics.checkNotNullParameter(uri, "<anonymous parameter 0>");
                return navigationEntry;
            }
        });
    }

    public final void register(String path, Function1<? super Uri, ? extends IntentNavigationEntry> navigationFunction) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(navigationFunction, "navigationFunction");
        registerFunction(path, navigationFunction);
    }

    protected final void registerFunction(String path, Function1<? super Uri, ? extends NavigationEntry<?>> navigationFunction) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(navigationFunction, "navigationFunction");
        String strTrimPath = trimPath(path);
        HashMap<String, Function1<Uri, NavigationEntry<?>>> map = this.registers;
        Intrinsics.checkNotNullExpressionValue(strTrimPath, "trimmedPath");
        map.put(strTrimPath, navigationFunction);
    }

    @Override // com.disney.wdpro.commons.deeplink.DeepLinkNavigationProvider
    public NavigationEntry<?> getNavigationEntry(Uri uri) {
        String host;
        Intrinsics.checkNotNullParameter(uri, "uri");
        String scheme = uri.getScheme();
        if (scheme != null ? StringsKt.contains$default(scheme, "http", false, 2, (Object) null) : false) {
            host = "";
        } else {
            host = uri.getHost();
        }
        Function1<Uri, NavigationEntry<?>> function1 = this.registers.get(trimPath(host + uri.getPath()));
        if (function1 != null) {
            return (NavigationEntry) function1.invoke(uri);
        }
        return null;
    }

    @Override // com.disney.wdpro.commons.deeplink.DeepLinkNavigationProvider
    public NavigationEntry<?> getNavigationEntryForHostOnly(Uri uri) {
        String host;
        Intrinsics.checkNotNullParameter(uri, "uri");
        String scheme = uri.getScheme();
        if (scheme != null ? StringsKt.contains$default(scheme, "http", false, 2, (Object) null) : false) {
            if (uri.getPathSegments().size() > 0) {
                host = uri.getPathSegments().get(0);
            } else {
                host = "";
            }
        } else {
            host = uri.getHost();
        }
        Function1<Uri, NavigationEntry<?>> function1 = this.registers.get(host);
        if (function1 != null) {
            return (NavigationEntry) function1.invoke(uri);
        }
        return null;
    }

    private final String trimPath(String path) {
        return CharMatcher.is('/').trimFrom(path);
    }
}
