package rrdmyaixwdidvtq;

import android.location.Location;
import com.inmobile.MalwareLog;
import com.inmobile.sse.models.AccelerometerData;
import java.util.ArrayList;
import java.util.List;
import jq0.DisplayInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import kotlinx.serialization.json.JsonArray;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b0\n\u0002\u0010!\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001:\u0002]^B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\u0006\b\u0000\u0010\u0004\u0018\u00012\u0006\u0010\u0006\u001a\u00020\u0005H\u0082\b¢\u0006\u0004\b\b\u0010\tR\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00078\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00078\u0006¢\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u0011\u0010\u000eR#\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u00078\u0006¢\u0006\f\n\u0004\b\u0014\u0010\f\u001a\u0004\b\u0015\u0010\u000eR\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00078\u0006¢\u0006\f\n\u0004\b\u0017\u0010\f\u001a\u0004\b\u0018\u0010\u000eR\u001f\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\f\u001a\u0004\b\u001b\u0010\u000eR\u001f\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\f\u001a\u0004\b\u001d\u0010\u000eR\u001f\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\f\u001a\u0004\b\u001f\u0010\u000eR\u001f\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00078\u0006¢\u0006\f\n\u0004\b \u0010\f\u001a\u0004\b!\u0010\u000eR\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u00078\u0006¢\u0006\f\n\u0004\b#\u0010\f\u001a\u0004\b$\u0010\u000eR\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00050\u00078\u0006¢\u0006\f\n\u0004\b%\u0010\f\u001a\u0004\b&\u0010\u000eR#\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00120\u00078\u0006¢\u0006\f\n\u0004\b'\u0010\f\u001a\u0004\b(\u0010\u000eR\u001f\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)0\u00078\u0006¢\u0006\f\n\u0004\b*\u0010\f\u001a\u0004\b+\u0010\u000eR\u001f\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)0\u00078\u0006¢\u0006\f\n\u0004\b,\u0010\f\u001a\u0004\b-\u0010\u000eR\u001f\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)0\u00078\u0006¢\u0006\f\n\u0004\b.\u0010\f\u001a\u0004\b/\u0010\u000eR\u001f\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00078\u0006¢\u0006\f\n\u0004\b0\u0010\f\u001a\u0004\b1\u0010\u000eR\u001f\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00078\u0006¢\u0006\f\n\u0004\b2\u0010\f\u001a\u0004\b3\u0010\u000eR\u001f\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00078\u0006¢\u0006\f\n\u0004\b4\u0010\f\u001a\u0004\b5\u0010\u000eR\u001f\u00106\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00078\u0006¢\u0006\f\n\u0004\b6\u0010\f\u001a\u0004\b7\u0010\u000eR\u001f\u00108\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00078\u0006¢\u0006\f\n\u0004\b8\u0010\f\u001a\u0004\b9\u0010\u000eR\u001f\u0010:\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00078\u0006¢\u0006\f\n\u0004\b:\u0010\f\u001a\u0004\b;\u0010\u000eR\u001f\u0010<\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00078\u0006¢\u0006\f\n\u0004\b<\u0010\f\u001a\u0004\b=\u0010\u000eR\u001f\u0010>\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00078\u0006¢\u0006\f\n\u0004\b>\u0010\f\u001a\u0004\b?\u0010\u000eR\u001f\u0010@\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00078\u0006¢\u0006\f\n\u0004\b@\u0010\f\u001a\u0004\bA\u0010\u000eR\u001f\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)0\u00078\u0006¢\u0006\f\n\u0004\bB\u0010\f\u001a\u0004\bC\u0010\u000eR\u001f\u0010D\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00078\u0006¢\u0006\f\n\u0004\bD\u0010\f\u001a\u0004\bE\u0010\u000eR\u001f\u0010F\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00078\u0006¢\u0006\f\n\u0004\bF\u0010\f\u001a\u0004\bG\u0010\u000eR\u001f\u0010H\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00078\u0006¢\u0006\f\n\u0004\bH\u0010\f\u001a\u0004\bI\u0010\u000eR\u001f\u0010J\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00078\u0006¢\u0006\f\n\u0004\bJ\u0010\f\u001a\u0004\bK\u0010\u000eR\u001f\u0010L\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00078\u0006¢\u0006\f\n\u0004\bL\u0010\f\u001a\u0004\bM\u0010\u000eR\u001f\u0010N\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00078\u0006¢\u0006\f\n\u0004\bN\u0010\f\u001a\u0004\bO\u0010\u000eR\u001f\u0010P\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00078\u0006¢\u0006\f\n\u0004\bP\u0010\f\u001a\u0004\bQ\u0010\u000eR\u001f\u0010R\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)0\u00078\u0006¢\u0006\f\n\u0004\bR\u0010\f\u001a\u0004\bS\u0010\u000eR\u001f\u0010T\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00078\u0006¢\u0006\f\n\u0004\bT\u0010\f\u001a\u0004\bU\u0010\u000eR\u001f\u0010V\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00078\u0006¢\u0006\f\n\u0004\bV\u0010\f\u001a\u0004\bW\u0010\u000eR\u001f\u0010X\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00078\u0006¢\u0006\f\n\u0004\bX\u0010\f\u001a\u0004\bY\u0010\u000eR\u001e\u0010[\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\¨\u0006_"}, d2 = {"Lcom/inmobile/sse/datacollection/providers/DataIdentifiers;", "", "<init>", "()V", "T", "", "name", "Lcom/inmobile/sse/datacollection/providers/DataIdentifier;", "datumId", "(Ljava/lang/String;)Lcom/inmobile/sse/datacollection/providers/DataIdentifier;", "Lcom/inmobile/sse/models/AccelerometerData;", "ACCELEROMETER_GYRO_DATA", "Lcom/inmobile/sse/datacollection/providers/DataIdentifier;", "getACCELEROMETER_GYRO_DATA", "()Lcom/inmobile/sse/datacollection/providers/DataIdentifier;", "Lcom/inmobile/sse/datacollection/snapshots/models/AccelerometerModel;", "ACCELEROMETER_SNAPSHOT", "getACCELEROMETER_SNAPSHOT", "", "Lcom/inmobile/sse/datacollection/snapshots/models/DisplayInfo;", "DISPLAY_INFO", "getDISPLAY_INFO", "", "FRIDA_DETECTED", "getFRIDA_DETECTED", "Landroid/location/Location;", "LOCATION_LAST_KNOWN_GPS", "getLOCATION_LAST_KNOWN_GPS", "LOCATION_LAST_KNOWN_NETWORK", "getLOCATION_LAST_KNOWN_NETWORK", "LOCATION_POLLED_GPS", "getLOCATION_POLLED_GPS", "LOCATION_POLLED_NETWORK", "getLOCATION_POLLED_NETWORK", "Lcom/inmobile/MalwareLog;", "MALWARE_REPORT", "getMALWARE_REPORT", "MALWARE_SIGFILE_VERSION", "getMALWARE_SIGFILE_VERSION", "TELEPHONE_NUMBERS", "getTELEPHONE_NUMBERS", "", "TELEPHONY_CELL_TOWER_ID", "getTELEPHONY_CELL_TOWER_ID", "TELEPHONY_CELL_TOWER_LATITUDE", "getTELEPHONY_CELL_TOWER_LATITUDE", "TELEPHONY_CELL_TOWER_LONGITUDE", "getTELEPHONY_CELL_TOWER_LONGITUDE", "TELEPHONY_GROUP_IDENTIFIER_LEVEL1", "getTELEPHONY_GROUP_IDENTIFIER_LEVEL1", "TELEPHONY_HAS_ICC_CARD", "getTELEPHONY_HAS_ICC_CARD", "TELEPHONY_HEARING_AID_COMPATIBLE", "getTELEPHONY_HEARING_AID_COMPATIBLE", "TELEPHONY_ISO_COUNTRY_CODE", "getTELEPHONY_ISO_COUNTRY_CODE", "TELEPHONY_IS_NETWORK_ROAMING", "getTELEPHONY_IS_NETWORK_ROAMING", "TELEPHONY_IS_SMS_CAPABLE", "getTELEPHONY_IS_SMS_CAPABLE", "TELEPHONY_IS_TTY_MODE_SUPPORTED", "getTELEPHONY_IS_TTY_MODE_SUPPORTED", "TELEPHONY_IS_VOICE_CAPABLE", "getTELEPHONY_IS_VOICE_CAPABLE", "TELEPHONY_IS_WORLD_PHONE", "getTELEPHONY_IS_WORLD_PHONE", "TELEPHONY_LOCAL_AREA_CODE", "getTELEPHONY_LOCAL_AREA_CODE", "TELEPHONY_MMS_USER_AGENT", "getTELEPHONY_MMS_USER_AGENT", "TELEPHONY_MMS_USER_AGENT_PROFILE", "getTELEPHONY_MMS_USER_AGENT_PROFILE", "TELEPHONY_MOBILE_COUNTRY_CODE", "getTELEPHONY_MOBILE_COUNTRY_CODE", "TELEPHONY_MOBILE_NETWORK_CODE", "getTELEPHONY_MOBILE_NETWORK_CODE", "TELEPHONY_NETWORK_COUNTRY_ISO", "getTELEPHONY_NETWORK_COUNTRY_ISO", "TELEPHONY_NETWORK_NAME", "getTELEPHONY_NETWORK_NAME", "TELEPHONY_NETWORK_TYPE", "getTELEPHONY_NETWORK_TYPE", "TELEPHONY_PHONE_COUNT", "getTELEPHONY_PHONE_COUNT", "TELEPHONY_PHONE_TYPE", "getTELEPHONY_PHONE_TYPE", "TELEPHONY_SIM_STATE", "getTELEPHONY_SIM_STATE", "TELEPHONY_SUBSCRIBER_ID", "getTELEPHONY_SUBSCRIBER_ID", "", "allIDs", "Ljava/util/List;", "DeviceIDs", "LogIDs", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDataIdentifiers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataIdentifiers.kt\ncom/inmobile/sse/datacollection/providers/DataIdentifiers\n*L\n1#1,120:1\n109#1,3:121\n109#1,3:124\n109#1,3:127\n109#1,3:130\n109#1,3:133\n109#1,3:136\n109#1,3:139\n109#1,3:142\n109#1,3:145\n109#1,3:148\n109#1,3:151\n109#1,3:154\n109#1,3:157\n109#1,3:160\n109#1,3:163\n109#1,3:166\n109#1,3:169\n109#1,3:172\n109#1,3:175\n109#1,3:178\n109#1,3:181\n109#1,3:184\n109#1,3:187\n109#1,3:190\n109#1,3:193\n109#1,3:196\n109#1,3:199\n109#1,3:202\n109#1,3:205\n109#1,3:208\n109#1,3:211\n109#1,3:214\n109#1,3:217\n109#1,3:220\n109#1,3:223\n*S KotlinDebug\n*F\n+ 1 DataIdentifiers.kt\ncom/inmobile/sse/datacollection/providers/DataIdentifiers\n*L\n16#1:121,3\n17#1:124,3\n19#1:127,3\n23#1:130,3\n25#1:133,3\n26#1:136,3\n27#1:139,3\n28#1:142,3\n31#1:145,3\n34#1:148,3\n36#1:151,3\n38#1:154,3\n39#1:157,3\n40#1:160,3\n41#1:163,3\n42#1:166,3\n45#1:169,3\n48#1:172,3\n49#1:175,3\n50#1:178,3\n51#1:181,3\n52#1:184,3\n53#1:187,3\n54#1:190,3\n55#1:193,3\n56#1:196,3\n57#1:199,3\n61#1:202,3\n62#1:205,3\n63#1:208,3\n64#1:211,3\n65#1:214,3\n66#1:217,3\n67#1:220,3\n68#1:223,3\n*E\n"})
public final class a {

