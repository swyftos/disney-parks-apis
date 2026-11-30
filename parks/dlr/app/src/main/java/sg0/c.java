package sg0;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.pam.jam.OrionJamPurchaseModalScreenContent;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.PluginRegistry;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0012\n\u0002\b\u0007\u0018\u0000 O2\u00020\u0001:\u0001,B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0013\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0013\u0010\u000eJ\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00152\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ)\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u0004¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u00152\b\u0010\u000b\u001a\u0004\u0018\u00010$¢\u0006\u0004\b%\u0010&J\u001f\u0010*\u001a\u00020\u00152\u0006\u0010(\u001a\u00020'2\b\u0010)\u001a\u0004\u0018\u00010'¢\u0006\u0004\b*\u0010+R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u0010;\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010\u0017R\"\u0010>\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u00107\u001a\u0004\b<\u00109\"\u0004\b=\u0010\u0017R$\u0010D\u001a\u0004\u0018\u00010'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\"\u0010K\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR6\u0010S\u001a\u0016\u0012\u0004\u0012\u00020'\u0018\u00010Lj\n\u0012\u0004\u0012\u00020'\u0018\u0001`M8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR$\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010\u001dR$\u0010^\u001a\u0004\u0018\u00010X8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]¨\u0006_"}, d2 = {"Lsg0/c;", "Lio/flutter/plugin/common/PluginRegistry$ActivityResultListener;", "Landroid/app/Activity;", "activity", "Lio/flutter/plugin/common/MethodChannel$Result;", "pendingResult", "<init>", "(Landroid/app/Activity;Lio/flutter/plugin/common/MethodChannel$Result;)V", "", "resultCode", "Landroid/content/Intent;", "data", "", "m", "(ILandroid/content/Intent;)Z", "Landroid/net/Uri;", "uri", "o", "(Landroid/net/Uri;)Z", "l", "status", "", "e", "(Z)V", "d", "()V", "Lio/flutter/plugin/common/EventChannel$EventSink;", "eventSink", OrionJamPurchaseModalScreenContent.PluralTemplates.DEFAULT_PLURAL_SUFFIX_PLURAL, "(Lio/flutter/plugin/common/EventChannel$EventSink;)V", "requestCode", "onActivityResult", "(IILandroid/content/Intent;)Z", "result", "v", "(Lio/flutter/plugin/common/MethodChannel$Result;)Z", "", "h", "(Ljava/lang/Object;)V", "", "errorCode", "errorMessage", "g", "(Ljava/lang/String;Ljava/lang/String;)V", "a", "Landroid/app/Activity;", "i", "()Landroid/app/Activity;", "b", "Lio/flutter/plugin/common/MethodChannel$Result;", "getPendingResult", "()Lio/flutter/plugin/common/MethodChannel$Result;", "setPendingResult", "(Lio/flutter/plugin/common/MethodChannel$Result;)V", "c", "Z", "n", "()Z", "u", "isMultipleSelection", "getLoadDataToMemory", "t", "loadDataToMemory", "Ljava/lang/String;", "k", "()Ljava/lang/String;", "w", "(Ljava/lang/String;)V", AnalyticsAttribute.TYPE_ATTRIBUTE, "f", "I", "getCompressionQuality", "()I", "r", "(I)V", "compressionQuality", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "j", "()Ljava/util/ArrayList;", "p", "(Ljava/util/ArrayList;)V", "allowedExtensions", "Lio/flutter/plugin/common/EventChannel$EventSink;", "getEventSink", "()Lio/flutter/plugin/common/EventChannel$EventSink;", "setEventSink", "", "[B", "getBytes", "()[B", "q", "([B)V", "bytes", "file_picker_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nFilePickerDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FilePickerDelegate.kt\ncom/mr/flutter/plugin/filepicker/FilePickerDelegate\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,131:1\n1#2:132\n1#2:143\n1617#3,9:133\n1869#3:142\n1870#3:144\n1626#3:145\n*S KotlinDebug\n*F\n+ 1 FilePickerDelegate.kt\ncom/mr/flutter/plugin/filepicker/FilePickerDelegate\n*L\n111#1:143\n111#1:133,9\n111#1:142\n111#1:144\n111#1:145\n*E\n"})
public final class c implements PluginRegistry.ActivityResultListener {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int k = (d.class.hashCode() + 43) & 65535;
    private static final int l = (d.class.hashCode() + 83) & 65535;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final Activity activity;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private MethodChannel.Result pendingResult;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private boolean isMultipleSelection;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private boolean loadDataToMemory;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    private String type;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private int compressionQuality;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    private ArrayList<String> allowedExtensions;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    private EventChannel.EventSink eventSink;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @Nullable
    private byte[] bytes;

