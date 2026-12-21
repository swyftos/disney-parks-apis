package com.go.disney.disneycruise.deeplink.config;

import android.net.Uri;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.google.common.base.CharMatcher;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: BaseDeepLinkNavigationProvider.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\n \u0006*\u0004\u0018\u00010\u00040\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0010\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012RH\u0010\u0015\u001a6\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t0\u0013j\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t`\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016RT\u0010\u001a\u001aB\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t0\u00180\u0017j \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t0\u0018`\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/go/disney/disneycruise/deeplink/config/BaseDeepLinkNavigationProvider;", "Lcom/go/disney/disneycruise/deeplink/config/DeepLinkNavigationProvider;", "<init>", "()V", "", "path", "kotlin.jvm.PlatformType", "trimPath", "(Ljava/lang/String;)Ljava/lang/String;", "Lkotlin/Function1;", "Landroid/net/Uri;", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "navigationFunction", "", "register", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "uri", "getNavigationEntry", "(Landroid/net/Uri;)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "registers", "Ljava/util/HashMap;", "Ljava/util/ArrayList;", "Lkotlin/Pair;", "Lkotlin/collections/ArrayList;", "prefixRegisters", "Ljava/util/ArrayList;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nBaseDeepLinkNavigationProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseDeepLinkNavigationProvider.kt\ncom/go/disney/disneycruise/deeplink/config/BaseDeepLinkNavigationProvider\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,148:1\n295#2,2:149\n*S KotlinDebug\n*F\n+ 1 BaseDeepLinkNavigationProvider.kt\ncom/go/disney/disneycruise/deeplink/config/BaseDeepLinkNavigationProvider\n*L\n141#1:149,2\n*E\n"})
public final class BaseDeepLinkNavigationProvider implements DeepLinkNavigationProvider {
    private final HashMap<String, Function1<Uri, IntentNavigationEntry>> registers = new HashMap<>();
    private final ArrayList<Pair<String, Function1<Uri, IntentNavigationEntry>>> prefixRegisters = new ArrayList<>();

    @Inject
    public BaseDeepLinkNavigationProvider() {
    }

    public final void register(String path, Function1<? super Uri, ? extends IntentNavigationEntry> navigationFunction) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(navigationFunction, "navigationFunction");
        this.registers.put(trimPath(path), navigationFunction);
    }

    @Override // com.go.disney.disneycruise.deeplink.config.DeepLinkNavigationProvider
    public IntentNavigationEntry getNavigationEntry(Uri uri) {
        Object next;
        Function1 function1;
        IntentNavigationEntry intentNavigationEntry;
        Intrinsics.checkNotNullParameter(uri, "uri");
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (!StringsKt.startsWith$default(string, "dcl://", false, 2, (Object) null)) {
            return null;
        }
        String strTrimPath = trimPath(uri.getHost() + uri.getPath());
        Function1<Uri, IntentNavigationEntry> function2 = this.registers.get(strTrimPath);
        if (function2 != null && (intentNavigationEntry = (IntentNavigationEntry) function2.invoke(uri)) != null) {
            return intentNavigationEntry;
        }
        Iterator<T> it = this.prefixRegisters.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Intrinsics.checkNotNull(strTrimPath);
        } while (!StringsKt.startsWith$default(strTrimPath, (String) ((Pair) next).getFirst(), false, 2, (Object) null));
        Pair pair = (Pair) next;
        if (pair == null || (function1 = (Function1) pair.getSecond()) == null) {
            return null;
        }
        return (IntentNavigationEntry) function1.invoke(uri);
    }

    private final String trimPath(String path) {
        return CharMatcher.is('/').trimFrom(path);
    }
}