    @NotNull
    private static final jq0.o<String> A;

    @NotNull
    private static final jq0.o<String> B;

    @NotNull
    private static final jq0.o<String> C;

    @NotNull
    private static final jq0.o<Integer> D;

    @NotNull
    private static final jq0.o<Boolean> E;

    @NotNull
    private static final jq0.o<Boolean> F;

    @NotNull
    private static final jq0.o<Boolean> G;

    @NotNull
    private static final jq0.o<Boolean> H;

    @NotNull
    private static final jq0.o<Boolean> I;

    @NotNull
    private static final jq0.o<Boolean> J;

    @NotNull
    private static final jq0.o<Boolean> K;
    public static int L = 96;
    public static int M = 0;
    public static int N = 1;
    public static int O = 2;

    @NotNull
    public static final a a = new a();

    @NotNull
    private static final List<jq0.o<?>> b = new ArrayList();

    @NotNull
    private static final jq0.o<jq0.m> c;

    @NotNull
    private static final jq0.o<AccelerometerData> d;

    @NotNull
    private static final jq0.o<List<DisplayInfo>> e;

    @NotNull
    private static final jq0.o<Boolean> f;

    @NotNull
    private static final jq0.o<Location> g;

    @NotNull
    private static final jq0.o<Location> h;

    @NotNull
    private static final jq0.o<Location> i;

    @NotNull
    private static final jq0.o<Location> j;

    @NotNull
    private static final jq0.o<MalwareLog> k;

    @NotNull
    private static final jq0.o<String> l;

    @NotNull
    private static final jq0.o<List<String>> m;

    @NotNull
    private static final jq0.o<Integer> n;

    @NotNull
    private static final jq0.o<Integer> o;

    @NotNull
    private static final jq0.o<String> p;

    @NotNull
    private static final jq0.o<String> q;

    @NotNull
    private static final jq0.o<String> r;