    /* JADX INFO: renamed from: sg0.c$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u00108\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lsg0/c$a;", "", "<init>", "()V", "Lio/flutter/plugin/common/MethodChannel$Result;", "result", "", "a", "(Lio/flutter/plugin/common/MethodChannel$Result;)V", "", "REQUEST_CODE", "I", "b", "()I", "SAVE_FILE_CODE", "c", "", "TAG", "Ljava/lang/String;", "file_picker_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(@NotNull MethodChannel.Result result) {
            Intrinsics.checkNotNullParameter(result, "result");
            result.error("already_active", "File picker is already active", (Object) null);
        }

        public final int b() {
            return c.k;
        }

        public final int c() {
            return c.l;
        }

        private Companion() {
        }
    }

    public c(@NotNull Activity activity, @Nullable MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
        this.pendingResult = result;
    }

    private final void d() {
        this.pendingResult = null;
    }

    private final void e(final boolean status) {
        if (this.eventSink == null || Intrinsics.areEqual(this.type, "dir")) {
            return;
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: sg0.b
            @Override // java.lang.Runnable
            public final void run() {
                c.f(this.a, status);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(c cVar, boolean z) {
        EventChannel.EventSink eventSink = cVar.eventSink;
        if (eventSink != null) {
            eventSink.success(Boolean.valueOf(z));
        }
    }

    private final boolean l(int resultCode, Intent data) {
        if (resultCode != -1) {
            if (resultCode != 0) {
                return false;
            }
            h(null);
            return true;
        }
        e(true);
        e eVar = e.a;
        Activity activity = this.activity;
        int i = this.compressionQuality;
        boolean z = this.loadDataToMemory;
        String str = this.type;
        if (str == null) {
            str = "";
        }
        eVar.y(this, activity, data, i, z, str);
        return true;
    }

    private final boolean m(int resultCode, Intent data) {
        if (resultCode == -1) {
            return o(data != null ? data.getData() : null);
        }
        if (resultCode != 0) {
            return false;
        }
        h(null);
        return false;
    }

    private final boolean o(Uri uri) {
        if (uri == null) {
            return false;
        }
        e(true);
        try {
            Uri uriE = e.a.E(this.activity, uri, this.bytes);
            if (uriE != null) {
                uri = uriE;
            }
            h(uri.getPath());
            return true;
        } catch (IOException e) {
            LogInstrumentation.e("FilePickerDelegate", "Error while saving file", e);
            g("Error while saving file", e.getMessage());
            return false;
        }
    }

    public final void g(@NotNull String errorCode, @Nullable String errorMessage) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        e(false);
        MethodChannel.Result result = this.pendingResult;
        if (result != null) {
            result.error(errorCode, errorMessage, (Object) null);
        }
        d();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0017  */
    /* JADX WARN: Code duplicated, block: B:15:0x001b  */
    /* JADX WARN: Code duplicated, block: B:16:0x001e  */
    /* JADX WARN: Code duplicated, block: B:18:0x0021  */
    /* JADX WARN: Code duplicated, block: B:21:0x0030  */
    /* JADX WARN: Code duplicated, block: B:23:0x0038  */
    /* JADX WARN: Code duplicated, block: B:24:0x003b  */
    /* JADX WARN: Code duplicated, block: B:26:0x003e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0043  */
    /* JADX WARN: Code duplicated, block: B:33:0x0046 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x002a A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.ArrayList, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    public final void h(@Nullable Object data) {
        ArrayList arrayList;
        ?? arrayList2;
        a aVar;
        HashMap<String, Object> mapA;
        e(false);
        MethodChannel.Result result = this.pendingResult;
        if (result != null) {
            ?? r1 = 0;
            if (data == null) {
                if (data instanceof ArrayList) {
                    arrayList = (ArrayList) data;
                } else {
                    arrayList = null;
                }
                if (arrayList != null) {
                    arrayList2 = new ArrayList();
                    for (Object obj : arrayList) {
                        if (obj instanceof a) {
                            aVar = (a) obj;
                        } else {
                            aVar = null;
                        }
                        if (aVar != null) {
                            mapA = aVar.a();
                        } else {
                            mapA = null;
                        }
                        if (mapA != null) {
                            arrayList2.add(mapA);
                        }
                    }
                    r1 = arrayList2;
                }
            } else {
                arrayList2 = data instanceof String ? data : 0;
                if (arrayList2 == 0) {
                    if (data instanceof ArrayList) {
                        arrayList = (ArrayList) data;
                    } else {
                        arrayList = null;
                    }
                    if (arrayList != null) {
                        arrayList2 = new ArrayList();
                        while (r6.hasNext()) {
                            if (obj instanceof a) {
                                aVar = (a) obj;
                            } else {
                                aVar = null;
                            }
                            if (aVar != null) {
                                mapA = aVar.a();
                            } else {
                                mapA = null;
                            }
                            if (mapA != null) {
                                arrayList2.add(mapA);
                            }
                        }
                        r1 = arrayList2;
                    }
                } else {
                    r1 = arrayList2;
                }
            }
            result.success((Object) r1);
            d();
        }
    }

    @NotNull
    /* JADX INFO: renamed from: i, reason: from getter */
    public final Activity getActivity() {
        return this.activity;
    }

    @Nullable
    public final ArrayList<String> j() {
        return this.allowedExtensions;
    }

    @Nullable
    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final boolean getIsMultipleSelection() {
        return this.isMultipleSelection;
    }

    public boolean onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        if (requestCode == l) {
            return m(resultCode, data);
        }
        if (requestCode == k) {
            return l(resultCode, data);
        }
        g("unknown_activity", "Unknown activity error, please file an issue.");
        return false;
    }

    public final void p(@Nullable ArrayList<String> arrayList) {
        this.allowedExtensions = arrayList;
    }

    public final void q(@Nullable byte[] bArr) {
        this.bytes = bArr;
    }

    public final void r(int i) {
        this.compressionQuality = i;
    }

    public final void s(@Nullable EventChannel.EventSink eventSink) {
        this.eventSink = eventSink;
    }

    public final void t(boolean z) {
        this.loadDataToMemory = z;
    }

    public final void u(boolean z) {
        this.isMultipleSelection = z;
    }

    public final boolean v(@NotNull MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (this.pendingResult != null) {
            return false;
        }
        this.pendingResult = result;
        return true;
    }

    public final void w(@Nullable String str) {
        this.type = str;
    }

    public /* synthetic */ c(Activity activity, MethodChannel.Result result, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(activity, (i & 2) != 0 ? null : result);
    }
}
