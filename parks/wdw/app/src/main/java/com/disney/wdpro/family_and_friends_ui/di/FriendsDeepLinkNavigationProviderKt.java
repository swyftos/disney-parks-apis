package com.disney.wdpro.family_and_friends_ui.di;

import android.net.Uri;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import p000kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\u001a'\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0012\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0004\"\u00020\u0001H\u0002¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"nonBlankQuery", "", "Landroid/net/Uri;", "names", "", "(Landroid/net/Uri;[Ljava/lang/String;)Ljava/lang/String;", "family-and-friends-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFriendsDeepLinkNavigationProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FriendsDeepLinkNavigationProvider.kt\ncom/disney/wdpro/family_and_friends_ui/di/FriendsDeepLinkNavigationProviderKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,216:1\n1#2:217\n*E\n"})
public final class FriendsDeepLinkNavigationProviderKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final String nonBlankQuery(Uri uri, String... strArr) {
        String string;
        int length = strArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                return null;
            }
            String queryParameter = uri.getQueryParameter(strArr[i]);
            if (queryParameter != null && (string = StringsKt.trim((CharSequence) queryParameter).toString()) != null) {
                String str = string.length() > 0 ? string : null;
                if (str != null) {
                    return str;
                }
            }
            i++;
        }
    }
}