    @NotNull
    private static final jq0.o<Integer> s;

    @NotNull
    private static final jq0.o<Integer> t;

    @NotNull
    private static final jq0.o<String> u;

    @NotNull
    private static final jq0.o<String> v;

    @NotNull
    private static final jq0.o<String> w;

    @NotNull
    private static final jq0.o<String> x;

    @NotNull
    private static final jq0.o<String> y;

    @NotNull
    private static final jq0.o<String> z;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b1\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0007\u001a\u0004\b\u000b\u0010\tR\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u0007\u001a\u0004\b\r\u0010\tR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0007\u001a\u0004\b\u000f\u0010\tR\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0007\u001a\u0004\b\u0011\u0010\tR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0007\u001a\u0004\b\u0013\u0010\tR\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0007\u001a\u0004\b\u0015\u0010\tR\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0007\u001a\u0004\b\u0017\u0010\tR\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0007\u001a\u0004\b\u0019\u0010\tR\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0007\u001a\u0004\b\u001b\u0010\tR\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0007\u001a\u0004\b\u001d\u0010\tR\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0007\u001a\u0004\b\u001f\u0010\tR\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u0007\u001a\u0004\b!\u0010\tR\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010\u0007\u001a\u0004\b#\u0010\tR\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b$\u0010\u0007\u001a\u0004\b%\u0010\tR\u001d\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b&\u0010\u0007\u001a\u0004\b'\u0010\tR\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b(\u0010\u0007\u001a\u0004\b)\u0010\tR\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b*\u0010\u0007\u001a\u0004\b+\u0010\tR\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b,\u0010\u0007\u001a\u0004\b-\u0010\tR\u001d\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b.\u0010\u0007\u001a\u0004\b/\u0010\tR\u001d\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b0\u0010\u0007\u001a\u0004\b1\u0010\tR\u001d\u00102\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b2\u0010\u0007\u001a\u0004\b3\u0010\tR\u001d\u00104\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b4\u0010\u0007\u001a\u0004\b5\u0010\t¨\u00066"}, d2 = {"Lcom/inmobile/sse/datacollection/providers/DataIdentifiers$LogIDs;", "", "<init>", "()V", "Lcom/inmobile/sse/datacollection/providers/DataIdentifier;", "Lkotlinx/serialization/json/JsonArray;", "ACCELEROMETER_LOGS", "Lcom/inmobile/sse/datacollection/providers/DataIdentifier;", "getACCELEROMETER_LOGS", "()Lcom/inmobile/sse/datacollection/providers/DataIdentifier;", "APP_ACTIVITY_HISTORY_LOGS", "getAPP_ACTIVITY_HISTORY_LOGS", "AUGMENTED_DEVICE_INFO_LOGS", "getAUGMENTED_DEVICE_INFO_LOGS", "BATTERY_INFO_LOGS", "getBATTERY_INFO_LOGS", "BLUETOOTH_INFO_LOGS", "getBLUETOOTH_INFO_LOGS", "CAMERA_INFO_LOGS", "getCAMERA_INFO_LOGS", "DEVICE_ACCESS_LOGS", "getDEVICE_ACCESS_LOGS", "DEVICE_INFO_LOGS", "getDEVICE_INFO_LOGS", "GPS_LOCATION_LOGS", "getGPS_LOCATION_LOGS", "GRANTED_PERMISSIONS_LOGS", "getGRANTED_PERMISSIONS_LOGS", "MALWARE_INFO_LOG", "getMALWARE_INFO_LOG", "NET_DATA_USAGE_LOGS", "getNET_DATA_USAGE_LOGS", "POLLING_GPS_LOCATION_LOGS", "getPOLLING_GPS_LOCATION_LOGS", "POWER_MANAGER_LOGS", "getPOWER_MANAGER_LOGS", "ROOT_CHECK_LOGS", "getROOT_CHECK_LOGS", "ROOT_DEEP_CHECK_LOGS", "getROOT_DEEP_CHECK_LOGS", "SCREEN_LOGS", "getSCREEN_LOGS", "SPOOF_HISTORY_LOGS", "getSPOOF_HISTORY_LOGS", "SYSTEM_SETTINGS_LOGS", "getSYSTEM_SETTINGS_LOGS", "TELEPHONY_INFO_LOGS", "getTELEPHONY_INFO_LOGS", "WHITEBOX_POLICY_LOGS", "getWHITEBOX_POLICY_LOGS", "WIFI_CONNECTION_LOGS", "getWIFI_CONNECTION_LOGS", "WIFI_NEIGHBOR_LOGS", "getWIFI_NEIGHBOR_LOGS", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDataIdentifiers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataIdentifiers.kt\ncom/inmobile/sse/datacollection/providers/DataIdentifiers$LogIDs\n+ 2 DataIdentifiers.kt\ncom/inmobile/sse/datacollection/providers/DataIdentifiers\n*L\n1#1,120:1\n109#2,3:121\n109#2,3:124\n109#2,3:127\n109#2,3:130\n109#2,3:133\n109#2,3:136\n109#2,3:139\n109#2,3:142\n109#2,3:145\n109#2,3:148\n109#2,3:151\n109#2,3:154\n109#2,3:157\n109#2,3:160\n109#2,3:163\n109#2,3:166\n109#2,3:169\n109#2,3:172\n109#2,3:175\n109#2,3:178\n109#2,3:181\n109#2,3:184\n109#2,3:187\n*S KotlinDebug\n*F\n+ 1 DataIdentifiers.kt\ncom/inmobile/sse/datacollection/providers/DataIdentifiers$LogIDs\n*L\n71#1:121,3\n72#1:124,3\n73#1:127,3\n74#1:130,3\n75#1:133,3\n76#1:136,3\n77#1:139,3\n78#1:142,3\n79#1:145,3\n80#1:148,3\n81#1:151,3\n82#1:154,3\n83#1:157,3\n84#1:160,3\n85#1:163,3\n86#1:166,3\n87#1:169,3\n88#1:172,3\n89#1:175,3\n90#1:178,3\n91#1:181,3\n92#1:184,3\n93#1:187,3\n*E\n"})
    public static final class C0013a {
        public static int A = 1;
        public static int B = 2;

        @NotNull
        public static final C0013a a = new C0013a();

        @NotNull
        private static final jq0.o<JsonArray> b;

        @NotNull
        private static final jq0.o<JsonArray> c;

        @NotNull
        private static final jq0.o<JsonArray> d;

        @NotNull
        private static final jq0.o<JsonArray> e;

        @NotNull
        private static final jq0.o<JsonArray> f;

        @NotNull
        private static final jq0.o<JsonArray> g;

        @NotNull
        private static final jq0.o<JsonArray> h;

        @NotNull
        private static final jq0.o<JsonArray> i;

        @NotNull
        private static final jq0.o<JsonArray> j;

        @NotNull
        private static final jq0.o<JsonArray> k;

