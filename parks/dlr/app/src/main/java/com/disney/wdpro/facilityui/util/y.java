package com.disney.wdpro.facilityui.util;

import android.content.Context;
import com.disney.wdpro.facilityui.n2;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/facilityui/util/y;", "", "Companion", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class y {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.util.y$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u000bj\b\u0012\u0004\u0012\u00020\u0004`\f2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u000bj\b\u0012\u0004\u0012\u00020\u0004`\f2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/facilityui/util/y$a;", "", "<init>", "()V", "", "protocol", "host", "a", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Landroid/content/Context;", "context", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "b", "(Landroid/content/Context;)Ljava/util/ArrayList;", "c", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String a(@NotNull String protocol, @NotNull String host) {
            Intrinsics.checkNotNullParameter(protocol, "protocol");
            Intrinsics.checkNotNullParameter(host, "host");
            return (protocol + "://*." + host) + "/*";
        }

        @NotNull
        public final ArrayList<String> b(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            String str = context.getString(n2.app_domain_host_scheme) + "://*";
            String str2 = context.getString(n2.app_domain_host_scheme_not_secure) + "://*";
            String string = context.getString(n2.app_domain_host_scheme);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = context.getString(n2.app_domain_host);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String strA = a(string, string2);
            String string3 = context.getString(n2.app_domain_host_scheme_not_secure);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            String string4 = context.getString(n2.app_domain_host);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            return CollectionsKt.arrayListOf(new String[]{str, str2, strA, a(string3, string4)});
        }

        @NotNull
        public final ArrayList<String> c(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return CollectionsKt.arrayListOf(new String[]{context.getString(n2.deeplink_schema) + "://*"});
        }

        private Companion() {
        }
    }
}
