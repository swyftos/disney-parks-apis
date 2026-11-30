package aj0;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u0000 #2\u00020\u00012\u00020\u0002:\u0001!B\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tR\u001c\u0010\r\u001a\n \n*\u0004\u0018\u00010\u00030\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R\u001c\u0010\u0017\u001a\n \n*\u0004\u0018\u00010\u00070\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0012R\u0017\u0010\u0019\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0018\u0010\tR\u0017\u0010\u001b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0012\u001a\u0004\b\u0016\u0010\tR\u001a\u0010\u001e\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0012\u001a\u0004\b\u001d\u0010\tR\u0014\u0010\u001f\u001a\u00020\u00078\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0011\u0010\tR\u0014\u0010 \u001a\u00020\u00078\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\tR\u0014\u0010\"\u001a\u00020\u00078\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b!\u0010\t¨\u0006$"}, d2 = {"Laj0/a;", "Laj0/c;", "Laj0/d;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "c", "()Ljava/lang/String;", "kotlin.jvm.PlatformType", "b", "Landroid/content/Context;", "applicationContext", "Landroid/content/SharedPreferences;", "Landroid/content/SharedPreferences;", "sharedPreferences", "d", "Ljava/lang/String;", "applicationId", "e", "applicationIdSha256", "f", "applicationIdBase64", "g", "deviceUUID", "h", "deviceApplicationId", "i", "getDeviceId", "deviceId", "osName", "osVersion", "a", "deviceType", "j", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDevice.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Device.kt\ncom/salesforce/android/smi/network/data/model/Device\n+ 2 SharedPreferences.kt\nandroidx/core/content/SharedPreferencesKt\n*L\n1#1,76:1\n40#2,13:77\n*S KotlinDebug\n*F\n+ 1 Device.kt\ncom/salesforce/android/smi/network/data/model/Device\n*L\n65#1:77,13\n*E\n"})
public final class a implements c, d {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final /* synthetic */ b a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Context applicationContext;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final SharedPreferences sharedPreferences;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final String applicationId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final String applicationIdSha256;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final String applicationIdBase64;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final String deviceUUID;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final String deviceApplicationId;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final String deviceId;

    /* JADX INFO: renamed from: aj0.a$a, reason: collision with other inner class name and from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Laj0/a$a;", "Lqh0/h;", "Laj0/a;", "Landroid/content/Context;", "<init>", "()V", "", "SHARED_PREFS_NAME", "Ljava/lang/String;", "SHARED_PREFS_KEY_DEVICE_ID", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion extends kn0.h<a, Context> {

        /* JADX INFO: renamed from: aj0.a$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final /* synthetic */ class C0001a extends FunctionReferenceImpl implements Function1<Context, a> {
            public static final C0001a a = new C0001a();

            C0001a() {
                super(1, a.class, "<init>", "<init>(Landroid/content/Context;)V", 0);
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final a invoke(Context context) {
                Intrinsics.checkNotNullParameter(context, "p0");
                return new a(context);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
            super(C0001a.a, null, null, 6, null);
        }
    }

    public a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = b.a;
        Context applicationContext = context.getApplicationContext();
        this.applicationContext = applicationContext;
        SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("com.salesforce.android.smi.core", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.sharedPreferences = sharedPreferences;
        String packageName = applicationContext.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        this.applicationId = packageName;
        kn0.b bVar = kn0.b.a;
        String strC = bVar.c(packageName);
        this.applicationIdSha256 = strC;
        byte[] bytes = strC.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        String strEncodeToString = Base64.encodeToString(bytes, 2);
        this.applicationIdBase64 = strEncodeToString;
        String string = sharedPreferences.getString("unique_device_id", null);
        string = string == null ? c() : string;
        this.deviceUUID = string;
        this.deviceApplicationId = bVar.c(string + ":" + packageName);
        this.deviceId = string + ":" + strEncodeToString;
    }

    private final String c() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        editorEdit.putString("unique_device_id", string);
        editorEdit.apply();
        return string;
    }

    @Override // aj0.c
    public String a() {
        return this.a.a();
    }

    @Override // aj0.c
    public String d() {
        return this.a.d();
    }

    @Override // aj0.c
    public String e() {
        return this.a.e();
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getDeviceApplicationId() {
        return this.deviceApplicationId;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getDeviceUUID() {
        return this.deviceUUID;
    }

    @Override // aj0.d
    public String getDeviceId() {
        return this.deviceId;
    }
}