        @NotNull
        private static final jq0.o<JsonArray> l;

        @NotNull
        private static final jq0.o<JsonArray> m;

        @NotNull
        private static final jq0.o<JsonArray> n;

        @NotNull
        private static final jq0.o<JsonArray> o;

        @NotNull
        private static final jq0.o<JsonArray> p;

        @NotNull
        private static final jq0.o<JsonArray> q;

        @NotNull
        private static final jq0.o<JsonArray> r;

        @NotNull
        private static final jq0.o<JsonArray> s;

        @NotNull
        private static final jq0.o<JsonArray> t;

        @NotNull
        private static final jq0.o<JsonArray> u;

        @NotNull
        private static final jq0.o<JsonArray> v;

        @NotNull
        private static final jq0.o<JsonArray> w;

        @NotNull
        private static final jq0.o<JsonArray> x;
        public static int y = 68;
        public static int z;

        static {
            a aVar = a.a;
            jq0.o<JsonArray> oVar = new jq0.o<>("accelerometer_logs", Reflection.typeOf(JsonArray.class));
            a.J().add(oVar);
            b = oVar;
            jq0.o<JsonArray> oVar2 = new jq0.o<>("app_activity_history_logs", Reflection.typeOf(JsonArray.class));
            a.J().add(oVar2);
            c = oVar2;
            jq0.o<JsonArray> oVar3 = new jq0.o<>("augmented_device_info_logs", Reflection.typeOf(JsonArray.class));
            a.J().add(oVar3);
            d = oVar3;
            jq0.o<JsonArray> oVar4 = new jq0.o<>("battery_info_logs", Reflection.typeOf(JsonArray.class));
            a.J().add(oVar4);
            e = oVar4;
            jq0.o<JsonArray> oVar5 = new jq0.o<>("bluetooth_info_logs", Reflection.typeOf(JsonArray.class));
            a.J().add(oVar5);
            f = oVar5;
            jq0.o<JsonArray> oVar6 = new jq0.o<>("camera_info_logs", Reflection.typeOf(JsonArray.class));
            a.J().add(oVar6);
            g = oVar6;
            jq0.o<JsonArray> oVar7 = new jq0.o<>("device_access_logs", Reflection.typeOf(JsonArray.class));
            a.J().add(oVar7);
            h = oVar7;
            jq0.o<JsonArray> oVar8 = new jq0.o<>("device_info_logs", Reflection.typeOf(JsonArray.class));
            a.J().add(oVar8);
            i = oVar8;
            jq0.o<JsonArray> oVar9 = new jq0.o<>("gps_location_logs", Reflection.typeOf(JsonArray.class));
            a.J().add(oVar9);
            j = oVar9;
            jq0.o<JsonArray> oVar10 = new jq0.o<>("polling_gps_location_logs", Reflection.typeOf(JsonArray.class));
            List listJ = a.J();
            int i2 = y;
            if ((i2 * (A + i2)) % B != 0) {
                y = 56;
                z = d();
            }
            listJ.add(oVar10);
            k = oVar10;
            jq0.o<JsonArray> oVar11 = new jq0.o<>("granted_permissions_logs", Reflection.typeOf(JsonArray.class));
            a.J().add(oVar11);
            l = oVar11;
            jq0.o<JsonArray> oVar12 = new jq0.o<>("malware_info_logs", Reflection.typeOf(JsonArray.class));
            a.J().add(oVar12);
            m = oVar12;
            jq0.o<JsonArray> oVar13 = new jq0.o<>("net_data_usage_logs", Reflection.typeOf(JsonArray.class));
            a.J().add(oVar13);
            n = oVar13;
            jq0.o<JsonArray> oVar14 = new jq0.o<>("power_manager_logs", Reflection.typeOf(JsonArray.class));
            a.J().add(oVar14);
            o = oVar14;
            KType kTypeTypeOf = Reflection.typeOf(JsonArray.class);
            int i3 = y;
            if ((i3 * (A + i3)) % B != 0) {
                y = d();
                z = d();
            }
            jq0.o<JsonArray> oVar15 = new jq0.o<>("root_check_logs", kTypeTypeOf);
            a.J().add(oVar15);
            p = oVar15;
            jq0.o<JsonArray> oVar16 = new jq0.o<>("root_deep_check_logs", Reflection.typeOf(JsonArray.class));
            int i4 = y;
            if ((i4 * (A + i4)) % b() != 0) {
                y = d();
                z = d();
            }
            a.J().add(oVar16);
            q = oVar16;
            jq0.o<JsonArray> oVar17 = new jq0.o<>("screen_logs", Reflection.typeOf(JsonArray.class));
            a.J().add(oVar17);
            r = oVar17;
            jq0.o<JsonArray> oVar18 = new jq0.o<>("spoof_history_logs", Reflection.typeOf(JsonArray.class));
            a.J().add(oVar18);
            int i5 = y;
            if (((A + i5) * i5) % B != z) {
                y = d();
                z = 10;
            }
            s = oVar18;
            jq0.o<JsonArray> oVar19 = new jq0.o<>("system_settings_logs", Reflection.typeOf(JsonArray.class));
            a.J().add(oVar19);
            t = oVar19;
            jq0.o<JsonArray> oVar20 = new jq0.o<>("telephony_info_logs", Reflection.typeOf(JsonArray.class));
            a.J().add(oVar20);
            int i6 = y;
            if ((i6 * (A + i6)) % B != 0) {
                y = 48;
                z = 3;
            }
            u = oVar20;
            jq0.o<JsonArray> oVar21 = new jq0.o<>("whitebox_policy_logs", Reflection.typeOf(JsonArray.class));
            a.J().add(oVar21);
            v = oVar21;
            jq0.o<JsonArray> oVar22 = new jq0.o<>("wifi_connection_logs", Reflection.typeOf(JsonArray.class));
            a.J().add(oVar22);
            w = oVar22;
            jq0.o<JsonArray> oVar23 = new jq0.o<>("wifi_neighbor_logs", Reflection.typeOf(JsonArray.class));
            a.J().add(oVar23);
            x = oVar23;
        }

        private C0013a() {
        }

        public static int a() {
            return 0;
        }

        public static int b() {
            return 2;
        }

        public static int c() {
            return 1;
        }

        public static int d() {
            return 31;
        }

        @NotNull
        public final jq0.o<JsonArray> e() {
            jq0.o<JsonArray> oVar = m;
            int i2 = y;
            if ((i2 * (A + i2)) % B != 0) {
                y = 37;
                z = d();
                int i3 = y;
                if ((i3 * (c() + i3)) % b() != 0) {
                    y = d();
                    z = d();
                }
            }
            return oVar;
        }

        @NotNull
        public final jq0.o<JsonArray> f() {
            jq0.o<JsonArray> oVar = t;
            int i2 = y;
            int i3 = A;
            int i4 = B;
            int i5 = ((i2 + i3) * i2) % i4;
            int i6 = z;
            if ((i2 * (i3 + i2)) % i4 != 0) {
                y = d();
                z = d();
            }
            if (i5 != i6) {
                y = d();
                z = 26;
            }
            return oVar;
        }

