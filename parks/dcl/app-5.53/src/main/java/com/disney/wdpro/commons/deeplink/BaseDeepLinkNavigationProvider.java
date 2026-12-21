package com.disney.wdpro.commons.deeplink;

import android.net.Uri;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.google.common.base.CharMatcher;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BaseDeepLinkNavigationProvider.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\n \u0006*\u0004\u0018\u00010\u00040\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ+\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\t0\u000e¢\u0006\u0004\b\f\u0010\u0011J1\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0018\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00120\u000eH\u0004¢\u0006\u0004\b\u0013\u0010\u0011RT\u0010\u0016\u001aB\u0012\u0004\u0012\u00020\u0004\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00120\u000e0\u0014j \u0012\u0004\u0012\u00020\u0004\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00120\u000e`\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/commons/deeplink/BaseDeepLinkNavigationProvider;", "Lcom/disney/wdpro/commons/deeplink/DeepLinkNavigationProvider;", "<init>", "()V", "", "path", "kotlin.jvm.PlatformType", "trimPath", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "navigationEntry", "", "register", "(Ljava/lang/String;Lcom/disney/wdpro/aligator/IntentNavigationEntry;)V", "Lkotlin/Function1;", "Landroid/net/Uri;", "navigationFunction", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Lcom/disney/wdpro/aligator/NavigationEntry;", "registerFunction", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "registers", "Ljava/util/HashMap;", "android-ref-commons_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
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

    private final String trimPath(String path) {
        return CharMatcher.is('/').trimFrom(path);
    }
}
