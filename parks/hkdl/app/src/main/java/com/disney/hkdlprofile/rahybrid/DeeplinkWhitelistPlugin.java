package com.disney.hkdlprofile.rahybrid;

import android.app.Activity;
import android.net.Uri;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.NavigationActionDecidable;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 \u00142\u00020\u00012\u00020\u0002:\u0001\u0014B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\r\u001a\u00020\u000eH\u0016J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u000eH\u0016J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0015"}, d2 = {"Lcom/disney/hkdlprofile/rahybrid/DeeplinkWhitelistPlugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/Plugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/NavigationActionDecidable;", "config", "Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;", "<init>", "(Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;)V", "activity", "Landroid/app/Activity;", "getActivity", "()Landroid/app/Activity;", "setActivity", "(Landroid/app/Activity;)V", "getId", "", "decidePolicy", "", "url", "initAssignWebActivityReferenceInPlugin", "", "Companion", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDeeplinkWhitelistPlugin.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeeplinkWhitelistPlugin.kt\ncom/disney/hkdlprofile/rahybrid/DeeplinkWhitelistPlugin\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,52:1\n29#2:53\n*S KotlinDebug\n*F\n+ 1 DeeplinkWhitelistPlugin.kt\ncom/disney/hkdlprofile/rahybrid/DeeplinkWhitelistPlugin\n*L\n27#1:53\n*E\n"})
public final class DeeplinkWhitelistPlugin extends Plugin implements NavigationActionDecidable {
    public static final String ID = "DeeplinkWhitelistPlugin";
    public static final String WHITELIST_SCHEME_ALIPAYHK = "alipayhk";
    public static final String WHITELIST_SCHEME_HKDLPP = "hkdlpp";
    public static final String WHITELIST_SCHEME_UPWRP = "upwrp";
    public static final String WHITELIST_SCHEME_WEIXIN = "weixin";
    private Activity activity;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeeplinkWhitelistPlugin(PluginConfig pluginConfig) {
        super(pluginConfig);
        Intrinsics.checkNotNullParameter(pluginConfig, "config");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002b, code lost:
    
        if (r1.equals(com.disney.hkdlprofile.rahybrid.DeeplinkWhitelistPlugin.WHITELIST_SCHEME_ALIPAYHK) == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0035, code lost:
    
        if (r1.equals(com.disney.hkdlprofile.rahybrid.DeeplinkWhitelistPlugin.WHITELIST_SCHEME_UPWRP) != false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003f, code lost:
    
        if (r1.equals(com.disney.hkdlprofile.rahybrid.DeeplinkWhitelistPlugin.WHITELIST_SCHEME_WEIXIN) == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0048, code lost:
    
        if (r1.equals(com.disney.hkdlprofile.rahybrid.DeeplinkWhitelistPlugin.WHITELIST_SCHEME_HKDLPP) == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004b, code lost:
    
        r0 = new android.content.Intent("android.intent.action.VIEW", r4);
        r3 = r3.activity;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0054, code lost:
    
        if (r3 == null) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0056, code lost:
    
        r3.startActivity(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x005a, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x005b, code lost:
    
        r4.toString();
        r3.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0061, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:?, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:?, code lost:
    
        return 0;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int decidePolicy(String url) {
        Uri uri;
        if (url == null || (uri = Uri.parse(url)) == null) {
            return 1;
        }
        String scheme = uri.getScheme();
        if (scheme == null) {
            scheme = "";
        }
        String lowerCase = scheme.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        switch (lowerCase.hashCode()) {
            case -1215632373:
                break;
            case -791575966:
                break;
            case 111506554:
                break;
            case 1727532237:
                break;
            default:
                return 1;
        }
    }

    public final Activity getActivity() {
        return this.activity;
    }

    public String getId() {
        return ID;
    }

    public final void initAssignWebActivityReferenceInPlugin(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    public final void setActivity(Activity activity) {
        this.activity = activity;
    }
}