        @NotNull
        public final jq0.o<JsonArray> g() {
            jq0.o<JsonArray> oVar = p;
            int i2 = y;
            if ((i2 * (A + i2)) % B != 0) {
                y = d();
                z = 57;
            }
            return oVar;
        }

        @NotNull
        public final jq0.o<JsonArray> h() {
            int i2 = y;
            if (((A + i2) * i2) % b() != z) {
                y = d();
                z = d();
            }
            jq0.o<JsonArray> oVar = r;
            int i3 = y;
            if ((i3 * (A + i3)) % b() != 0) {
                y = d();
                z = d();
            }
            return oVar;
        }

        @NotNull
        public final jq0.o<JsonArray> i() {
            if (((y + c()) * y) % b() != z) {
                y = d();
                z = d();
            }
            return b;
        }

        @NotNull
        public final jq0.o<JsonArray> j() {
            jq0.o<JsonArray> oVar = f;
            int i2 = y;
            if (((A + i2) * i2) % B != a()) {
                y = d();
                z = d();
            }
            int i3 = y;
            if (((A + i3) * i3) % B != z) {
                y = d();
                z = d();
            }
            return oVar;
        }

        @NotNull
        public final jq0.o<JsonArray> k() {
            jq0.o<JsonArray> oVar = l;
            int i2 = y;
            if ((i2 * (A + i2)) % B != 0) {
                y = d();
                z = 27;
            }
            return oVar;
        }

        @NotNull
        public final jq0.o<JsonArray> l() {
            int i2 = y;
            int i3 = A;
            int i4 = (i2 + i3) * i2;
            int i5 = i2 * (i3 + i2);
            int i6 = B;
            if (i5 % i6 != 0) {
                y = 53;
                z = 77;
            }
            if (i4 % i6 != 0) {
                y = d();
                z = d();
            }
            return g;
        }

        @NotNull
        public final jq0.o<JsonArray> m() {
            int i2 = y;
            if (((A + i2) * i2) % B != z) {
                y = 57;
                z = 8;
            }
            return o;
        }

        @NotNull
        public final jq0.o<JsonArray> n() {
            jq0.o<JsonArray> oVar = i;
            int i2 = y;
            if ((i2 * (A + i2)) % B != 0) {
                y = d();
                z = 6;
            }
            return oVar;
        }

        @NotNull
        public final jq0.o<JsonArray> o() {
            jq0.o<JsonArray> oVar = q;
            int i2 = y;
            int i3 = A;
            if (((c() + i2) * i2) % B != 0) {
                y = d();
                z = d();
            }
            if (((i2 + i3) * y) % B != z) {
                y = d();
                z = d();
            }
            return oVar;
        }

        @NotNull
        public final jq0.o<JsonArray> p() {
            jq0.o<JsonArray> oVar = u;
            int i2 = y;
            if ((i2 * (c() + i2)) % B != 0) {
                y = d();
                z = d();
            }
            return oVar;
        }

        @NotNull
        public final jq0.o<JsonArray> q() {
            jq0.o<JsonArray> oVar = e;
            int i2 = y;
            if (((A + i2) * i2) % B != z) {
                y = 99;
                z = d();
            }
            return oVar;
        }

        @NotNull
        public final jq0.o<JsonArray> r() {
            return n;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0007\u001a\u0004\b\u000b\u0010\tR\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u0007\u001a\u0004\b\r\u0010\tR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0007\u001a\u0004\b\u000f\u0010\tR\u001f\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0007\u001a\u0004\b\u0011\u0010\tR\u001f\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0007\u001a\u0004\b\u0013\u0010\tR\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0007\u001a\u0004\b\u0015\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/inmobile/sse/datacollection/providers/DataIdentifiers$DeviceIDs;", "", "<init>", "()V", "Lcom/inmobile/sse/datacollection/providers/DataIdentifier;", "", "ADVERTISING", "Lcom/inmobile/sse/datacollection/providers/DataIdentifier;", "getADVERTISING", "()Lcom/inmobile/sse/datacollection/providers/DataIdentifier;", "AFA_TOKEN", "getAFA_TOKEN", "ANDROID_ID", "getANDROID_ID", "ANOMALY", "getANOMALY", "DRM", "getDRM", "GSF", "getGSF", "RESILIENT", "getRESILIENT", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDataIdentifiers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataIdentifiers.kt\ncom/inmobile/sse/datacollection/providers/DataIdentifiers$DeviceIDs\n+ 2 DataIdentifiers.kt\ncom/inmobile/sse/datacollection/providers/DataIdentifiers\n*L\n1#1,120:1\n109#2,3:121\n109#2,3:124\n109#2,3:127\n109#2,3:130\n109#2,3:133\n109#2,3:136\n109#2,3:139\n*S KotlinDebug\n*F\n+ 1 DataIdentifiers.kt\ncom/inmobile/sse/datacollection/providers/DataIdentifiers$DeviceIDs\n*L\n97#1:121,3\n98#1:124,3\n99#1:127,3\n100#1:130,3\n101#1:133,3\n102#1:136,3\n103#1:139,3\n*E\n"})
    public static final class b {

        @NotNull
        public static final b a = new b();

        @NotNull
        private static final jq0.o<String> b;

        @NotNull
        private static final jq0.o<String> c;

        @NotNull
        private static final jq0.o<String> d;

        @NotNull
        private static final jq0.o<String> e;

        @NotNull
        private static final jq0.o<String> f;

        @NotNull
        private static final jq0.o<String> g;

        @NotNull
        private static final jq0.o<String> h;
        public static int i = 13;
        public static int j = 0;
        public static int k = 2;
        public static int l = 1;

        static {
            a aVar = a.a;
            jq0.o<String> oVar = new jq0.o<>("id_afa_token", Reflection.nullableTypeOf(String.class));
            a.J().add(oVar);
            b = oVar;
            jq0.o<String> oVar2 = new jq0.o<>("id_advertising", Reflection.nullableTypeOf(String.class));
            a.J().add(oVar2);
            c = oVar2;
            jq0.o<String> oVar3 = new jq0.o<>("id_android_id", Reflection.nullableTypeOf(String.class));
            a.J().add(oVar3);
            d = oVar3;
            jq0.o<String> oVar4 = new jq0.o<>("id_anomaly", Reflection.typeOf(String.class));
            a.J().add(oVar4);
            e = oVar4;
            jq0.o<String> oVar5 = new jq0.o<>("id_drm", Reflection.nullableTypeOf(String.class));
            if (((c() + l) * c()) % k != j) {
                i = 60;
                j = 70;
            }
            a.J().add(oVar5);
            f = oVar5;
            jq0.o<String> oVar6 = new jq0.o<>("id_gsf", Reflection.nullableTypeOf(String.class));
            a.J().add(oVar6);
            g = oVar6;
            int i2 = i;
            if ((i2 * (l + i2)) % k != 0) {
                i = c();
                j = 85;
            }
            jq0.o<String> oVar7 = new jq0.o<>("id_resilient", Reflection.typeOf(String.class));
            a.J().add(oVar7);
            h = oVar7;
        }

