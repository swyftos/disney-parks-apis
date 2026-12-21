package rrdmyaixwdidvtq;

import android.location.Location;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.inmobile.MalwareLog;
import com.inmobile.sse.models.AccelerometerData;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import kotlinx.serialization.json.JsonArray;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ΰΰΰΰΰΰν, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b0\n\u0002\u0010!\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001:\u0002YZB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001f\u0010V\u001a\b\u0012\u0004\u0012\u0002HW0\u0004\"\u0006\b\u0000\u0010W\u0018\u00012\u0006\u0010X\u001a\u00020\u001fH\u0082\bR\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0007R\u001d\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0007R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0019\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0007R\u0019\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0007R\u0019\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0007R\u0019\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0007R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0007R\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0007R\u001d\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\f0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0007R\u0019\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0007R\u0019\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0007R\u0019\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0007R\u0019\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0007R\u0019\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u0007R\u0019\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u0007R\u0019\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u0007R\u0019\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u0007R\u0019\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\u0007R\u0019\u00106\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u0010\u0007R\u0019\u00108\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u0010\u0007R\u0019\u0010:\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0004¢\u0006\b\n\u0000\u001a\u0004\b;\u0010\u0007R\u0019\u0010<\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0\u0004¢\u0006\b\n\u0000\u001a\u0004\b=\u0010\u0007R\u0019\u0010>\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u0004¢\u0006\b\n\u0000\u001a\u0004\b?\u0010\u0007R\u0019\u0010@\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u0004¢\u0006\b\n\u0000\u001a\u0004\bA\u0010\u0007R\u0019\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u0004¢\u0006\b\n\u0000\u001a\u0004\bC\u0010\u0007R\u0019\u0010D\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u0004¢\u0006\b\n\u0000\u001a\u0004\bE\u0010\u0007R\u0019\u0010F\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u0004¢\u0006\b\n\u0000\u001a\u0004\bG\u0010\u0007R\u0019\u0010H\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u0004¢\u0006\b\n\u0000\u001a\u0004\bI\u0010\u0007R\u0019\u0010J\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u0004¢\u0006\b\n\u0000\u001a\u0004\bK\u0010\u0007R\u0019\u0010L\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0\u0004¢\u0006\b\n\u0000\u001a\u0004\bM\u0010\u0007R\u0019\u0010N\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u0004¢\u0006\b\n\u0000\u001a\u0004\bO\u0010\u0007R\u0019\u0010P\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u0004¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010\u0007R\u0019\u0010R\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u0004¢\u0006\b\n\u0000\u001a\u0004\bS\u0010\u0007R\u0018\u0010T\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040UX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006["}, d2 = {"Lcom/inmobile/sse/datacollection/providers/DataIdentifiers;", "", "()V", "ACCELEROMETER_GYRO_DATA", "Lcom/inmobile/sse/datacollection/providers/DataIdentifier;", "Lcom/inmobile/sse/models/AccelerometerData;", "getACCELEROMETER_GYRO_DATA", "()Lcom/inmobile/sse/datacollection/providers/DataIdentifier;", "ACCELEROMETER_SNAPSHOT", "Lcom/inmobile/sse/datacollection/snapshots/models/AccelerometerModel;", "getACCELEROMETER_SNAPSHOT", "DISPLAY_INFO", "", "Lcom/inmobile/sse/datacollection/snapshots/models/DisplayInfo;", "getDISPLAY_INFO", "FRIDA_DETECTED", "", "getFRIDA_DETECTED", "LOCATION_LAST_KNOWN_GPS", "Landroid/location/Location;", "getLOCATION_LAST_KNOWN_GPS", "LOCATION_LAST_KNOWN_NETWORK", "getLOCATION_LAST_KNOWN_NETWORK", "LOCATION_POLLED_GPS", "getLOCATION_POLLED_GPS", "LOCATION_POLLED_NETWORK", "getLOCATION_POLLED_NETWORK", "MALWARE_REPORT", "Lcom/inmobile/MalwareLog;", "getMALWARE_REPORT", "MALWARE_SIGFILE_VERSION", "", "getMALWARE_SIGFILE_VERSION", "TELEPHONE_NUMBERS", "getTELEPHONE_NUMBERS", "TELEPHONY_CELL_TOWER_ID", "", "getTELEPHONY_CELL_TOWER_ID", "TELEPHONY_CELL_TOWER_LATITUDE", "getTELEPHONY_CELL_TOWER_LATITUDE", "TELEPHONY_CELL_TOWER_LONGITUDE", "getTELEPHONY_CELL_TOWER_LONGITUDE", "TELEPHONY_GROUP_IDENTIFIER_LEVEL1", "getTELEPHONY_GROUP_IDENTIFIER_LEVEL1", "TELEPHONY_HAS_ICC_CARD", "getTELEPHONY_HAS_ICC_CARD", "TELEPHONY_HEARING_AID_COMPATIBLE", "getTELEPHONY_HEARING_AID_COMPATIBLE", "TELEPHONY_ISO_COUNTRY_CODE", "getTELEPHONY_ISO_COUNTRY_CODE", "TELEPHONY_IS_NETWORK_ROAMING", "getTELEPHONY_IS_NETWORK_ROAMING", "TELEPHONY_IS_SMS_CAPABLE", "getTELEPHONY_IS_SMS_CAPABLE", "TELEPHONY_IS_TTY_MODE_SUPPORTED", "getTELEPHONY_IS_TTY_MODE_SUPPORTED", "TELEPHONY_IS_VOICE_CAPABLE", "getTELEPHONY_IS_VOICE_CAPABLE", "TELEPHONY_IS_WORLD_PHONE", "getTELEPHONY_IS_WORLD_PHONE", "TELEPHONY_LOCAL_AREA_CODE", "getTELEPHONY_LOCAL_AREA_CODE", "TELEPHONY_MMS_USER_AGENT", "getTELEPHONY_MMS_USER_AGENT", "TELEPHONY_MMS_USER_AGENT_PROFILE", "getTELEPHONY_MMS_USER_AGENT_PROFILE", "TELEPHONY_MOBILE_COUNTRY_CODE", "getTELEPHONY_MOBILE_COUNTRY_CODE", "TELEPHONY_MOBILE_NETWORK_CODE", "getTELEPHONY_MOBILE_NETWORK_CODE", "TELEPHONY_NETWORK_COUNTRY_ISO", "getTELEPHONY_NETWORK_COUNTRY_ISO", "TELEPHONY_NETWORK_NAME", "getTELEPHONY_NETWORK_NAME", "TELEPHONY_NETWORK_TYPE", "getTELEPHONY_NETWORK_TYPE", "TELEPHONY_PHONE_COUNT", "getTELEPHONY_PHONE_COUNT", "TELEPHONY_PHONE_TYPE", "getTELEPHONY_PHONE_TYPE", "TELEPHONY_SIM_STATE", "getTELEPHONY_SIM_STATE", "TELEPHONY_SUBSCRIBER_ID", "getTELEPHONY_SUBSCRIBER_ID", "allIDs", "", "datumId", "T", AppMeasurementSdk.ConditionalUserProperty.NAME, "DeviceIDs", "LogIDs", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nDataIdentifiers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataIdentifiers.kt\ncom/inmobile/sse/datacollection/providers/DataIdentifiers\n*L\n1#1,120:1\n109#1,3:121\n109#1,3:124\n109#1,3:127\n109#1,3:130\n109#1,3:133\n109#1,3:136\n109#1,3:139\n109#1,3:142\n109#1,3:145\n109#1,3:148\n109#1,3:151\n109#1,3:154\n109#1,3:157\n109#1,3:160\n109#1,3:163\n109#1,3:166\n109#1,3:169\n109#1,3:172\n109#1,3:175\n109#1,3:178\n109#1,3:181\n109#1,3:184\n109#1,3:187\n109#1,3:190\n109#1,3:193\n109#1,3:196\n109#1,3:199\n109#1,3:202\n109#1,3:205\n109#1,3:208\n109#1,3:211\n109#1,3:214\n109#1,3:217\n109#1,3:220\n109#1,3:223\n*S KotlinDebug\n*F\n+ 1 DataIdentifiers.kt\ncom/inmobile/sse/datacollection/providers/DataIdentifiers\n*L\n16#1:121,3\n17#1:124,3\n19#1:127,3\n23#1:130,3\n25#1:133,3\n26#1:136,3\n27#1:139,3\n28#1:142,3\n31#1:145,3\n34#1:148,3\n36#1:151,3\n38#1:154,3\n39#1:157,3\n40#1:160,3\n41#1:163,3\n42#1:166,3\n45#1:169,3\n48#1:172,3\n49#1:175,3\n50#1:178,3\n51#1:181,3\n52#1:184,3\n53#1:187,3\n54#1:190,3\n55#1:193,3\n56#1:196,3\n57#1:199,3\n61#1:202,3\n62#1:205,3\n63#1:208,3\n64#1:211,3\n65#1:214,3\n66#1:217,3\n67#1:220,3\n68#1:223,3\n*E\n"})
public final class C0058 {

    /* JADX INFO: renamed from: ы044B044Bыыы044B, reason: contains not printable characters */
    public static int f1044B044B044B = 1;

    /* JADX INFO: renamed from: ы044Bыыыы044B, reason: contains not printable characters */
    public static int f2044B044B = 96;

    /* JADX INFO: renamed from: ыы044Bыыы044B, reason: contains not printable characters */
    public static int f3044B044B = 0;

    /* JADX INFO: renamed from: ыыы044Bыы044B, reason: contains not printable characters */
    public static int f4044B044B = 2;

    /* JADX INFO: renamed from: ѓ045304530453ѓ04530453, reason: contains not printable characters */
    private static final C0114<C0099> f504530453045304530453;

    /* JADX INFO: renamed from: ѓ04530453ѓ045304530453, reason: contains not printable characters */
    private static final C0114<Location> f604530453045304530453;

    /* JADX INFO: renamed from: ѓ0453ѓ0453045304530453, reason: contains not printable characters */
    private static final C0114<Location> f704530453045304530453;

    /* JADX INFO: renamed from: ѓ0453ѓѓ045304530453, reason: contains not printable characters */
    private static final C0114<List<DisplayInfo>> f90453045304530453;

    /* JADX INFO: renamed from: ѓѓ04530453045304530453, reason: contains not printable characters */
    private static final C0114<Location> f1004530453045304530453;

    /* JADX INFO: renamed from: ѓѓ0453ѓ045304530453, reason: contains not printable characters */
    private static final C0114<Boolean> f120453045304530453;

    /* JADX INFO: renamed from: ѓѓѓ0453045304530453, reason: contains not printable characters */
    private static final C0114<Location> f130453045304530453;

    /* JADX INFO: renamed from: ѓѓѓѓ045304530453, reason: contains not printable characters */
    private static final C0114<AccelerometerData> f14045304530453;

    /* JADX INFO: renamed from: ѣ0463046304630463ѣѣ, reason: contains not printable characters */
    private static final C0114<String> f150463046304630463;

    /* JADX INFO: renamed from: ѣ046304630463ѣ0463ѣ, reason: contains not printable characters */
    private static final C0114<Boolean> f160463046304630463;

    /* JADX INFO: renamed from: ѣ046304630463ѣѣѣ, reason: contains not printable characters */
    private static final C0114<String> f17046304630463;

    /* JADX INFO: renamed from: ѣ04630463ѣ04630463ѣ, reason: contains not printable characters */
    private static final C0114<Boolean> f180463046304630463;

    /* JADX INFO: renamed from: ѣ04630463ѣ0463ѣѣ, reason: contains not printable characters */
    private static final C0114<String> f19046304630463;

    /* JADX INFO: renamed from: ѣ04630463ѣѣ0463ѣ, reason: contains not printable characters */
    private static final C0114<String> f20046304630463;

    /* JADX INFO: renamed from: ѣ04630463ѣѣѣѣ, reason: contains not printable characters */
    private static final C0114<List<String>> f2104630463;

    /* JADX INFO: renamed from: ѣ0463ѣ04630463ѣѣ, reason: contains not printable characters */
    private static final C0114<String> f22046304630463;

    /* JADX INFO: renamed from: ѣ0463ѣ0463ѣ0463ѣ, reason: contains not printable characters */
    private static final C0114<Boolean> f23046304630463;

    /* JADX INFO: renamed from: ѣ0463ѣ0463ѣѣѣ, reason: contains not printable characters */
    private static final C0114<Integer> f2404630463;

    /* JADX INFO: renamed from: ѣ0463ѣѣ04630463ѣ, reason: contains not printable characters */
    private static final C0114<Boolean> f25046304630463;

    /* JADX INFO: renamed from: ѣ0463ѣѣ0463ѣѣ, reason: contains not printable characters */
    private static final C0114<Integer> f2604630463;

    /* JADX INFO: renamed from: ѣ0463ѣѣѣ0463ѣ, reason: contains not printable characters */
    private static final C0114<String> f2704630463;

    /* JADX INFO: renamed from: ѣ0463ѣѣѣѣѣ, reason: contains not printable characters */
    private static final C0114<MalwareLog> f280463;

    /* JADX INFO: renamed from: ѣѣ046304630463ѣѣ, reason: contains not printable characters */
    private static final C0114<String> f29046304630463;

    /* JADX INFO: renamed from: ѣѣ04630463ѣ0463ѣ, reason: contains not printable characters */
    private static final C0114<Boolean> f30046304630463;

    /* JADX INFO: renamed from: ѣѣ04630463ѣѣѣ, reason: contains not printable characters */
    private static final C0114<String> f3104630463;

    /* JADX INFO: renamed from: ѣѣ0463ѣ04630463ѣ, reason: contains not printable characters */
    private static final C0114<Boolean> f32046304630463;

    /* JADX INFO: renamed from: ѣѣ0463ѣ0463ѣѣ, reason: contains not printable characters */
    private static final C0114<Integer> f3304630463;

    /* JADX INFO: renamed from: ѣѣ0463ѣѣ0463ѣ, reason: contains not printable characters */
    private static final C0114<String> f3404630463;

    /* JADX INFO: renamed from: ѣѣ0463ѣѣѣѣ, reason: contains not printable characters */
    private static final C0114<String> f350463;

    /* JADX INFO: renamed from: ѣѣѣ04630463ѣѣ, reason: contains not printable characters */
    private static final C0114<String> f3604630463;

    /* JADX INFO: renamed from: ѣѣѣ0463ѣ0463ѣ, reason: contains not printable characters */
    private static final C0114<Integer> f3704630463;

    /* JADX INFO: renamed from: ѣѣѣ0463ѣѣѣ, reason: contains not printable characters */
    private static final C0114<Integer> f380463;

    /* JADX INFO: renamed from: ѣѣѣѣ04630463ѣ, reason: contains not printable characters */
    private static final C0114<Boolean> f3904630463;

    /* JADX INFO: renamed from: ѣѣѣѣ0463ѣѣ, reason: contains not printable characters */
    private static final C0114<String> f400463;

    /* JADX INFO: renamed from: ѣѣѣѣѣ0463ѣ, reason: contains not printable characters */
    private static final C0114<String> f410463;

    /* JADX INFO: renamed from: ѓ0453ѓ0453ѓ04530453, reason: contains not printable characters */
    public static final C0058 f80453045304530453 = new C0058();

    /* JADX INFO: renamed from: ѓѓ04530453ѓ04530453, reason: contains not printable characters */
    private static final List<C0114<?>> f110453045304530453 = new ArrayList();

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ΰΰΰΰΰΰν$ΰΰνΰΰΰν, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b/\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0007R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0007R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0007R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0007R\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0007R\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0007R\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0007R\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0007R\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0007R\u0017\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0007R\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0007R\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u0007R\u0017\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u0007R\u0017\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u0007R\u0017\u00102\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u0007¨\u00064"}, d2 = {"Lcom/inmobile/sse/datacollection/providers/DataIdentifiers$LogIDs;", "", "()V", "ACCELEROMETER_LOGS", "Lcom/inmobile/sse/datacollection/providers/DataIdentifier;", "Lkotlinx/serialization/json/JsonArray;", "getACCELEROMETER_LOGS", "()Lcom/inmobile/sse/datacollection/providers/DataIdentifier;", "APP_ACTIVITY_HISTORY_LOGS", "getAPP_ACTIVITY_HISTORY_LOGS", "AUGMENTED_DEVICE_INFO_LOGS", "getAUGMENTED_DEVICE_INFO_LOGS", "BATTERY_INFO_LOGS", "getBATTERY_INFO_LOGS", "BLUETOOTH_INFO_LOGS", "getBLUETOOTH_INFO_LOGS", "CAMERA_INFO_LOGS", "getCAMERA_INFO_LOGS", "DEVICE_ACCESS_LOGS", "getDEVICE_ACCESS_LOGS", "DEVICE_INFO_LOGS", "getDEVICE_INFO_LOGS", "GPS_LOCATION_LOGS", "getGPS_LOCATION_LOGS", "GRANTED_PERMISSIONS_LOGS", "getGRANTED_PERMISSIONS_LOGS", "MALWARE_INFO_LOG", "getMALWARE_INFO_LOG", "NET_DATA_USAGE_LOGS", "getNET_DATA_USAGE_LOGS", "POLLING_GPS_LOCATION_LOGS", "getPOLLING_GPS_LOCATION_LOGS", "POWER_MANAGER_LOGS", "getPOWER_MANAGER_LOGS", "ROOT_CHECK_LOGS", "getROOT_CHECK_LOGS", "ROOT_DEEP_CHECK_LOGS", "getROOT_DEEP_CHECK_LOGS", "SCREEN_LOGS", "getSCREEN_LOGS", "SPOOF_HISTORY_LOGS", "getSPOOF_HISTORY_LOGS", "SYSTEM_SETTINGS_LOGS", "getSYSTEM_SETTINGS_LOGS", "TELEPHONY_INFO_LOGS", "getTELEPHONY_INFO_LOGS", "WHITEBOX_POLICY_LOGS", "getWHITEBOX_POLICY_LOGS", "WIFI_CONNECTION_LOGS", "getWIFI_CONNECTION_LOGS", "WIFI_NEIGHBOR_LOGS", "getWIFI_NEIGHBOR_LOGS", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @SourceDebugExtension({"SMAP\nDataIdentifiers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataIdentifiers.kt\ncom/inmobile/sse/datacollection/providers/DataIdentifiers$LogIDs\n+ 2 DataIdentifiers.kt\ncom/inmobile/sse/datacollection/providers/DataIdentifiers\n*L\n1#1,120:1\n109#2,3:121\n109#2,3:124\n109#2,3:127\n109#2,3:130\n109#2,3:133\n109#2,3:136\n109#2,3:139\n109#2,3:142\n109#2,3:145\n109#2,3:148\n109#2,3:151\n109#2,3:154\n109#2,3:157\n109#2,3:160\n109#2,3:163\n109#2,3:166\n109#2,3:169\n109#2,3:172\n109#2,3:175\n109#2,3:178\n109#2,3:181\n109#2,3:184\n109#2,3:187\n*S KotlinDebug\n*F\n+ 1 DataIdentifiers.kt\ncom/inmobile/sse/datacollection/providers/DataIdentifiers$LogIDs\n*L\n71#1:121,3\n72#1:124,3\n73#1:127,3\n74#1:130,3\n75#1:133,3\n76#1:136,3\n77#1:139,3\n78#1:142,3\n79#1:145,3\n80#1:148,3\n81#1:151,3\n82#1:154,3\n83#1:157,3\n84#1:160,3\n85#1:163,3\n86#1:166,3\n87#1:169,3\n88#1:172,3\n89#1:175,3\n90#1:178,3\n91#1:181,3\n92#1:184,3\n93#1:187,3\n*E\n"})
    public static final class C0059 {

        /* JADX INFO: renamed from: ы044Bы044Bы044B044B, reason: contains not printable characters */
        public static int f42044B044B044B044B = 1;

        /* JADX INFO: renamed from: ы044Bыыы044B044B, reason: contains not printable characters */
        public static int f43044B044B044B = 0;

        /* JADX INFO: renamed from: ыы044B044Bы044B044B, reason: contains not printable characters */
        public static int f44044B044B044B044B = 2;

        /* JADX INFO: renamed from: ыыыыы044B044B, reason: contains not printable characters */
        public static int f45044B044B = 68;

        /* JADX INFO: renamed from: ѣ0463046304630463ѣ0463, reason: contains not printable characters */
        private static final C0114<JsonArray> f4604630463046304630463;

        /* JADX INFO: renamed from: ѣ046304630463ѣ04630463, reason: contains not printable characters */
        private static final C0114<JsonArray> f4704630463046304630463;

        /* JADX INFO: renamed from: ѣ046304630463ѣѣ0463, reason: contains not printable characters */
        private static final C0114<JsonArray> f480463046304630463;

        /* JADX INFO: renamed from: ѣ04630463ѣ046304630463, reason: contains not printable characters */
        private static final C0114<JsonArray> f4904630463046304630463;

        /* JADX INFO: renamed from: ѣ04630463ѣ0463ѣ0463, reason: contains not printable characters */
        private static final C0114<JsonArray> f500463046304630463;

        /* JADX INFO: renamed from: ѣ04630463ѣѣ04630463, reason: contains not printable characters */
        private static final C0114<JsonArray> f510463046304630463;

        /* JADX INFO: renamed from: ѣ0463ѣ04630463ѣ0463, reason: contains not printable characters */
        private static final C0114<JsonArray> f520463046304630463;

        /* JADX INFO: renamed from: ѣ0463ѣ0463ѣ04630463, reason: contains not printable characters */
        private static final C0114<JsonArray> f530463046304630463;

        /* JADX INFO: renamed from: ѣ0463ѣ0463ѣѣ0463, reason: contains not printable characters */
        private static final C0114<JsonArray> f54046304630463;

        /* JADX INFO: renamed from: ѣ0463ѣѣ046304630463, reason: contains not printable characters */
        private static final C0114<JsonArray> f550463046304630463;

        /* JADX INFO: renamed from: ѣ0463ѣѣ0463ѣ0463, reason: contains not printable characters */
        private static final C0114<JsonArray> f56046304630463;

        /* JADX INFO: renamed from: ѣ0463ѣѣѣ04630463, reason: contains not printable characters */
        private static final C0114<JsonArray> f57046304630463;

        /* JADX INFO: renamed from: ѣѣ046304630463ѣ0463, reason: contains not printable characters */
        private static final C0114<JsonArray> f580463046304630463;

        /* JADX INFO: renamed from: ѣѣ04630463ѣ04630463, reason: contains not printable characters */
        private static final C0114<JsonArray> f590463046304630463;

        /* JADX INFO: renamed from: ѣѣ04630463ѣѣ0463, reason: contains not printable characters */
        private static final C0114<JsonArray> f60046304630463;

        /* JADX INFO: renamed from: ѣѣ0463ѣ046304630463, reason: contains not printable characters */
        private static final C0114<JsonArray> f610463046304630463;

        /* JADX INFO: renamed from: ѣѣ0463ѣ0463ѣ0463, reason: contains not printable characters */
        private static final C0114<JsonArray> f62046304630463;

        /* JADX INFO: renamed from: ѣѣ0463ѣѣ04630463, reason: contains not printable characters */
        private static final C0114<JsonArray> f63046304630463;

        /* JADX INFO: renamed from: ѣѣѣ04630463ѣ0463, reason: contains not printable characters */
        private static final C0114<JsonArray> f64046304630463;

        /* JADX INFO: renamed from: ѣѣѣ0463ѣ04630463, reason: contains not printable characters */
        private static final C0114<JsonArray> f65046304630463;

        /* JADX INFO: renamed from: ѣѣѣ0463ѣѣ0463, reason: contains not printable characters */
        public static final C0059 f6604630463 = new C0059();

        /* JADX INFO: renamed from: ѣѣѣѣ046304630463, reason: contains not printable characters */
        private static final C0114<JsonArray> f67046304630463;

        /* JADX INFO: renamed from: ѣѣѣѣ0463ѣ0463, reason: contains not printable characters */
        private static final C0114<JsonArray> f6804630463;

        /* JADX INFO: renamed from: ѣѣѣѣѣ04630463, reason: contains not printable characters */
        private static final C0114<JsonArray> f6904630463;

        static {
            C0058 c0058 = C0058.f80453045304530453;
            C0114<JsonArray> c0114 = new C0114<>("accelerometer_logs", Reflection.typeOf(JsonArray.class));
            C0058.m18920454045404540454().add(c0114);
            f54046304630463 = c0114;
            C0114<JsonArray> c0115 = new C0114<>("app_activity_history_logs", Reflection.typeOf(JsonArray.class));
            C0058.m18920454045404540454().add(c0115);
            f60046304630463 = c0115;
            C0114<JsonArray> c0116 = new C0114<>("augmented_device_info_logs", Reflection.typeOf(JsonArray.class));
            C0058.m18920454045404540454().add(c0116);
            f480463046304630463 = c0116;
            C0114<JsonArray> c0117 = new C0114<>("battery_info_logs", Reflection.typeOf(JsonArray.class));
            C0058.m18920454045404540454().add(c0117);
            f6804630463 = c0117;
            C0114<JsonArray> c0118 = new C0114<>("bluetooth_info_logs", Reflection.typeOf(JsonArray.class));
            C0058.m18920454045404540454().add(c0118);
            f56046304630463 = c0118;
            C0114<JsonArray> c0119 = new C0114<>("camera_info_logs", Reflection.typeOf(JsonArray.class));
            C0058.m18920454045404540454().add(c0119);
            f62046304630463 = c0119;
            C0114<JsonArray> c01110 = new C0114<>("device_access_logs", Reflection.typeOf(JsonArray.class));
            C0058.m18920454045404540454().add(c01110);
            f500463046304630463 = c01110;
            C0114<JsonArray> c01111 = new C0114<>("device_info_logs", Reflection.typeOf(JsonArray.class));
            C0058.m18920454045404540454().add(c01111);
            f64046304630463 = c01111;
            C0114<JsonArray> c01112 = new C0114<>("gps_location_logs", Reflection.typeOf(JsonArray.class));
            C0058.m18920454045404540454().add(c01112);
            f520463046304630463 = c01112;
            C0114<JsonArray> c01113 = new C0114<>("polling_gps_location_logs", Reflection.typeOf(JsonArray.class));
            List listM18920454045404540454 = C0058.m18920454045404540454();
            int i = f45044B044B;
            if ((i * (f42044B044B044B044B + i)) % f44044B044B044B044B != 0) {
                f45044B044B = 56;
                f43044B044B044B = m1927044B044B044B();
            }
            listM18920454045404540454.add(c01113);
            f580463046304630463 = c01113;
            C0114<JsonArray> c01114 = new C0114<>("granted_permissions_logs", Reflection.typeOf(JsonArray.class));
            C0058.m18920454045404540454().add(c01114);
            f4604630463046304630463 = c01114;
            C0114<JsonArray> c01115 = new C0114<>("malware_info_logs", Reflection.typeOf(JsonArray.class));
            C0058.m18920454045404540454().add(c01115);
            f6904630463 = c01115;
            C0114<JsonArray> c01116 = new C0114<>("net_data_usage_logs", Reflection.typeOf(JsonArray.class));
            C0058.m18920454045404540454().add(c01116);
            f57046304630463 = c01116;
            C0114<JsonArray> c01117 = new C0114<>("power_manager_logs", Reflection.typeOf(JsonArray.class));
            C0058.m18920454045404540454().add(c01117);
            f63046304630463 = c01117;
            KType kTypeTypeOf = Reflection.typeOf(JsonArray.class);
            int i2 = f45044B044B;
            if ((i2 * (f42044B044B044B044B + i2)) % f44044B044B044B044B != 0) {
                f45044B044B = m1927044B044B044B();
                f43044B044B044B = m1927044B044B044B();
            }
            C0114<JsonArray> c01118 = new C0114<>("root_check_logs", kTypeTypeOf);
            C0058.m18920454045404540454().add(c01118);
            f510463046304630463 = c01118;
            C0114<JsonArray> c01119 = new C0114<>("root_deep_check_logs", Reflection.typeOf(JsonArray.class));
            int i3 = f45044B044B;
            if ((i3 * (f42044B044B044B044B + i3)) % m1925044B044B044B044B() != 0) {
                f45044B044B = m1927044B044B044B();
                f43044B044B044B = m1927044B044B044B();
            }
            C0058.m18920454045404540454().add(c01119);
            f65046304630463 = c01119;
            C0114<JsonArray> c01120 = new C0114<>("screen_logs", Reflection.typeOf(JsonArray.class));
            C0058.m18920454045404540454().add(c01120);
            f530463046304630463 = c01120;
            C0114<JsonArray> c01121 = new C0114<>("spoof_history_logs", Reflection.typeOf(JsonArray.class));
            C0058.m18920454045404540454().add(c01121);
            int i4 = f45044B044B;
            if (((f42044B044B044B044B + i4) * i4) % f44044B044B044B044B != f43044B044B044B) {
                f45044B044B = m1927044B044B044B();
                f43044B044B044B = 10;
            }
            f590463046304630463 = c01121;
            C0114<JsonArray> c01122 = new C0114<>("system_settings_logs", Reflection.typeOf(JsonArray.class));
            C0058.m18920454045404540454().add(c01122);
            f4704630463046304630463 = c01122;
            C0114<JsonArray> c01123 = new C0114<>("telephony_info_logs", Reflection.typeOf(JsonArray.class));
            C0058.m18920454045404540454().add(c01123);
            int i5 = f45044B044B;
            if ((i5 * (f42044B044B044B044B + i5)) % f44044B044B044B044B != 0) {
                f45044B044B = 48;
                f43044B044B044B = 3;
            }
            f67046304630463 = c01123;
            C0114<JsonArray> c01124 = new C0114<>("whitebox_policy_logs", Reflection.typeOf(JsonArray.class));
            C0058.m18920454045404540454().add(c01124);
            f550463046304630463 = c01124;
            C0114<JsonArray> c01125 = new C0114<>("wifi_connection_logs", Reflection.typeOf(JsonArray.class));
            C0058.m18920454045404540454().add(c01125);
            f610463046304630463 = c01125;
            C0114<JsonArray> c01126 = new C0114<>("wifi_neighbor_logs", Reflection.typeOf(JsonArray.class));
            C0058.m18920454045404540454().add(c01126);
            f4904630463046304630463 = c01126;
        }

        private C0059() {
        }

        /* JADX INFO: renamed from: ы044B044B044Bы044B044B, reason: contains not printable characters */
        public static int m1924044B044B044B044B044B() {
            return 0;
        }

        /* JADX INFO: renamed from: ы044B044Bыы044B044B, reason: contains not printable characters */
        public static int m1925044B044B044B044B() {
            return 2;
        }

        /* JADX INFO: renamed from: ыы044Bыы044B044B, reason: contains not printable characters */
        public static int m1926044B044B044B() {
            return 1;
        }

        /* JADX INFO: renamed from: ыыы044Bы044B044B, reason: contains not printable characters */
        public static int m1927044B044B044B() {
            return 31;
        }

        /* JADX INFO: renamed from: є0454045404540454є0454, reason: contains not printable characters */
        public final C0114<JsonArray> m192804540454045404540454() {
            C0114<JsonArray> c0114 = f6904630463;
            int i = f45044B044B;
            if ((i * (f42044B044B044B044B + i)) % f44044B044B044B044B != 0) {
                f45044B044B = 37;
                f43044B044B044B = m1927044B044B044B();
                int i2 = f45044B044B;
                if ((i2 * (m1926044B044B044B() + i2)) % m1925044B044B044B044B() != 0) {
                    f45044B044B = m1927044B044B044B();
                    f43044B044B044B = m1927044B044B044B();
                }
            }
            return c0114;
        }

        /* JADX INFO: renamed from: є045404540454є04540454, reason: contains not printable characters */
        public final C0114<JsonArray> m192904540454045404540454() {
            C0114<JsonArray> c0114 = f4704630463046304630463;
            int i = f45044B044B;
            int i2 = f42044B044B044B044B;
            int i3 = f44044B044B044B044B;
            int i4 = ((i + i2) * i) % i3;
            int i5 = f43044B044B044B;
            if ((i * (i2 + i)) % i3 != 0) {
                f45044B044B = m1927044B044B044B();
                f43044B044B044B = m1927044B044B044B();
            }
            if (i4 != i5) {
                f45044B044B = m1927044B044B044B();
                f43044B044B044B = 26;
            }
            return c0114;
        }

        /* JADX INFO: renamed from: є04540454єє04540454, reason: contains not printable characters */
        public final C0114<JsonArray> m19300454045404540454() {
            C0114<JsonArray> c0114 = f510463046304630463;
            int i = f45044B044B;
            if ((i * (f42044B044B044B044B + i)) % f44044B044B044B044B != 0) {
                f45044B044B = m1927044B044B044B();
                f43044B044B044B = 57;
            }
            return c0114;
        }

        /* JADX INFO: renamed from: є0454є0454є04540454, reason: contains not printable characters */
        public final C0114<JsonArray> m19310454045404540454() {
            int i = f45044B044B;
            if (((f42044B044B044B044B + i) * i) % m1925044B044B044B044B() != f43044B044B044B) {
                f45044B044B = m1927044B044B044B();
                f43044B044B044B = m1927044B044B044B();
            }
            C0114<JsonArray> c0114 = f530463046304630463;
            int i2 = f45044B044B;
            if ((i2 * (f42044B044B044B044B + i2)) % m1925044B044B044B044B() != 0) {
                f45044B044B = m1927044B044B044B();
                f43044B044B044B = m1927044B044B044B();
            }
            return c0114;
        }

        /* JADX INFO: renamed from: є0454є0454єє0454, reason: contains not printable characters */
        public final C0114<JsonArray> m1932045404540454() {
            if (((f45044B044B + m1926044B044B044B()) * f45044B044B) % m1925044B044B044B044B() != f43044B044B044B) {
                f45044B044B = m1927044B044B044B();
                f43044B044B044B = m1927044B044B044B();
            }
            return f54046304630463;
        }

        /* JADX INFO: renamed from: є0454єє0454є0454, reason: contains not printable characters */
        public final C0114<JsonArray> m1933045404540454() {
            C0114<JsonArray> c0114 = f56046304630463;
            int i = f45044B044B;
            if (((f42044B044B044B044B + i) * i) % f44044B044B044B044B != m1924044B044B044B044B044B()) {
                f45044B044B = m1927044B044B044B();
                f43044B044B044B = m1927044B044B044B();
            }
            int i2 = f45044B044B;
            if (((f42044B044B044B044B + i2) * i2) % f44044B044B044B044B != f43044B044B044B) {
                f45044B044B = m1927044B044B044B();
                f43044B044B044B = m1927044B044B044B();
            }
            return c0114;
        }

        /* JADX INFO: renamed from: єє045404540454є0454, reason: contains not printable characters */
        public final C0114<JsonArray> m19340454045404540454() {
            C0114<JsonArray> c0114 = f4604630463046304630463;
            int i = f45044B044B;
            if ((i * (f42044B044B044B044B + i)) % f44044B044B044B044B != 0) {
                f45044B044B = m1927044B044B044B();
                f43044B044B044B = 27;
            }
            return c0114;
        }

        /* JADX INFO: renamed from: єє0454є0454є0454, reason: contains not printable characters */
        public final C0114<JsonArray> m1935045404540454() {
            int i = f45044B044B;
            int i2 = f42044B044B044B044B;
            int i3 = (i + i2) * i;
            int i4 = i * (i2 + i);
            int i5 = f44044B044B044B044B;
            if (i4 % i5 != 0) {
                f45044B044B = 53;
                f43044B044B044B = 77;
            }
            if (i3 % i5 != 0) {
                f45044B044B = m1927044B044B044B();
                f43044B044B044B = m1927044B044B044B();
            }
            return f62046304630463;
        }

        /* JADX INFO: renamed from: єє0454єє04540454, reason: contains not printable characters */
        public final C0114<JsonArray> m1936045404540454() {
            int i = f45044B044B;
            if (((f42044B044B044B044B + i) * i) % f44044B044B044B044B != f43044B044B044B) {
                f45044B044B = 57;
                f43044B044B044B = 8;
            }
            return f63046304630463;
        }

        /* JADX INFO: renamed from: єєє04540454є0454, reason: contains not printable characters */
        public final C0114<JsonArray> m1937045404540454() {
            C0114<JsonArray> c0114 = f64046304630463;
            int i = f45044B044B;
            if ((i * (f42044B044B044B044B + i)) % f44044B044B044B044B != 0) {
                f45044B044B = m1927044B044B044B();
                f43044B044B044B = 6;
            }
            return c0114;
        }

        /* JADX INFO: renamed from: єєє0454є04540454, reason: contains not printable characters */
        public final C0114<JsonArray> m1938045404540454() {
            C0114<JsonArray> c0114 = f65046304630463;
            int i = f45044B044B;
            int i2 = f42044B044B044B044B;
            if (((m1926044B044B044B() + i) * i) % f44044B044B044B044B != 0) {
                f45044B044B = m1927044B044B044B();
                f43044B044B044B = m1927044B044B044B();
            }
            if (((i + i2) * f45044B044B) % f44044B044B044B044B != f43044B044B044B) {
                f45044B044B = m1927044B044B044B();
                f43044B044B044B = m1927044B044B044B();
            }
            return c0114;
        }

        /* JADX INFO: renamed from: єєєє045404540454, reason: contains not printable characters */
        public final C0114<JsonArray> m1939045404540454() {
            C0114<JsonArray> c0114 = f67046304630463;
            int i = f45044B044B;
            if ((i * (m1926044B044B044B() + i)) % f44044B044B044B044B != 0) {
                f45044B044B = m1927044B044B044B();
                f43044B044B044B = m1927044B044B044B();
            }
            return c0114;
        }

        /* JADX INFO: renamed from: єєєє0454є0454, reason: contains not printable characters */
        public final C0114<JsonArray> m194004540454() {
            C0114<JsonArray> c0114 = f6804630463;
            int i = f45044B044B;
            if (((f42044B044B044B044B + i) * i) % f44044B044B044B044B != f43044B044B044B) {
                f45044B044B = 99;
                f43044B044B044B = m1927044B044B044B();
            }
            return c0114;
        }

        /* JADX INFO: renamed from: єєєєє04540454, reason: contains not printable characters */
        public final C0114<JsonArray> m194104540454() {
            return f57046304630463;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ΰΰΰΰΰΰν$ΰνΰΰΰΰν, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0019\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0019\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0019\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0019\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0019\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/inmobile/sse/datacollection/providers/DataIdentifiers$DeviceIDs;", "", "()V", "ADVERTISING", "Lcom/inmobile/sse/datacollection/providers/DataIdentifier;", "", "getADVERTISING", "()Lcom/inmobile/sse/datacollection/providers/DataIdentifier;", "AFA_TOKEN", "getAFA_TOKEN", "ANDROID_ID", "getANDROID_ID", "ANOMALY", "getANOMALY", "DRM", "getDRM", "GSF", "getGSF", "RESILIENT", "getRESILIENT", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @SourceDebugExtension({"SMAP\nDataIdentifiers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataIdentifiers.kt\ncom/inmobile/sse/datacollection/providers/DataIdentifiers$DeviceIDs\n+ 2 DataIdentifiers.kt\ncom/inmobile/sse/datacollection/providers/DataIdentifiers\n*L\n1#1,120:1\n109#2,3:121\n109#2,3:124\n109#2,3:127\n109#2,3:130\n109#2,3:133\n109#2,3:136\n109#2,3:139\n*S KotlinDebug\n*F\n+ 1 DataIdentifiers.kt\ncom/inmobile/sse/datacollection/providers/DataIdentifiers$DeviceIDs\n*L\n97#1:121,3\n98#1:124,3\n99#1:127,3\n100#1:130,3\n101#1:133,3\n102#1:136,3\n103#1:139,3\n*E\n"})
    public static final class C0060 {

        /* JADX INFO: renamed from: ы044Bы044B044Bы044B, reason: contains not printable characters */
        public static int f70044B044B044B044B = 1;

        /* JADX INFO: renamed from: ы044Bыы044Bы044B, reason: contains not printable characters */
        public static int f71044B044B044B = 13;

        /* JADX INFO: renamed from: ыы044Bы044Bы044B, reason: contains not printable characters */
        public static int f72044B044B044B = 0;

        /* JADX INFO: renamed from: ыыы044B044Bы044B, reason: contains not printable characters */
        public static int f73044B044B044B = 2;

        /* JADX INFO: renamed from: ѣ04630463046304630463ѣ, reason: contains not printable characters */
        private static final C0114<String> f7404630463046304630463;

        /* JADX INFO: renamed from: ѣ04630463ѣѣѣ0463, reason: contains not printable characters */
        private static final C0114<String> f75046304630463;

        /* JADX INFO: renamed from: ѣ0463ѣ046304630463ѣ, reason: contains not printable characters */
        private static final C0114<String> f760463046304630463;

        /* JADX INFO: renamed from: ѣ0463ѣѣѣѣ0463, reason: contains not printable characters */
        private static final C0114<String> f7704630463;

        /* JADX INFO: renamed from: ѣѣ0463046304630463ѣ, reason: contains not printable characters */
        private static final C0114<String> f780463046304630463;

        /* JADX INFO: renamed from: ѣѣ0463ѣѣѣ0463, reason: contains not printable characters */
        private static final C0114<String> f7904630463;

        /* JADX INFO: renamed from: ѣѣѣ046304630463ѣ, reason: contains not printable characters */
        public static final C0060 f80046304630463 = new C0060();

        /* JADX INFO: renamed from: ѣѣѣѣѣѣ0463, reason: contains not printable characters */
        private static final C0114<String> f810463;

        static {
            C0058 c0058 = C0058.f80453045304530453;
            C0114<String> c0114 = new C0114<>("id_afa_token", Reflection.nullableTypeOf(String.class));
            C0058.m18920454045404540454().add(c0114);
            f760463046304630463 = c0114;
            C0114<String> c0115 = new C0114<>("id_advertising", Reflection.nullableTypeOf(String.class));
            C0058.m18920454045404540454().add(c0115);
            f780463046304630463 = c0115;
            C0114<String> c0116 = new C0114<>("id_android_id", Reflection.nullableTypeOf(String.class));
            C0058.m18920454045404540454().add(c0116);
            f7404630463046304630463 = c0116;
            C0114<String> c0117 = new C0114<>("id_anomaly", Reflection.typeOf(String.class));
            C0058.m18920454045404540454().add(c0117);
            f810463 = c0117;
            C0114<String> c0118 = new C0114<>("id_drm", Reflection.nullableTypeOf(String.class));
            if (((m1944044B044B044B044B() + f70044B044B044B044B) * m1944044B044B044B044B()) % f73044B044B044B != f72044B044B044B) {
                f71044B044B044B = 60;
                f72044B044B044B = 70;
            }
            C0058.m18920454045404540454().add(c0118);
            f7704630463 = c0118;
            C0114<String> c0119 = new C0114<>("id_gsf", Reflection.nullableTypeOf(String.class));
            C0058.m18920454045404540454().add(c0119);
            f7904630463 = c0119;
            int i = f71044B044B044B;
            if ((i * (f70044B044B044B044B + i)) % f73044B044B044B != 0) {
                f71044B044B044B = m1944044B044B044B044B();
                f72044B044B044B = 85;
            }
            C0114<String> c01110 = new C0114<>("id_resilient", Reflection.typeOf(String.class));
            C0058.m18920454045404540454().add(c01110);
            f75046304630463 = c01110;
        }

        private C0060() {
        }

        /* JADX INFO: renamed from: ы044B044B044B044Bы044B, reason: contains not printable characters */
        public static int m1942044B044B044B044B044B() {
            return 2;
        }

        /* JADX INFO: renamed from: ы044B044Bы044Bы044B, reason: contains not printable characters */
        public static int m1943044B044B044B044B() {
            return 1;
        }

        /* JADX INFO: renamed from: ыы044B044B044Bы044B, reason: contains not printable characters */
        public static int m1944044B044B044B044B() {
            return 65;
        }

        /* JADX INFO: renamed from: є04540454045404540454є, reason: contains not printable characters */
        public final C0114<String> m194504540454045404540454() {
            int iM1943044B044B044B044B = (f71044B044B044B + m1943044B044B044B044B()) * f71044B044B044B;
            int i = f73044B044B044B;
            if (iM1943044B044B044B044B % i != f72044B044B044B) {
                f71044B044B044B = 45;
                if ((45 * (f70044B044B044B044B + 45)) % i != 0) {
                    f71044B044B044B = 42;
                    f72044B044B044B = m1944044B044B044B044B();
                }
                f72044B044B044B = 66;
            }
            return f760463046304630463;
        }

        /* JADX INFO: renamed from: є04540454єєє0454, reason: contains not printable characters */
        public final C0114<String> m1946045404540454() {
            C0114<String> c0114 = f7904630463;
            if (((f71044B044B044B + m1943044B044B044B044B()) * f71044B044B044B) % f73044B044B044B != f72044B044B044B) {
                f71044B044B044B = m1944044B044B044B044B();
                int iM1944044B044B044B044B = m1944044B044B044B044B();
                int i = f71044B044B044B;
                if ((i * (f70044B044B044B044B + i)) % f73044B044B044B != 0) {
                    f71044B044B044B = m1944044B044B044B044B();
                    f72044B044B044B = 61;
                }
                f72044B044B044B = iM1944044B044B044B044B;
            }
            return c0114;
        }

        /* JADX INFO: renamed from: є0454єєєє0454, reason: contains not printable characters */
        public final C0114<String> m194704540454() {
            int i = f71044B044B044B;
            int i2 = f70044B044B044B044B;
            int i3 = f73044B044B044B;
            int i4 = ((i + i2) * i) % i3;
            if ((i * (i2 + i)) % i3 != 0) {
                f71044B044B044B = 92;
                f72044B044B044B = m1944044B044B044B044B();
            }
            if (i4 != f72044B044B044B) {
                f71044B044B044B = m1944044B044B044B044B();
                f72044B044B044B = m1944044B044B044B044B();
            }
            return f810463;
        }

        /* JADX INFO: renamed from: єє0454045404540454є, reason: contains not printable characters */
        public final C0114<String> m19480454045404540454() {
            C0114<String> c0114 = f780463046304630463;
            int i = f71044B044B044B;
            if ((i * (f70044B044B044B044B + i)) % m1942044B044B044B044B044B() != 0) {
                f71044B044B044B = 73;
                f72044B044B044B = 13;
                if ((73 * (f70044B044B044B044B + 73)) % f73044B044B044B != 0) {
                    f71044B044B044B = 99;
                    f72044B044B044B = 37;
                }
            }
            return c0114;
        }

        /* JADX INFO: renamed from: єє0454єєє0454, reason: contains not printable characters */
        public final C0114<String> m194904540454() {
            return f7704630463;
        }

        /* JADX INFO: renamed from: єєє0454єє0454, reason: contains not printable characters */
        public final C0114<String> m195004540454() {
            int i = f71044B044B044B;
            if (((f70044B044B044B044B + i) * i) % f73044B044B044B != f72044B044B044B) {
                f71044B044B044B = 91;
                f72044B044B044B = m1944044B044B044B044B();
            }
            return f75046304630463;
        }

        /* JADX INFO: renamed from: єєєєєє0454, reason: contains not printable characters */
        public final C0114<String> m19510454() {
            C0114<String> c0114 = f7404630463046304630463;
            int i = f71044B044B044B;
            if (((f70044B044B044B044B + i) * i) % f73044B044B044B != f72044B044B044B) {
                f71044B044B044B = 8;
                f72044B044B044B = 2;
            }
            return c0114;
        }
    }

    static {
        C0114<C0099> c0114 = new C0114<>("accelerometer_snapshot", Reflection.typeOf(C0099.class));
        m18920454045404540454().add(c0114);
        f504530453045304530453 = c0114;
        int i = f2044B044B;
        if (((f1044B044B044B + i) * i) % f4044B044B != f3044B044B) {
            f2044B044B = m1890044B044B044B();
            f3044B044B = 33;
        }
        C0114<AccelerometerData> c0115 = new C0114<>("accelerometer_gyro_data", Reflection.typeOf(AccelerometerData.class));
        m18920454045404540454().add(c0115);
        f14045304530453 = c0115;
        KTypeProjection.Companion companion = KTypeProjection.Companion;
        C0114<List<DisplayInfo>> c0116 = new C0114<>("display_info", Reflection.typeOf(List.class, companion.invariant(Reflection.typeOf(DisplayInfo.class))));
        m18920454045404540454().add(c0116);
        f90453045304530453 = c0116;
        C0114<Boolean> c0117 = new C0114<>("frida_detected", Reflection.typeOf(Boolean.TYPE));
        m18920454045404540454().add(c0117);
        f120453045304530453 = c0117;
        C0114<Location> c0118 = new C0114<>("location_last_known_gps", Reflection.nullableTypeOf(Location.class));
        m18920454045404540454().add(c0118);
        f604530453045304530453 = c0118;
        C0114<Location> c0119 = new C0114<>("location_last_known_network", Reflection.nullableTypeOf(Location.class));
        m18920454045404540454().add(c0119);
        f130453045304530453 = c0119;
        C0114<Location> c01110 = new C0114<>("location_polled_gps", Reflection.nullableTypeOf(Location.class));
        m18920454045404540454().add(c01110);
        f704530453045304530453 = c01110;
        C0114<Location> c01111 = new C0114<>("location_polled_network", Reflection.nullableTypeOf(Location.class));
        m18920454045404540454().add(c01111);
        f1004530453045304530453 = c01111;
        C0114<MalwareLog> c01112 = new C0114<>("malware_report", Reflection.typeOf(MalwareLog.class));
        m18920454045404540454().add(c01112);
        f280463 = c01112;
        C0114<String> c01113 = new C0114<>("malware_sigfile_version", Reflection.typeOf(String.class));
        m18920454045404540454().add(c01113);
        f350463 = c01113;
        C0114<List<String>> c01114 = new C0114<>("telephone_numbers", Reflection.typeOf(List.class, companion.invariant(Reflection.typeOf(String.class))));
        m18920454045404540454().add(c01114);
        f2104630463 = c01114;
        C0114<Integer> c01115 = new C0114<>("cell_tower_id", Reflection.nullableTypeOf(Integer.class));
        m18920454045404540454().add(c01115);
        f380463 = c01115;
        C0114<Integer> c01116 = new C0114<>("local_area_code", Reflection.nullableTypeOf(Integer.class));
        m18920454045404540454().add(c01116);
        f2404630463 = c01116;
        int i2 = f2044B044B;
        if (((f1044B044B044B + i2) * i2) % f4044B044B != f3044B044B) {
            f2044B044B = m1890044B044B044B();
            f3044B044B = 70;
        }
        C0114<String> c01117 = new C0114<>("mobile_country_code", Reflection.nullableTypeOf(String.class));
        m18920454045404540454().add(c01117);
        f3104630463 = c01117;
        C0114<String> c01118 = new C0114<>("iso_country_code", Reflection.nullableTypeOf(String.class));
        m18920454045404540454().add(c01118);
        f17046304630463 = c01118;
        int i3 = f2044B044B;
        if ((i3 * (f1044B044B044B + i3)) % f4044B044B != 0) {
            f2044B044B = 9;
            f3044B044B = m1890044B044B044B();
        }
        KType kTypeNullableTypeOf = Reflection.nullableTypeOf(String.class);
        int i4 = f2044B044B;
        if (((f1044B044B044B + i4) * i4) % f4044B044B != f3044B044B) {
            f2044B044B = 9;
            f3044B044B = 56;
        }
        C0114<String> c01119 = new C0114<>("mobile_network_code", kTypeNullableTypeOf);
        m18920454045404540454().add(c01119);
        f400463 = c01119;
        C0114<Integer> c01120 = new C0114<>("cell_tower_longitude", Reflection.nullableTypeOf(Integer.class));
        m18920454045404540454().add(c01120);
        f2604630463 = c01120;
        C0114<Integer> c01121 = new C0114<>("cell_tower_latitude", Reflection.nullableTypeOf(Integer.class));
        m18920454045404540454().add(c01121);
        f3304630463 = c01121;
        C0114<String> c01122 = new C0114<>("subscriber_id", Reflection.nullableTypeOf(String.class));
        m18920454045404540454().add(c01122);
        f19046304630463 = c01122;
        C0114<String> c01123 = new C0114<>("network_type", Reflection.nullableTypeOf(String.class));
        m18920454045404540454().add(c01123);
        f3604630463 = c01123;
        int i5 = f2044B044B;
        if ((i5 * (f1044B044B044B + i5)) % f4044B044B != 0) {
            f2044B044B = 9;
            f3044B044B = m1890044B044B044B();
        }
        C0114<String> c01124 = new C0114<>("phone_type", Reflection.nullableTypeOf(String.class));
        m18920454045404540454().add(c01124);
        int i6 = f2044B044B;
        if ((i6 * (f1044B044B044B + i6)) % f4044B044B != 0) {
            f2044B044B = 52;
            f3044B044B = 76;
        }
        f22046304630463 = c01124;
        KType kTypeNullableTypeOf2 = Reflection.nullableTypeOf(String.class);
        int iM1890044B044B044B = m1890044B044B044B();
        if ((iM1890044B044B044B * (f1044B044B044B + iM1890044B044B044B)) % f4044B044B != 0) {
            f2044B044B = m1890044B044B044B();
            f3044B044B = 66;
        }
        C0114<String> c01125 = new C0114<>("sim_state", kTypeNullableTypeOf2);
        m18920454045404540454().add(c01125);
        f29046304630463 = c01125;
        C0114<String> c01126 = new C0114<>("network_name", Reflection.nullableTypeOf(String.class));
        m18920454045404540454().add(c01126);
        f150463046304630463 = c01126;
        C0114<String> c01127 = new C0114<>("group_identifier_level1", Reflection.nullableTypeOf(String.class));
        m18920454045404540454().add(c01127);
        f410463 = c01127;
        C0114<String> c01128 = new C0114<>("mms_user_agent_profile", Reflection.nullableTypeOf(String.class));
        m18920454045404540454().add(c01128);
        f2704630463 = c01128;
        C0114<String> c01129 = new C0114<>("mms_user_agent", Reflection.nullableTypeOf(String.class));
        m18920454045404540454().add(c01129);
        f3404630463 = c01129;
        C0114<String> c01130 = new C0114<>("network_country_iso", Reflection.nullableTypeOf(String.class));
        m18920454045404540454().add(c01130);
        f20046304630463 = c01130;
        C0114<Integer> c01131 = new C0114<>("phone_count", Reflection.nullableTypeOf(Integer.class));
        m18920454045404540454().add(c01131);
        f3704630463 = c01131;
        C0114<Boolean> c01132 = new C0114<>("has_icc_card", Reflection.nullableTypeOf(Boolean.class));
        m18920454045404540454().add(c01132);
        f23046304630463 = c01132;
        C0114<Boolean> c01133 = new C0114<>("hearing_aid_compatible", Reflection.nullableTypeOf(Boolean.class));
        m18920454045404540454().add(c01133);
        f30046304630463 = c01133;
        C0114<Boolean> c01134 = new C0114<>("is_network_roaming", Reflection.nullableTypeOf(Boolean.class));
        m18920454045404540454().add(c01134);
        f160463046304630463 = c01134;
        C0114<Boolean> c01135 = new C0114<>("is_sms_capable", Reflection.nullableTypeOf(Boolean.class));
        m18920454045404540454().add(c01135);
        f3904630463 = c01135;
        C0114<Boolean> c01136 = new C0114<>("is_tty_mode_supported", Reflection.nullableTypeOf(Boolean.class));
        m18920454045404540454().add(c01136);
        f25046304630463 = c01136;
        C0114<Boolean> c01137 = new C0114<>("is_voice_capable", Reflection.nullableTypeOf(Boolean.class));
        m18920454045404540454().add(c01137);
        f32046304630463 = c01137;
        C0114<Boolean> c01138 = new C0114<>("is_world_phone", Reflection.nullableTypeOf(Boolean.class));
        m18920454045404540454().add(c01138);
        f180463046304630463 = c01138;
    }

    private C0058() {
    }

    /* JADX INFO: renamed from: ы044B044B044Bыы044B, reason: contains not printable characters */
    public static int m1888044B044B044B044B() {
        return 1;
    }

    /* JADX INFO: renamed from: ы044Bы044Bыы044B, reason: contains not printable characters */
    public static int m1889044B044B044B() {
        return 0;
    }

    /* JADX INFO: renamed from: ыы044B044Bыы044B, reason: contains not printable characters */
    public static int m1890044B044B044B() {
        return 76;
    }

    /* JADX INFO: renamed from: ыыыы044Bы044B, reason: contains not printable characters */
    public static int m1891044B044B() {
        return 2;
    }

    /* JADX INFO: renamed from: єєє0454045404540454, reason: contains not printable characters */
    public static final /* synthetic */ List m18920454045404540454() {
        List<C0114<?>> list = f110453045304530453;
        int i = f2044B044B;
        int i2 = (f1044B044B044B + i) * i;
        int iM1891044B044B = m1891044B044B();
        int i3 = f2044B044B;
        if (((f1044B044B044B + i3) * i3) % m1891044B044B() != m1889044B044B044B()) {
            f2044B044B = 19;
            f3044B044B = m1890044B044B044B();
        }
        if (i2 % iM1891044B044B != f3044B044B) {
            f2044B044B = m1890044B044B044B();
            f3044B044B = m1890044B044B044B();
        }
        return list;
    }

    /* JADX INFO: renamed from: У04230423042304230423У, reason: contains not printable characters */
    public final C0114<Integer> m189304230423042304230423() {
        int i = f2044B044B;
        if ((i * (f1044B044B044B + i)) % f4044B044B != 0) {
            f2044B044B = m1890044B044B044B();
            f3044B044B = m1890044B044B044B();
        }
        int i2 = f2044B044B;
        if ((i2 * (f1044B044B044B + i2)) % f4044B044B != 0) {
            f2044B044B = m1890044B044B044B();
            f3044B044B = m1890044B044B044B();
        }
        return f3704630463;
    }

    /* JADX INFO: renamed from: У0423042304230423УУ, reason: contains not printable characters */
    public final C0114<Boolean> m18940423042304230423() {
        C0114<Boolean> c0114 = f23046304630463;
        int i = f2044B044B;
        if ((i * (f1044B044B044B + i)) % f4044B044B != 0) {
            f2044B044B = 90;
            f3044B044B = m1890044B044B044B();
        }
        return c0114;
    }

    /* JADX INFO: renamed from: У042304230423У0423У, reason: contains not printable characters */
    public final C0114<Integer> m18950423042304230423() {
        C0114<Integer> c0114 = f2404630463;
        if (((f2044B044B + m1888044B044B044B044B()) * f2044B044B) % m1891044B044B() != f3044B044B) {
            int i = f2044B044B;
            if (((f1044B044B044B + i) * i) % f4044B044B != m1889044B044B044B()) {
                f2044B044B = 41;
                f3044B044B = m1890044B044B044B();
            }
            f2044B044B = m1890044B044B044B();
            f3044B044B = 70;
        }
        return c0114;
    }

    /* JADX INFO: renamed from: У04230423У04230423У, reason: contains not printable characters */
    public final C0114<String> m18960423042304230423() {
        int i = f2044B044B;
        if (((f1044B044B044B + i) * i) % f4044B044B != f3044B044B) {
            f2044B044B = m1890044B044B044B();
            f3044B044B = m1890044B044B044B();
            if (((m1890044B044B044B() + m1888044B044B044B044B()) * m1890044B044B044B()) % f4044B044B != m1889044B044B044B()) {
                f2044B044B = m1890044B044B044B();
                f3044B044B = 12;
            }
        }
        return f400463;
    }

    /* JADX INFO: renamed from: У04230423У0423УУ, reason: contains not printable characters */
    public final C0114<Integer> m1897042304230423() {
        C0114<Integer> c0114 = f380463;
        int i = f2044B044B;
        if (((f1044B044B044B + i) * i) % f4044B044B != f3044B044B) {
            int iM1890044B044B044B = m1890044B044B044B();
            int i2 = f2044B044B;
            if ((i2 * (f1044B044B044B + i2)) % f4044B044B != 0) {
                f2044B044B = 62;
                f3044B044B = 3;
            }
            f2044B044B = iM1890044B044B044B;
            f3044B044B = 40;
        }
        return c0114;
    }

    /* JADX INFO: renamed from: У04230423УУ0423У, reason: contains not printable characters */
    public final C0114<Boolean> m1898042304230423() {
        C0114<Boolean> c0114 = f3904630463;
        int i = f2044B044B;
        if (((f1044B044B044B + i) * i) % m1891044B044B() != f3044B044B) {
            int i2 = f2044B044B;
            if ((i2 * (f1044B044B044B + i2)) % f4044B044B != 0) {
                f2044B044B = 47;
                f3044B044B = 9;
            }
            f2044B044B = m1890044B044B044B();
            f3044B044B = 63;
        }
        return c0114;
    }

    /* JADX INFO: renamed from: У04230423УУУУ, reason: contains not printable characters */
    public final C0114<Boolean> m189904230423() {
        C0114<Boolean> c0114 = f120453045304530453;
        int i = f2044B044B;
        if (((f1044B044B044B + i) * i) % f4044B044B != f3044B044B) {
            f2044B044B = 29;
            f3044B044B = m1890044B044B044B();
        }
        return c0114;
    }

    /* JADX INFO: renamed from: У0423У042304230423У, reason: contains not printable characters */
    public final C0114<String> m19000423042304230423() {
        int i = f2044B044B;
        int i2 = f1044B044B044B;
        int i3 = f4044B044B;
        int i4 = ((i + i2) * i) % i3;
        int i5 = f3044B044B;
        if (((i2 + i) * i) % i3 != i5) {
            f2044B044B = m1890044B044B044B();
            f3044B044B = 3;
        }
        if (i4 != i5) {
            f2044B044B = 14;
            f3044B044B = 28;
        }
        return f150463046304630463;
    }

    /* JADX INFO: renamed from: У0423У04230423УУ, reason: contains not printable characters */
    public final C0114<Integer> m1901042304230423() {
        C0114<Integer> c0114 = f2604630463;
        int i = f2044B044B;
        int i2 = f1044B044B044B;
        if ((i * (i + i2)) % f4044B044B != 0) {
            f2044B044B = 97;
            f3044B044B = 78;
        }
        int i3 = f2044B044B;
        if (((i2 + i3) * i3) % m1891044B044B() != f3044B044B) {
            f2044B044B = m1890044B044B044B();
            f3044B044B = m1890044B044B044B();
        }
        return c0114;
    }

    /* JADX INFO: renamed from: У0423У0423У0423У, reason: contains not printable characters */
    public final C0114<Boolean> m1902042304230423() {
        int i = f2044B044B;
        if (((f1044B044B044B + i) * i) % f4044B044B != f3044B044B) {
            f2044B044B = m1890044B044B044B();
            f3044B044B = m1890044B044B044B();
        }
        C0114<Boolean> c0114 = f32046304630463;
        if (((m1890044B044B044B() + m1888044B044B044B044B()) * m1890044B044B044B()) % f4044B044B != m1889044B044B044B()) {
            f2044B044B = m1890044B044B044B();
            f3044B044B = m1890044B044B044B();
        }
        return c0114;
    }

    /* JADX INFO: renamed from: У0423УУ04230423У, reason: contains not printable characters */
    public final C0114<String> m1903042304230423() {
        int i = f2044B044B;
        if (((f1044B044B044B + i) * i) % f4044B044B != f3044B044B) {
            f2044B044B = m1890044B044B044B();
            f3044B044B = m1890044B044B044B();
            int i2 = f2044B044B;
            if (((f1044B044B044B + i2) * i2) % m1891044B044B() != f3044B044B) {
                f2044B044B = 94;
                f3044B044B = m1890044B044B044B();
            }
        }
        return f2704630463;
    }

    /* JADX INFO: renamed from: У0423УУ0423УУ, reason: contains not printable characters */
    public final C0114<String> m190404230423() {
        C0114<String> c0114 = f350463;
        if (((m1890044B044B044B() + f1044B044B044B) * m1890044B044B044B()) % f4044B044B != f3044B044B) {
            if (((m1890044B044B044B() + f1044B044B044B) * m1890044B044B044B()) % f4044B044B != f3044B044B) {
                f2044B044B = 44;
                f3044B044B = m1890044B044B044B();
            }
            f2044B044B = 21;
            f3044B044B = m1890044B044B044B();
        }
        return c0114;
    }

    /* JADX INFO: renamed from: У0423УУУ0423У, reason: contains not printable characters */
    public final C0114<String> m190504230423() {
        C0114<String> c0114 = f17046304630463;
        int i = f2044B044B;
        if (((f1044B044B044B + i) * i) % f4044B044B != f3044B044B) {
            f2044B044B = m1890044B044B044B();
            f3044B044B = m1890044B044B044B();
        }
        int i2 = f2044B044B;
        if (((f1044B044B044B + i2) * i2) % f4044B044B != f3044B044B) {
            f2044B044B = m1890044B044B044B();
            f3044B044B = m1890044B044B044B();
        }
        return c0114;
    }

    /* JADX INFO: renamed from: У0423УУУУ0423, reason: contains not printable characters */
    public final C0114<String> m190604230423() {
        C0114<String> c0114 = f29046304630463;
        int i = f2044B044B;
        if ((i * (f1044B044B044B + i)) % f4044B044B != 0) {
            f2044B044B = m1890044B044B044B();
            f3044B044B = 14;
        }
        int i2 = f2044B044B;
        if ((i2 * (f1044B044B044B + i2)) % f4044B044B != 0) {
            f2044B044B = 34;
            f3044B044B = m1890044B044B044B();
        }
        return c0114;
    }

    /* JADX INFO: renamed from: У0423УУУУУ, reason: contains not printable characters */
    public final C0114<C0099> m19070423() {
        C0114<C0099> c0114 = f504530453045304530453;
        int i = f2044B044B;
        int i2 = f1044B044B044B;
        int i3 = f4044B044B;
        if (((i + i2) * i) % i3 != f3044B044B) {
            if (((i2 + i) * i) % i3 != m1889044B044B044B()) {
                f2044B044B = m1890044B044B044B();
                f3044B044B = m1890044B044B044B();
            }
            f2044B044B = 6;
            f3044B044B = 99;
        }
        return c0114;
    }

    /* JADX INFO: renamed from: УУ0423042304230423У, reason: contains not printable characters */
    public final C0114<String> m19080423042304230423() {
        C0114<String> c0114 = f3604630463;
        int i = f2044B044B;
        int i2 = f1044B044B044B;
        int i3 = f4044B044B;
        if (((i + i2) * i) % i3 != f3044B044B) {
            if ((i * (i2 + i)) % i3 != 0) {
                f2044B044B = 72;
                f3044B044B = m1890044B044B044B();
            }
            f2044B044B = m1890044B044B044B();
            f3044B044B = 72;
        }
        return c0114;
    }

    /* JADX INFO: renamed from: УУ042304230423УУ, reason: contains not printable characters */
    public final C0114<String> m1909042304230423() {
        int i = f2044B044B;
        int i2 = f1044B044B044B;
        int i3 = i + i2;
        if (((i2 + i) * i) % f4044B044B != m1889044B044B044B()) {
            f2044B044B = m1890044B044B044B();
            f3044B044B = m1890044B044B044B();
        }
        if ((i3 * i) % m1891044B044B() != f3044B044B) {
            f2044B044B = m1890044B044B044B();
            f3044B044B = 66;
        }
        return f410463;
    }

    /* JADX INFO: renamed from: УУ04230423У0423У, reason: contains not printable characters */
    public final C0114<Boolean> m1910042304230423() {
        int i = f2044B044B;
        if (((f1044B044B044B + i) * i) % f4044B044B != f3044B044B) {
            f2044B044B = m1890044B044B044B();
            f3044B044B = m1890044B044B044B();
        }
        C0114<Boolean> c0114 = f180463046304630463;
        int i2 = f2044B044B;
        if (((f1044B044B044B + i2) * i2) % m1891044B044B() != f3044B044B) {
            f2044B044B = 93;
            f3044B044B = m1890044B044B044B();
        }
        return c0114;
    }

    /* JADX INFO: renamed from: УУ0423У04230423У, reason: contains not printable characters */
    public final C0114<String> m1911042304230423() {
        int iM1890044B044B044B = (m1890044B044B044B() + f1044B044B044B) * m1890044B044B044B();
        int i = f4044B044B;
        if (((f2044B044B + m1888044B044B044B044B()) * f2044B044B) % f4044B044B != f3044B044B) {
            f2044B044B = m1890044B044B044B();
            f3044B044B = m1890044B044B044B();
        }
        if (iM1890044B044B044B % i != m1889044B044B044B()) {
            f2044B044B = m1890044B044B044B();
            f3044B044B = 46;
        }
        return f3104630463;
    }

    /* JADX INFO: renamed from: УУ0423У0423УУ, reason: contains not printable characters */
    public final C0114<List<String>> m191204230423() {
        int i = f2044B044B;
        if ((i * (f1044B044B044B + i)) % f4044B044B != 0) {
            f2044B044B = m1890044B044B044B();
            f3044B044B = m1890044B044B044B();
        }
        C0114<List<String>> c0114 = f2104630463;
        int i2 = f2044B044B;
        if ((i2 * (f1044B044B044B + i2)) % f4044B044B != 0) {
            f2044B044B = m1890044B044B044B();
            f3044B044B = m1890044B044B044B();
        }
        return c0114;
    }

    /* JADX INFO: renamed from: УУ0423УУ0423У, reason: contains not printable characters */
    public final C0114<Boolean> m191304230423() {
        C0114<Boolean> c0114 = f160463046304630463;
        int i = f2044B044B;
        if ((i * (f1044B044B044B + i)) % m1891044B044B() != 0) {
            int i2 = f2044B044B;
            if ((i2 * (f1044B044B044B + i2)) % f4044B044B != 0) {
                f2044B044B = 7;
                f3044B044B = 65;
            }
            f2044B044B = m1890044B044B044B();
            f3044B044B = 19;
        }
        return c0114;
    }

    /* JADX INFO: renamed from: УУ0423УУУ0423, reason: contains not printable characters */
    public final C0114<String> m191404230423() {
        C0114<String> c0114 = f19046304630463;
        int i = f2044B044B;
        int i2 = f1044B044B044B;
        if (((i + i2) * i) % f4044B044B != f3044B044B) {
            f2044B044B = 50;
            f3044B044B = 89;
            if (((i2 + 50) * 50) % m1891044B044B() != f3044B044B) {
                f2044B044B = m1890044B044B044B();
                f3044B044B = m1890044B044B044B();
            }
        }
        return c0114;
    }

    /* JADX INFO: renamed from: УУ0423УУУУ, reason: contains not printable characters */
    public final C0114<List<DisplayInfo>> m19150423() {
        int i = f2044B044B;
        if ((i * (m1888044B044B044B044B() + i)) % f4044B044B != 0) {
            f2044B044B = m1890044B044B044B();
            f3044B044B = 60;
        }
        C0114<List<DisplayInfo>> c0114 = f90453045304530453;
        if (((f2044B044B + m1888044B044B044B044B()) * f2044B044B) % f4044B044B != f3044B044B) {
            f2044B044B = 81;
            f3044B044B = m1890044B044B044B();
        }
        return c0114;
    }

    /* JADX INFO: renamed from: УУУ042304230423У, reason: contains not printable characters */
    public final C0114<String> m1916042304230423() {
        C0114<String> c0114 = f20046304630463;
        int i = f2044B044B;
        int i2 = f1044B044B044B;
        int i3 = f4044B044B;
        if (((i + i2) * i) % i3 != 0) {
            if (((i2 + i) * i) % i3 != m1889044B044B044B()) {
                f2044B044B = 29;
                f3044B044B = m1890044B044B044B();
            }
            f2044B044B = m1890044B044B044B();
            f3044B044B = 3;
        }
        return c0114;
    }

    /* JADX INFO: renamed from: УУУ04230423УУ, reason: contains not printable characters */
    public final C0114<Integer> m191704230423() {
        return f3304630463;
    }

    /* JADX INFO: renamed from: УУУ0423У0423У, reason: contains not printable characters */
    public final C0114<Boolean> m191804230423() {
        int i = f2044B044B;
        if ((i * (f1044B044B044B + i)) % f4044B044B != 0) {
            f2044B044B = 22;
            f3044B044B = 71;
        }
        return f25046304630463;
    }

    /* JADX INFO: renamed from: УУУУ04230423У, reason: contains not printable characters */
    public final C0114<String> m191904230423() {
        int i = f2044B044B;
        int i2 = i * (f1044B044B044B + i);
        int iM1891044B044B = m1891044B044B();
        int i3 = f2044B044B;
        if ((i3 * (f1044B044B044B + i3)) % f4044B044B != 0) {
            f2044B044B = m1890044B044B044B();
            f3044B044B = 81;
        }
        if (i2 % iM1891044B044B != 0) {
            f2044B044B = m1890044B044B044B();
            f3044B044B = m1890044B044B044B();
        }
        return f3404630463;
    }

    /* JADX INFO: renamed from: УУУУ0423УУ, reason: contains not printable characters */
    public final C0114<MalwareLog> m19200423() {
        int i = f2044B044B;
        if (((f1044B044B044B + i) * i) % f4044B044B != m1889044B044B044B()) {
            f2044B044B = 41;
            f3044B044B = 71;
            if (((41 + m1888044B044B044B044B()) * f2044B044B) % f4044B044B != f3044B044B) {
                f2044B044B = 84;
                f3044B044B = 90;
            }
        }
        return f280463;
    }

    /* JADX INFO: renamed from: УУУУУ0423У, reason: contains not printable characters */
    public final C0114<Boolean> m19210423() {
        C0114<Boolean> c0114 = f30046304630463;
        int i = f2044B044B;
        if (((f1044B044B044B + i) * i) % f4044B044B != f3044B044B) {
            f2044B044B = 98;
            f3044B044B = m1890044B044B044B();
            int i2 = f2044B044B;
            if ((i2 * (f1044B044B044B + i2)) % f4044B044B != 0) {
                f2044B044B = m1890044B044B044B();
                f3044B044B = m1890044B044B044B();
            }
        }
        return c0114;
    }

    /* JADX INFO: renamed from: УУУУУУ0423, reason: contains not printable characters */
    public final C0114<String> m19220423() {
        C0114<String> c0114 = f22046304630463;
        int i = f2044B044B;
        int i2 = f1044B044B044B;
        int i3 = i * (i + i2);
        int i4 = f4044B044B;
        if (i3 % i4 != 0) {
            f2044B044B = 18;
            f3044B044B = 59;
            if ((18 * (i2 + 18)) % i4 != 0) {
                f2044B044B = m1890044B044B044B();
                f3044B044B = m1890044B044B044B();
            }
        }
        return c0114;
    }

    /* JADX INFO: renamed from: єє04540454045404540454, reason: contains not printable characters */
    public final C0114<AccelerometerData> m192304540454045404540454() {
        return f14045304530453;
    }
}