        private b() {
        }

        public static int a() {
            return 2;
        }

        public static int b() {
            return 1;
        }

        public static int c() {
            return 65;
        }

        @NotNull
        public final jq0.o<String> d() {
            int iB = (i + b()) * i;
            int i2 = k;
            if (iB % i2 != j) {
                i = 45;
                if ((45 * (l + 45)) % i2 != 0) {
                    i = 42;
                    j = c();
                }
                j = 66;
            }
            return b;
        }

        @NotNull
        public final jq0.o<String> e() {
            jq0.o<String> oVar = g;
            if (((i + b()) * i) % k != j) {
                i = c();
                int iC = c();
                int i2 = i;
                if ((i2 * (l + i2)) % k != 0) {
                    i = c();
                    j = 61;
                }
                j = iC;
            }
            return oVar;
        }

        @NotNull
        public final jq0.o<String> f() {
            int i2 = i;
            int i3 = l;
            int i4 = k;
            int i5 = ((i2 + i3) * i2) % i4;
            if ((i2 * (i3 + i2)) % i4 != 0) {
                i = 92;
                j = c();
            }
            if (i5 != j) {
                i = c();
                j = c();
            }
            return e;
        }

        @NotNull
        public final jq0.o<String> g() {
            jq0.o<String> oVar = c;
            int i2 = i;
            if ((i2 * (l + i2)) % a() != 0) {
                i = 73;
                j = 13;
                if ((73 * (l + 73)) % k != 0) {
                    i = 99;
                    j = 37;
                }
            }
            return oVar;
        }

        @NotNull
        public final jq0.o<String> h() {
            return f;
        }

        @NotNull
        public final jq0.o<String> i() {
            int i2 = i;
            if (((l + i2) * i2) % k != j) {
                i = 91;
                j = c();
            }
            return h;
        }

        @NotNull
        public final jq0.o<String> j() {
            jq0.o<String> oVar = d;
            int i2 = i;
            if (((l + i2) * i2) % k != j) {
                i = 8;
                j = 2;
            }
            return oVar;
        }
    }

    static {
        jq0.o<jq0.m> oVar = new jq0.o<>("accelerometer_snapshot", Reflection.typeOf(jq0.m.class));
        J().add(oVar);
        c = oVar;
        int i2 = L;
        if (((N + i2) * i2) % O != M) {
            L = G();
            M = 33;
        }
        jq0.o<AccelerometerData> oVar2 = new jq0.o<>("accelerometer_gyro_data", Reflection.typeOf(AccelerometerData.class));
        J().add(oVar2);
        d = oVar2;
        KTypeProjection.Companion companion = KTypeProjection.Companion;
        jq0.o<List<DisplayInfo>> oVar3 = new jq0.o<>("display_info", Reflection.typeOf(List.class, companion.invariant(Reflection.typeOf(DisplayInfo.class))));
        J().add(oVar3);
        e = oVar3;
        jq0.o<Boolean> oVar4 = new jq0.o<>("frida_detected", Reflection.typeOf(Boolean.TYPE));
        J().add(oVar4);
        f = oVar4;
        jq0.o<Location> oVar5 = new jq0.o<>("location_last_known_gps", Reflection.nullableTypeOf(Location.class));
        J().add(oVar5);
        g = oVar5;
        jq0.o<Location> oVar6 = new jq0.o<>("location_last_known_network", Reflection.nullableTypeOf(Location.class));
        J().add(oVar6);
        h = oVar6;
        jq0.o<Location> oVar7 = new jq0.o<>("location_polled_gps", Reflection.nullableTypeOf(Location.class));
        J().add(oVar7);
        i = oVar7;
        jq0.o<Location> oVar8 = new jq0.o<>("location_polled_network", Reflection.nullableTypeOf(Location.class));
        J().add(oVar8);
        j = oVar8;
        jq0.o<MalwareLog> oVar9 = new jq0.o<>("malware_report", Reflection.typeOf(MalwareLog.class));
        J().add(oVar9);
        k = oVar9;
        jq0.o<String> oVar10 = new jq0.o<>("malware_sigfile_version", Reflection.typeOf(String.class));
        J().add(oVar10);
        l = oVar10;
        jq0.o<List<String>> oVar11 = new jq0.o<>("telephone_numbers", Reflection.typeOf(List.class, companion.invariant(Reflection.typeOf(String.class))));
        J().add(oVar11);
        m = oVar11;
        jq0.o<Integer> oVar12 = new jq0.o<>("cell_tower_id", Reflection.nullableTypeOf(Integer.class));
        J().add(oVar12);
        n = oVar12;
        jq0.o<Integer> oVar13 = new jq0.o<>("local_area_code", Reflection.nullableTypeOf(Integer.class));
        J().add(oVar13);
        o = oVar13;
        int i3 = L;
        if (((N + i3) * i3) % O != M) {
            L = G();
            M = 70;
        }
        jq0.o<String> oVar14 = new jq0.o<>("mobile_country_code", Reflection.nullableTypeOf(String.class));
        J().add(oVar14);
        p = oVar14;
        jq0.o<String> oVar15 = new jq0.o<>("iso_country_code", Reflection.nullableTypeOf(String.class));
        J().add(oVar15);
        q = oVar15;
        int i4 = L;
        if ((i4 * (N + i4)) % O != 0) {
            L = 9;
            M = G();
        }
        KType kTypeNullableTypeOf = Reflection.nullableTypeOf(String.class);
        int i5 = L;
        if (((N + i5) * i5) % O != M) {
            L = 9;
            M = 56;
        }
        jq0.o<String> oVar16 = new jq0.o<>("mobile_network_code", kTypeNullableTypeOf);
        J().add(oVar16);
        r = oVar16;
        jq0.o<Integer> oVar17 = new jq0.o<>("cell_tower_longitude", Reflection.nullableTypeOf(Integer.class));
        J().add(oVar17);
        s = oVar17;
        jq0.o<Integer> oVar18 = new jq0.o<>("cell_tower_latitude", Reflection.nullableTypeOf(Integer.class));
        J().add(oVar18);
        t = oVar18;
        jq0.o<String> oVar19 = new jq0.o<>("subscriber_id", Reflection.nullableTypeOf(String.class));
        J().add(oVar19);
        u = oVar19;
        jq0.o<String> oVar20 = new jq0.o<>("network_type", Reflection.nullableTypeOf(String.class));
        J().add(oVar20);
        v = oVar20;
        int i6 = L;
        if ((i6 * (N + i6)) % O != 0) {
            L = 9;
            M = G();
        }
        jq0.o<String> oVar21 = new jq0.o<>("phone_type", Reflection.nullableTypeOf(String.class));
        J().add(oVar21);
        int i7 = L;
        if ((i7 * (N + i7)) % O != 0) {
            L = 52;
            M = 76;
        }
        w = oVar21;
        KType kTypeNullableTypeOf2 = Reflection.nullableTypeOf(String.class);
        int iG = G();
        if ((iG * (N + iG)) % O != 0) {
            L = G();
            M = 66;
        }
        jq0.o<String> oVar22 = new jq0.o<>("sim_state", kTypeNullableTypeOf2);
        J().add(oVar22);
        x = oVar22;
        jq0.o<String> oVar23 = new jq0.o<>("network_name", Reflection.nullableTypeOf(String.class));
        J().add(oVar23);
        y = oVar23;
        jq0.o<String> oVar24 = new jq0.o<>("group_identifier_level1", Reflection.nullableTypeOf(String.class));
        J().add(oVar24);
        z = oVar24;
        jq0.o<String> oVar25 = new jq0.o<>("mms_user_agent_profile", Reflection.nullableTypeOf(String.class));
        J().add(oVar25);
        A = oVar25;
        jq0.o<String> oVar26 = new jq0.o<>("mms_user_agent", Reflection.nullableTypeOf(String.class));
        J().add(oVar26);
        B = oVar26;
        jq0.o<String> oVar27 = new jq0.o<>("network_country_iso", Reflection.nullableTypeOf(String.class));
        J().add(oVar27);
        C = oVar27;
        jq0.o<Integer> oVar28 = new jq0.o<>("phone_count", Reflection.nullableTypeOf(Integer.class));
        J().add(oVar28);
        D = oVar28;
        jq0.o<Boolean> oVar29 = new jq0.o<>("has_icc_card", Reflection.nullableTypeOf(Boolean.class));
        J().add(oVar29);
        E = oVar29;
        jq0.o<Boolean> oVar30 = new jq0.o<>("hearing_aid_compatible", Reflection.nullableTypeOf(Boolean.class));
        J().add(oVar30);
        F = oVar30;
        jq0.o<Boolean> oVar31 = new jq0.o<>("is_network_roaming", Reflection.nullableTypeOf(Boolean.class));
        J().add(oVar31);
        G = oVar31;
        jq0.o<Boolean> oVar32 = new jq0.o<>("is_sms_capable", Reflection.nullableTypeOf(Boolean.class));
        J().add(oVar32);
        H = oVar32;
        jq0.o<Boolean> oVar33 = new jq0.o<>("is_tty_mode_supported", Reflection.nullableTypeOf(Boolean.class));
        J().add(oVar33);
        I = oVar33;
        jq0.o<Boolean> oVar34 = new jq0.o<>("is_voice_capable", Reflection.nullableTypeOf(Boolean.class));
        J().add(oVar34);
        J = oVar34;
        jq0.o<Boolean> oVar35 = new jq0.o<>("is_world_phone", Reflection.nullableTypeOf(Boolean.class));
        J().add(oVar35);
        K = oVar35;
    }

    private a() {
    }

    public static int E() {
        return 1;
    }

    public static int F() {
        return 0;
    }

    public static int G() {
        return 76;
    }

    public static int H() {
        return 2;
    }

    public static final /* synthetic */ List J() {
        List<jq0.o<?>> list = b;
        int i2 = L;
        int i3 = (N + i2) * i2;
        int iH = H();
        int i4 = L;
        if (((N + i4) * i4) % H() != F()) {
            L = 19;
            M = G();
        }
        if (i3 % iH != M) {
            L = G();
            M = G();
        }
        return list;
    }

    @NotNull
    public final jq0.o<String> A() {
        int i2 = L;
        int i3 = i2 * (N + i2);
        int iH = H();
        int i4 = L;
        if ((i4 * (N + i4)) % O != 0) {
            L = G();
            M = 81;
        }
        if (i3 % iH != 0) {
            L = G();
            M = G();
        }
        return B;
    }

    @NotNull
    public final jq0.o<MalwareLog> B() {
        int i2 = L;
        if (((N + i2) * i2) % O != F()) {
            L = 41;
            M = 71;
            if (((41 + E()) * L) % O != M) {
                L = 84;
                M = 90;
            }
        }
        return k;
    }

    @NotNull
    public final jq0.o<Boolean> C() {
        jq0.o<Boolean> oVar = F;
        int i2 = L;
        if (((N + i2) * i2) % O != M) {
            L = 98;
            M = G();
            int i3 = L;
            if ((i3 * (N + i3)) % O != 0) {
                L = G();
                M = G();
            }
        }
        return oVar;
    }

    @NotNull
    public final jq0.o<String> D() {
        jq0.o<String> oVar = w;
        int i2 = L;
        int i3 = N;
        int i4 = i2 * (i2 + i3);
        int i5 = O;
        if (i4 % i5 != 0) {
            L = 18;
            M = 59;
            if ((18 * (i3 + 18)) % i5 != 0) {
                L = G();
                M = G();
            }
        }
        return oVar;
    }

    @NotNull
    public final jq0.o<AccelerometerData> I() {
        return d;
    }

    @NotNull
    public final jq0.o<Integer> a() {
        int i2 = L;
        if ((i2 * (N + i2)) % O != 0) {
            L = G();
            M = G();
        }
        int i3 = L;
        if ((i3 * (N + i3)) % O != 0) {
            L = G();
            M = G();
        }
        return D;
    }

    @NotNull
    public final jq0.o<Boolean> b() {
        jq0.o<Boolean> oVar = E;
        int i2 = L;
        if ((i2 * (N + i2)) % O != 0) {
            L = 90;
            M = G();
        }
        return oVar;
    }

    @NotNull
    public final jq0.o<Integer> c() {
        jq0.o<Integer> oVar = o;
        if (((L + E()) * L) % H() != M) {
            int i2 = L;
            if (((N + i2) * i2) % O != F()) {
                L = 41;
                M = G();
            }
            L = G();
            M = 70;
        }
        return oVar;
    }

    @NotNull
    public final jq0.o<String> d() {
        int i2 = L;
        if (((N + i2) * i2) % O != M) {
            L = G();
            M = G();
            if (((G() + E()) * G()) % O != F()) {
                L = G();
                M = 12;
            }
        }
        return r;
    }

    @NotNull
    public final jq0.o<Integer> e() {
        jq0.o<Integer> oVar = n;
        int i2 = L;
        if (((N + i2) * i2) % O != M) {
            int iG = G();
            int i3 = L;
            if ((i3 * (N + i3)) % O != 0) {
                L = 62;
                M = 3;
            }
            L = iG;
            M = 40;
        }
        return oVar;
    }

    @NotNull
    public final jq0.o<Boolean> f() {
        jq0.o<Boolean> oVar = H;
        int i2 = L;
        if (((N + i2) * i2) % H() != M) {
            int i3 = L;
            if ((i3 * (N + i3)) % O != 0) {
                L = 47;
                M = 9;
            }
            L = G();
            M = 63;
        }
        return oVar;
    }

    @NotNull
    public final jq0.o<Boolean> g() {
        jq0.o<Boolean> oVar = f;
        int i2 = L;
        if (((N + i2) * i2) % O != M) {
            L = 29;
            M = G();
        }
        return oVar;
    }

    @NotNull
    public final jq0.o<String> h() {
        int i2 = L;
        int i3 = N;
        int i4 = O;
        int i5 = ((i2 + i3) * i2) % i4;
        int i6 = M;
        if (((i3 + i2) * i2) % i4 != i6) {
            L = G();
            M = 3;
        }
        if (i5 != i6) {
            L = 14;
            M = 28;
        }
        return y;
    }

    @NotNull
    public final jq0.o<Integer> i() {
        jq0.o<Integer> oVar = s;
        int i2 = L;
        int i3 = N;
        if ((i2 * (i2 + i3)) % O != 0) {
            L = 97;
            M = 78;
        }
        int i4 = L;
        if (((i3 + i4) * i4) % H() != M) {
            L = G();
            M = G();
        }
        return oVar;
    }

    @NotNull
    public final jq0.o<Boolean> j() {
        int i2 = L;
        if (((N + i2) * i2) % O != M) {
            L = G();
            M = G();
        }
        jq0.o<Boolean> oVar = J;
        if (((G() + E()) * G()) % O != F()) {
            L = G();
            M = G();
        }
        return oVar;
    }

    @NotNull
    public final jq0.o<String> k() {
        int i2 = L;
        if (((N + i2) * i2) % O != M) {
            L = G();
            M = G();
            int i3 = L;
            if (((N + i3) * i3) % H() != M) {
                L = 94;
                M = G();
            }
        }
        return A;
    }

    @NotNull
    public final jq0.o<String> l() {
        jq0.o<String> oVar = l;
        if (((G() + N) * G()) % O != M) {
            if (((G() + N) * G()) % O != M) {
                L = 44;
                M = G();
            }
            L = 21;
            M = G();
        }
        return oVar;
    }

    @NotNull
    public final jq0.o<String> m() {
        jq0.o<String> oVar = q;
        int i2 = L;
        if (((N + i2) * i2) % O != M) {
            L = G();
            M = G();
        }
        int i3 = L;
        if (((N + i3) * i3) % O != M) {
            L = G();
            M = G();
        }
        return oVar;
    }

    @NotNull
    public final jq0.o<String> n() {
        jq0.o<String> oVar = x;
        int i2 = L;
        if ((i2 * (N + i2)) % O != 0) {
            L = G();
            M = 14;
        }
        int i3 = L;
        if ((i3 * (N + i3)) % O != 0) {
            L = 34;
            M = G();
        }
        return oVar;
    }

    @NotNull
    public final jq0.o<jq0.m> o() {
        jq0.o<jq0.m> oVar = c;
        int i2 = L;
        int i3 = N;
        int i4 = O;
        if (((i2 + i3) * i2) % i4 != M) {
            if (((i3 + i2) * i2) % i4 != F()) {
                L = G();
                M = G();
            }
            L = 6;
            M = 99;
        }
        return oVar;
    }

    @NotNull
    public final jq0.o<String> p() {
        jq0.o<String> oVar = v;
        int i2 = L;
        int i3 = N;
        int i4 = O;
        if (((i2 + i3) * i2) % i4 != M) {
            if ((i2 * (i3 + i2)) % i4 != 0) {
                L = 72;
                M = G();
            }
            L = G();
            M = 72;
        }
        return oVar;
    }

    @NotNull
    public final jq0.o<String> q() {
        int i2 = L;
        int i3 = N;
        int i4 = i2 + i3;
        if (((i3 + i2) * i2) % O != F()) {
            L = G();
            M = G();
        }
        if ((i4 * i2) % H() != M) {
            L = G();
            M = 66;
        }
        return z;
    }

    @NotNull
    public final jq0.o<Boolean> r() {
        int i2 = L;
        if (((N + i2) * i2) % O != M) {
            L = G();
            M = G();
        }
        jq0.o<Boolean> oVar = K;
        int i3 = L;
        if (((N + i3) * i3) % H() != M) {
            L = 93;
            M = G();
        }
        return oVar;
    }

    @NotNull
    public final jq0.o<String> s() {
        int iG = (G() + N) * G();
        int i2 = O;
        if (((L + E()) * L) % O != M) {
            L = G();
            M = G();
        }
        if (iG % i2 != F()) {
            L = G();
            M = 46;
        }
        return p;
    }

    @NotNull
    public final jq0.o<List<String>> t() {
        int i2 = L;
        if ((i2 * (N + i2)) % O != 0) {
            L = G();
            M = G();
        }
        jq0.o<List<String>> oVar = m;
        int i3 = L;
        if ((i3 * (N + i3)) % O != 0) {
            L = G();
            M = G();
        }
        return oVar;
    }

    @NotNull
    public final jq0.o<Boolean> u() {
        jq0.o<Boolean> oVar = G;
        int i2 = L;
        if ((i2 * (N + i2)) % H() != 0) {
            int i3 = L;
            if ((i3 * (N + i3)) % O != 0) {
                L = 7;
                M = 65;
            }
            L = G();
            M = 19;
        }
        return oVar;
    }

    @NotNull
    public final jq0.o<String> v() {
        jq0.o<String> oVar = u;
        int i2 = L;
        int i3 = N;
        if (((i2 + i3) * i2) % O != M) {
            L = 50;
            M = 89;
            if (((i3 + 50) * 50) % H() != M) {
                L = G();
                M = G();
            }
        }
        return oVar;
    }

    @NotNull
    public final jq0.o<List<DisplayInfo>> w() {
        int i2 = L;
        if ((i2 * (E() + i2)) % O != 0) {
            L = G();
            M = 60;
        }
        jq0.o<List<DisplayInfo>> oVar = e;
        if (((L + E()) * L) % O != M) {
            L = 81;
            M = G();
        }
        return oVar;
    }

    @NotNull
    public final jq0.o<String> x() {
        jq0.o<String> oVar = C;
        int i2 = L;
        int i3 = N;
        int i4 = O;
        if (((i2 + i3) * i2) % i4 != 0) {
            if (((i3 + i2) * i2) % i4 != F()) {
                L = 29;
                M = G();
            }
            L = G();
            M = 3;
        }
        return oVar;
    }

    @NotNull
    public final jq0.o<Integer> y() {
        return t;
    }

    @NotNull
    public final jq0.o<Boolean> z() {
        int i2 = L;
        if ((i2 * (N + i2)) % O != 0) {
            L = 22;
            M = 71;
        }
        return I;
    }
}
