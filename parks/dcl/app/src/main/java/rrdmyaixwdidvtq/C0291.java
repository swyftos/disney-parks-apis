package rrdmyaixwdidvtq;

import android.location.Location;
import com.inmobile.MMEConstants;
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
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b0\n\u0002\u0010!\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001:\u0002YZB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001f\u0010V\u001a\b\u0012\u0004\u0012\u0002HW0\u0004\"\u0006\b\u0000\u0010W\u0018\u00012\u0006\u0010X\u001a\u00020\u001fH\u0082\bR\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0007R\u001d\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0007R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0019\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0007R\u0019\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0007R\u0019\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0007R\u0019\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0007R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0007R\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0007R\u001d\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\f0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0007R\u0019\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0007R\u0019\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0007R\u0019\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0007R\u0019\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0007R\u0019\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u0007R\u0019\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u0007R\u0019\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u0007R\u0019\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u0007R\u0019\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\u0007R\u0019\u00106\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u0010\u0007R\u0019\u00108\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u0010\u0007R\u0019\u0010:\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0004¢\u0006\b\n\u0000\u001a\u0004\b;\u0010\u0007R\u0019\u0010<\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0\u0004¢\u0006\b\n\u0000\u001a\u0004\b=\u0010\u0007R\u0019\u0010>\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u0004¢\u0006\b\n\u0000\u001a\u0004\b?\u0010\u0007R\u0019\u0010@\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u0004¢\u0006\b\n\u0000\u001a\u0004\bA\u0010\u0007R\u0019\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u0004¢\u0006\b\n\u0000\u001a\u0004\bC\u0010\u0007R\u0019\u0010D\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u0004¢\u0006\b\n\u0000\u001a\u0004\bE\u0010\u0007R\u0019\u0010F\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u0004¢\u0006\b\n\u0000\u001a\u0004\bG\u0010\u0007R\u0019\u0010H\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u0004¢\u0006\b\n\u0000\u001a\u0004\bI\u0010\u0007R\u0019\u0010J\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u0004¢\u0006\b\n\u0000\u001a\u0004\bK\u0010\u0007R\u0019\u0010L\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0\u0004¢\u0006\b\n\u0000\u001a\u0004\bM\u0010\u0007R\u0019\u0010N\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u0004¢\u0006\b\n\u0000\u001a\u0004\bO\u0010\u0007R\u0019\u0010P\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u0004¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010\u0007R\u0019\u0010R\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u0004¢\u0006\b\n\u0000\u001a\u0004\bS\u0010\u0007R\u0018\u0010T\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040UX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006["}, d2 = {"Lcom/inmobile/sse/datacollection/providers/DataIdentifiers;", "", "()V", "ACCELEROMETER_GYRO_DATA", "Lcom/inmobile/sse/datacollection/providers/DataIdentifier;", "Lcom/inmobile/sse/models/AccelerometerData;", "getACCELEROMETER_GYRO_DATA", "()Lcom/inmobile/sse/datacollection/providers/DataIdentifier;", "ACCELEROMETER_SNAPSHOT", "Lcom/inmobile/sse/datacollection/snapshots/models/AccelerometerModel;", "getACCELEROMETER_SNAPSHOT", "DISPLAY_INFO", "", "Lcom/inmobile/sse/datacollection/snapshots/models/DisplayInfo;", "getDISPLAY_INFO", MMEConstants.FRIDA_DETECTED, "", "getFRIDA_DETECTED", "LOCATION_LAST_KNOWN_GPS", "Landroid/location/Location;", "getLOCATION_LAST_KNOWN_GPS", "LOCATION_LAST_KNOWN_NETWORK", "getLOCATION_LAST_KNOWN_NETWORK", "LOCATION_POLLED_GPS", "getLOCATION_POLLED_GPS", "LOCATION_POLLED_NETWORK", "getLOCATION_POLLED_NETWORK", "MALWARE_REPORT", "Lcom/inmobile/MalwareLog;", "getMALWARE_REPORT", "MALWARE_SIGFILE_VERSION", "", "getMALWARE_SIGFILE_VERSION", "TELEPHONE_NUMBERS", "getTELEPHONE_NUMBERS", "TELEPHONY_CELL_TOWER_ID", "", "getTELEPHONY_CELL_TOWER_ID", "TELEPHONY_CELL_TOWER_LATITUDE", "getTELEPHONY_CELL_TOWER_LATITUDE", "TELEPHONY_CELL_TOWER_LONGITUDE", "getTELEPHONY_CELL_TOWER_LONGITUDE", "TELEPHONY_GROUP_IDENTIFIER_LEVEL1", "getTELEPHONY_GROUP_IDENTIFIER_LEVEL1", "TELEPHONY_HAS_ICC_CARD", "getTELEPHONY_HAS_ICC_CARD", "TELEPHONY_HEARING_AID_COMPATIBLE", "getTELEPHONY_HEARING_AID_COMPATIBLE", "TELEPHONY_ISO_COUNTRY_CODE", "getTELEPHONY_ISO_COUNTRY_CODE", "TELEPHONY_IS_NETWORK_ROAMING", "getTELEPHONY_IS_NETWORK_ROAMING", "TELEPHONY_IS_SMS_CAPABLE", "getTELEPHONY_IS_SMS_CAPABLE", "TELEPHONY_IS_TTY_MODE_SUPPORTED", "getTELEPHONY_IS_TTY_MODE_SUPPORTED", "TELEPHONY_IS_VOICE_CAPABLE", "getTELEPHONY_IS_VOICE_CAPABLE", "TELEPHONY_IS_WORLD_PHONE", "getTELEPHONY_IS_WORLD_PHONE", "TELEPHONY_LOCAL_AREA_CODE", "getTELEPHONY_LOCAL_AREA_CODE", "TELEPHONY_MMS_USER_AGENT", "getTELEPHONY_MMS_USER_AGENT", "TELEPHONY_MMS_USER_AGENT_PROFILE", "getTELEPHONY_MMS_USER_AGENT_PROFILE", "TELEPHONY_MOBILE_COUNTRY_CODE", "getTELEPHONY_MOBILE_COUNTRY_CODE", "TELEPHONY_MOBILE_NETWORK_CODE", "getTELEPHONY_MOBILE_NETWORK_CODE", "TELEPHONY_NETWORK_COUNTRY_ISO", "getTELEPHONY_NETWORK_COUNTRY_ISO", "TELEPHONY_NETWORK_NAME", "getTELEPHONY_NETWORK_NAME", "TELEPHONY_NETWORK_TYPE", "getTELEPHONY_NETWORK_TYPE", "TELEPHONY_PHONE_COUNT", "getTELEPHONY_PHONE_COUNT", "TELEPHONY_PHONE_TYPE", "getTELEPHONY_PHONE_TYPE", "TELEPHONY_SIM_STATE", "getTELEPHONY_SIM_STATE", "TELEPHONY_SUBSCRIBER_ID", "getTELEPHONY_SUBSCRIBER_ID", "allIDs", "", "datumId", "T", "name", "DeviceIDs", "LogIDs", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDataIdentifiers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataIdentifiers.kt\ncom/inmobile/sse/datacollection/providers/DataIdentifiers\n*L\n1#1,120:1\n109#1,3:121\n109#1,3:124\n109#1,3:127\n109#1,3:130\n109#1,3:133\n109#1,3:136\n109#1,3:139\n109#1,3:142\n109#1,3:145\n109#1,3:148\n109#1,3:151\n109#1,3:154\n109#1,3:157\n109#1,3:160\n109#1,3:163\n109#1,3:166\n109#1,3:169\n109#1,3:172\n109#1,3:175\n109#1,3:178\n109#1,3:181\n109#1,3:184\n109#1,3:187\n109#1,3:190\n109#1,3:193\n109#1,3:196\n109#1,3:199\n109#1,3:202\n109#1,3:205\n109#1,3:208\n109#1,3:211\n109#1,3:214\n109#1,3:217\n109#1,3:220\n109#1,3:223\n*S KotlinDebug\n*F\n+ 1 DataIdentifiers.kt\ncom/inmobile/sse/datacollection/providers/DataIdentifiers\n*L\n16#1:121,3\n17#1:124,3\n19#1:127,3\n23#1:130,3\n25#1:133,3\n26#1:136,3\n27#1:139,3\n28#1:142,3\n31#1:145,3\n34#1:148,3\n36#1:151,3\n38#1:154,3\n39#1:157,3\n40#1:160,3\n41#1:163,3\n42#1:166,3\n45#1:169,3\n48#1:172,3\n49#1:175,3\n50#1:178,3\n51#1:181,3\n52#1:184,3\n53#1:187,3\n54#1:190,3\n55#1:193,3\n56#1:196,3\n57#1:199,3\n61#1:202,3\n62#1:205,3\n63#1:208,3\n64#1:211,3\n65#1:214,3\n66#1:217,3\n67#1:220,3\n68#1:223,3\n*E\n"})
public final class C0291 {

    /* JADX INFO: renamed from: ы044B044Bыыы044B, reason: contains not printable characters */
    public static int f2664044B044B044B = 1;

    /* JADX INFO: renamed from: ы044Bыыыы044B, reason: contains not printable characters */
    public static int f2665044B044B = 96;

    /* JADX INFO: renamed from: ыы044Bыыы044B, reason: contains not printable characters */
    public static int f2666044B044B = 0;

    /* JADX INFO: renamed from: ыыы044Bыы044B, reason: contains not printable characters */
    public static int f2667044B044B = 2;

    /* JADX INFO: renamed from: ѓ045304530453ѓ04530453, reason: contains not printable characters */
    private static final C0347<C0332> f266804530453045304530453;

    /* JADX INFO: renamed from: ѓ04530453ѓ045304530453, reason: contains not printable characters */
    private static final C0347<Location> f266904530453045304530453;

    /* JADX INFO: renamed from: ѓ0453ѓ0453045304530453, reason: contains not printable characters */
    private static final C0347<Location> f267004530453045304530453;

    /* JADX INFO: renamed from: ѓ0453ѓѓ045304530453, reason: contains not printable characters */
    private static final C0347<List<DisplayInfo>> f26720453045304530453;

    /* JADX INFO: renamed from: ѓѓ04530453045304530453, reason: contains not printable characters */
    private static final C0347<Location> f267304530453045304530453;

    /* JADX INFO: renamed from: ѓѓ0453ѓ045304530453, reason: contains not printable characters */
    private static final C0347<Boolean> f26750453045304530453;

    /* JADX INFO: renamed from: ѓѓѓ0453045304530453, reason: contains not printable characters */
    private static final C0347<Location> f26760453045304530453;

    /* JADX INFO: renamed from: ѓѓѓѓ045304530453, reason: contains not printable characters */
    private static final C0347<AccelerometerData> f2677045304530453;

    /* JADX INFO: renamed from: ѣ0463046304630463ѣѣ, reason: contains not printable characters */
    private static final C0347<String> f26780463046304630463;

    /* JADX INFO: renamed from: ѣ046304630463ѣ0463ѣ, reason: contains not printable characters */
    private static final C0347<Boolean> f26790463046304630463;

    /* JADX INFO: renamed from: ѣ046304630463ѣѣѣ, reason: contains not printable characters */
    private static final C0347<String> f2680046304630463;

    /* JADX INFO: renamed from: ѣ04630463ѣ04630463ѣ, reason: contains not printable characters */
    private static final C0347<Boolean> f26810463046304630463;

    /* JADX INFO: renamed from: ѣ04630463ѣ0463ѣѣ, reason: contains not printable characters */
    private static final C0347<String> f2682046304630463;

    /* JADX INFO: renamed from: ѣ04630463ѣѣ0463ѣ, reason: contains not printable characters */
    private static final C0347<String> f2683046304630463;

    /* JADX INFO: renamed from: ѣ04630463ѣѣѣѣ, reason: contains not printable characters */
    private static final C0347<List<String>> f268404630463;

    /* JADX INFO: renamed from: ѣ0463ѣ04630463ѣѣ, reason: contains not printable characters */
    private static final C0347<String> f2685046304630463;

    /* JADX INFO: renamed from: ѣ0463ѣ0463ѣ0463ѣ, reason: contains not printable characters */
    private static final C0347<Boolean> f2686046304630463;

    /* JADX INFO: renamed from: ѣ0463ѣ0463ѣѣѣ, reason: contains not printable characters */
    private static final C0347<Integer> f268704630463;

    /* JADX INFO: renamed from: ѣ0463ѣѣ04630463ѣ, reason: contains not printable characters */
    private static final C0347<Boolean> f2688046304630463;

    /* JADX INFO: renamed from: ѣ0463ѣѣ0463ѣѣ, reason: contains not printable characters */
    private static final C0347<Integer> f268904630463;

    /* JADX INFO: renamed from: ѣ0463ѣѣѣ0463ѣ, reason: contains not printable characters */
    private static final C0347<String> f269004630463;

    /* JADX INFO: renamed from: ѣ0463ѣѣѣѣѣ, reason: contains not printable characters */
    private static final C0347<MalwareLog> f26910463;

    /* JADX INFO: renamed from: ѣѣ046304630463ѣѣ, reason: contains not printable characters */
    private static final C0347<String> f2692046304630463;

    /* JADX INFO: renamed from: ѣѣ04630463ѣ0463ѣ, reason: contains not printable characters */
    private static final C0347<Boolean> f2693046304630463;

    /* JADX INFO: renamed from: ѣѣ04630463ѣѣѣ, reason: contains not printable characters */
    private static final C0347<String> f269404630463;

    /* JADX INFO: renamed from: ѣѣ0463ѣ04630463ѣ, reason: contains not printable characters */
    private static final C0347<Boolean> f2695046304630463;

    /* JADX INFO: renamed from: ѣѣ0463ѣ0463ѣѣ, reason: contains not printable characters */
    private static final C0347<Integer> f269604630463;

    /* JADX INFO: renamed from: ѣѣ0463ѣѣ0463ѣ, reason: contains not printable characters */
    private static final C0347<String> f269704630463;

    /* JADX INFO: renamed from: ѣѣ0463ѣѣѣѣ, reason: contains not printable characters */
    private static final C0347<String> f26980463;

    /* JADX INFO: renamed from: ѣѣѣ04630463ѣѣ, reason: contains not printable characters */
    private static final C0347<String> f269904630463;

    /* JADX INFO: renamed from: ѣѣѣ0463ѣ0463ѣ, reason: contains not printable characters */
    private static final C0347<Integer> f270004630463;

    /* JADX INFO: renamed from: ѣѣѣ0463ѣѣѣ, reason: contains not printable characters */
    private static final C0347<Integer> f27010463;

    /* JADX INFO: renamed from: ѣѣѣѣ04630463ѣ, reason: contains not printable characters */
    private static final C0347<Boolean> f270204630463;

    /* JADX INFO: renamed from: ѣѣѣѣ0463ѣѣ, reason: contains not printable characters */
    private static final C0347<String> f27030463;

    /* JADX INFO: renamed from: ѣѣѣѣѣ0463ѣ, reason: contains not printable characters */
    private static final C0347<String> f27040463;

    /* JADX INFO: renamed from: ѓ0453ѓ0453ѓ04530453, reason: contains not printable characters */
    public static final C0291 f26710453045304530453 = new C0291();

    /* JADX INFO: renamed from: ѓѓ04530453ѓ04530453, reason: contains not printable characters */
    private static final List<C0347<?>> f26740453045304530453 = new ArrayList();

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ΰΰΰΰΰΰν$ΰΰνΰΰΰν, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b/\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0007R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0007R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0007R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0007R\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0007R\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0007R\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0007R\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0007R\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0007R\u0017\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0007R\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0007R\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u0007R\u0017\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u0007R\u0017\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u0007R\u0017\u00102\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u0007¨\u00064"}, d2 = {"Lcom/inmobile/sse/datacollection/providers/DataIdentifiers$LogIDs;", "", "()V", "ACCELEROMETER_LOGS", "Lcom/inmobile/sse/datacollection/providers/DataIdentifier;", "Lkotlinx/serialization/json/JsonArray;", "getACCELEROMETER_LOGS", "()Lcom/inmobile/sse/datacollection/providers/DataIdentifier;", "APP_ACTIVITY_HISTORY_LOGS", "getAPP_ACTIVITY_HISTORY_LOGS", "AUGMENTED_DEVICE_INFO_LOGS", "getAUGMENTED_DEVICE_INFO_LOGS", "BATTERY_INFO_LOGS", "getBATTERY_INFO_LOGS", "BLUETOOTH_INFO_LOGS", "getBLUETOOTH_INFO_LOGS", "CAMERA_INFO_LOGS", "getCAMERA_INFO_LOGS", "DEVICE_ACCESS_LOGS", "getDEVICE_ACCESS_LOGS", "DEVICE_INFO_LOGS", "getDEVICE_INFO_LOGS", "GPS_LOCATION_LOGS", "getGPS_LOCATION_LOGS", "GRANTED_PERMISSIONS_LOGS", "getGRANTED_PERMISSIONS_LOGS", "MALWARE_INFO_LOG", "getMALWARE_INFO_LOG", "NET_DATA_USAGE_LOGS", "getNET_DATA_USAGE_LOGS", "POLLING_GPS_LOCATION_LOGS", "getPOLLING_GPS_LOCATION_LOGS", "POWER_MANAGER_LOGS", "getPOWER_MANAGER_LOGS", "ROOT_CHECK_LOGS", "getROOT_CHECK_LOGS", "ROOT_DEEP_CHECK_LOGS", "getROOT_DEEP_CHECK_LOGS", "SCREEN_LOGS", "getSCREEN_LOGS", "SPOOF_HISTORY_LOGS", "getSPOOF_HISTORY_LOGS", "SYSTEM_SETTINGS_LOGS", "getSYSTEM_SETTINGS_LOGS", "TELEPHONY_INFO_LOGS", "getTELEPHONY_INFO_LOGS", "WHITEBOX_POLICY_LOGS", "getWHITEBOX_POLICY_LOGS", "WIFI_CONNECTION_LOGS", "getWIFI_CONNECTION_LOGS", "WIFI_NEIGHBOR_LOGS", "getWIFI_NEIGHBOR_LOGS", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDataIdentifiers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataIdentifiers.kt\ncom/inmobile/sse/datacollection/providers/DataIdentifiers$LogIDs\n+ 2 DataIdentifiers.kt\ncom/inmobile/sse/datacollection/providers/DataIdentifiers\n*L\n1#1,120:1\n109#2,3:121\n109#2,3:124\n109#2,3:127\n109#2,3:130\n109#2,3:133\n109#2,3:136\n109#2,3:139\n109#2,3:142\n109#2,3:145\n109#2,3:148\n109#2,3:151\n109#2,3:154\n109#2,3:157\n109#2,3:160\n109#2,3:163\n109#2,3:166\n109#2,3:169\n109#2,3:172\n109#2,3:175\n109#2,3:178\n109#2,3:181\n109#2,3:184\n109#2,3:187\n*S KotlinDebug\n*F\n+ 1 DataIdentifiers.kt\ncom/inmobile/sse/datacollection/providers/DataIdentifiers$LogIDs\n*L\n71#1:121,3\n72#1:124,3\n73#1:127,3\n74#1:130,3\n75#1:133,3\n76#1:136,3\n77#1:139,3\n78#1:142,3\n79#1:145,3\n80#1:148,3\n81#1:151,3\n82#1:154,3\n83#1:157,3\n84#1:160,3\n85#1:163,3\n86#1:166,3\n87#1:169,3\n88#1:172,3\n89#1:175,3\n90#1:178,3\n91#1:181,3\n92#1:184,3\n93#1:187,3\n*E\n"})
    public static final class C0292 {

        /* JADX INFO: renamed from: ы044Bы044Bы044B044B, reason: contains not printable characters */
        public static int f2705044B044B044B044B = 1;

        /* JADX INFO: renamed from: ы044Bыыы044B044B, reason: contains not printable characters */
        public static int f2706044B044B044B = 0;

        /* JADX INFO: renamed from: ыы044B044Bы044B044B, reason: contains not printable characters */
        public static int f2707044B044B044B044B = 2;

        /* JADX INFO: renamed from: ыыыыы044B044B, reason: contains not printable characters */
        public static int f2708044B044B = 68;

        /* JADX INFO: renamed from: ѣ0463046304630463ѣ0463, reason: contains not printable characters */
        private static final C0347<JsonArray> f270904630463046304630463;

        /* JADX INFO: renamed from: ѣ046304630463ѣ04630463, reason: contains not printable characters */
        private static final C0347<JsonArray> f271004630463046304630463;

        /* JADX INFO: renamed from: ѣ046304630463ѣѣ0463, reason: contains not printable characters */
        private static final C0347<JsonArray> f27110463046304630463;

        /* JADX INFO: renamed from: ѣ04630463ѣ046304630463, reason: contains not printable characters */
        private static final C0347<JsonArray> f271204630463046304630463;

        /* JADX INFO: renamed from: ѣ04630463ѣ0463ѣ0463, reason: contains not printable characters */
        private static final C0347<JsonArray> f27130463046304630463;

        /* JADX INFO: renamed from: ѣ04630463ѣѣ04630463, reason: contains not printable characters */
        private static final C0347<JsonArray> f27140463046304630463;

        /* JADX INFO: renamed from: ѣ0463ѣ04630463ѣ0463, reason: contains not printable characters */
        private static final C0347<JsonArray> f27150463046304630463;

        /* JADX INFO: renamed from: ѣ0463ѣ0463ѣ04630463, reason: contains not printable characters */
        private static final C0347<JsonArray> f27160463046304630463;

        /* JADX INFO: renamed from: ѣ0463ѣ0463ѣѣ0463, reason: contains not printable characters */
        private static final C0347<JsonArray> f2717046304630463;

        /* JADX INFO: renamed from: ѣ0463ѣѣ046304630463, reason: contains not printable characters */
        private static final C0347<JsonArray> f27180463046304630463;

        /* JADX INFO: renamed from: ѣ0463ѣѣ0463ѣ0463, reason: contains not printable characters */
        private static final C0347<JsonArray> f2719046304630463;

        /* JADX INFO: renamed from: ѣ0463ѣѣѣ04630463, reason: contains not printable characters */
        private static final C0347<JsonArray> f2720046304630463;

        /* JADX INFO: renamed from: ѣѣ046304630463ѣ0463, reason: contains not printable characters */
        private static final C0347<JsonArray> f27210463046304630463;

        /* JADX INFO: renamed from: ѣѣ04630463ѣ04630463, reason: contains not printable characters */
        private static final C0347<JsonArray> f27220463046304630463;

        /* JADX INFO: renamed from: ѣѣ04630463ѣѣ0463, reason: contains not printable characters */
        private static final C0347<JsonArray> f2723046304630463;

        /* JADX INFO: renamed from: ѣѣ0463ѣ046304630463, reason: contains not printable characters */
        private static final C0347<JsonArray> f27240463046304630463;

        /* JADX INFO: renamed from: ѣѣ0463ѣ0463ѣ0463, reason: contains not printable characters */
        private static final C0347<JsonArray> f2725046304630463;

        /* JADX INFO: renamed from: ѣѣ0463ѣѣ04630463, reason: contains not printable characters */
        private static final C0347<JsonArray> f2726046304630463;

        /* JADX INFO: renamed from: ѣѣѣ04630463ѣ0463, reason: contains not printable characters */
        private static final C0347<JsonArray> f2727046304630463;

        /* JADX INFO: renamed from: ѣѣѣ0463ѣ04630463, reason: contains not printable characters */
        private static final C0347<JsonArray> f2728046304630463;

        /* JADX INFO: renamed from: ѣѣѣ0463ѣѣ0463, reason: contains not printable characters */
        public static final C0292 f272904630463 = new C0292();

        /* JADX INFO: renamed from: ѣѣѣѣ046304630463, reason: contains not printable characters */
        private static final C0347<JsonArray> f2730046304630463;

        /* JADX INFO: renamed from: ѣѣѣѣ0463ѣ0463, reason: contains not printable characters */
        private static final C0347<JsonArray> f273104630463;

        /* JADX INFO: renamed from: ѣѣѣѣѣ04630463, reason: contains not printable characters */
        private static final C0347<JsonArray> f273204630463;

        static {
            C0291 c0291 = C0291.f26710453045304530453;
            C0347<JsonArray> c0347 = new C0347<>(MMEConstants.ACCEL_LOG, Reflection.typeOf(JsonArray.class));
            C0291.m92220454045404540454().add(c0347);
            f2717046304630463 = c0347;
            C0347<JsonArray> c0348 = new C0347<>("app_activity_history_logs", Reflection.typeOf(JsonArray.class));
            C0291.m92220454045404540454().add(c0348);
            f2723046304630463 = c0348;
            C0347<JsonArray> c0349 = new C0347<>("augmented_device_info_logs", Reflection.typeOf(JsonArray.class));
            C0291.m92220454045404540454().add(c0349);
            f27110463046304630463 = c0349;
            C0347<JsonArray> c03410 = new C0347<>(MMEConstants.BATTERY_LOG, Reflection.typeOf(JsonArray.class));
            C0291.m92220454045404540454().add(c03410);
            f273104630463 = c03410;
            C0347<JsonArray> c03411 = new C0347<>(MMEConstants.BLUETOOTH_LOG, Reflection.typeOf(JsonArray.class));
            C0291.m92220454045404540454().add(c03411);
            f2719046304630463 = c03411;
            C0347<JsonArray> c03412 = new C0347<>(MMEConstants.CAMERA_INFO_LOG, Reflection.typeOf(JsonArray.class));
            C0291.m92220454045404540454().add(c03412);
            f2725046304630463 = c03412;
            C0347<JsonArray> c03413 = new C0347<>("device_access_logs", Reflection.typeOf(JsonArray.class));
            C0291.m92220454045404540454().add(c03413);
            f27130463046304630463 = c03413;
            C0347<JsonArray> c03414 = new C0347<>(MMEConstants.DEVICE_INFO_LOG, Reflection.typeOf(JsonArray.class));
            C0291.m92220454045404540454().add(c03414);
            f2727046304630463 = c03414;
            C0347<JsonArray> c03415 = new C0347<>("gps_location_logs", Reflection.typeOf(JsonArray.class));
            C0291.m92220454045404540454().add(c03415);
            f27150463046304630463 = c03415;
            C0347<JsonArray> c03416 = new C0347<>("polling_gps_location_logs", Reflection.typeOf(JsonArray.class));
            List listM92220454045404540454 = C0291.m92220454045404540454();
            int i = f2708044B044B;
            if ((i * (f2705044B044B044B044B + i)) % f2707044B044B044B044B != 0) {
                f2708044B044B = 56;
                f2706044B044B044B = m9257044B044B044B();
            }
            listM92220454045404540454.add(c03416);
            f27210463046304630463 = c03416;
            C0347<JsonArray> c03417 = new C0347<>(MMEConstants.GRANTED_PERMISSIONS_LOG, Reflection.typeOf(JsonArray.class));
            C0291.m92220454045404540454().add(c03417);
            f270904630463046304630463 = c03417;
            C0347<JsonArray> c03418 = new C0347<>(MMEConstants.MALWARE_INFO_LOG, Reflection.typeOf(JsonArray.class));
            C0291.m92220454045404540454().add(c03418);
            f273204630463 = c03418;
            C0347<JsonArray> c03419 = new C0347<>(MMEConstants.NET_DATA_USAGE_LOG, Reflection.typeOf(JsonArray.class));
            C0291.m92220454045404540454().add(c03419);
            f2720046304630463 = c03419;
            C0347<JsonArray> c03420 = new C0347<>(MMEConstants.POWER_MANAGER_LOG, Reflection.typeOf(JsonArray.class));
            C0291.m92220454045404540454().add(c03420);
            f2726046304630463 = c03420;
            KType kTypeTypeOf = Reflection.typeOf(JsonArray.class);
            int i2 = f2708044B044B;
            if ((i2 * (f2705044B044B044B044B + i2)) % f2707044B044B044B044B != 0) {
                f2708044B044B = m9257044B044B044B();
                f2706044B044B044B = m9257044B044B044B();
            }
            C0347<JsonArray> c03421 = new C0347<>(MMEConstants.ROOT_INFO_LOG, kTypeTypeOf);
            C0291.m92220454045404540454().add(c03421);
            f27140463046304630463 = c03421;
            C0347<JsonArray> c03422 = new C0347<>(MMEConstants.ROOT_DEEP_INFO_LOG, Reflection.typeOf(JsonArray.class));
            int i3 = f2708044B044B;
            if ((i3 * (f2705044B044B044B044B + i3)) % m9255044B044B044B044B() != 0) {
                f2708044B044B = m9257044B044B044B();
                f2706044B044B044B = m9257044B044B044B();
            }
            C0291.m92220454045404540454().add(c03422);
            f2728046304630463 = c03422;
            C0347<JsonArray> c03423 = new C0347<>(MMEConstants.SCREEN_INFO_LOG, Reflection.typeOf(JsonArray.class));
            C0291.m92220454045404540454().add(c03423);
            f27160463046304630463 = c03423;
            C0347<JsonArray> c03424 = new C0347<>("spoof_history_logs", Reflection.typeOf(JsonArray.class));
            C0291.m92220454045404540454().add(c03424);
            int i4 = f2708044B044B;
            if (((f2705044B044B044B044B + i4) * i4) % f2707044B044B044B044B != f2706044B044B044B) {
                f2708044B044B = m9257044B044B044B();
                f2706044B044B044B = 10;
            }
            f27220463046304630463 = c03424;
            C0347<JsonArray> c03425 = new C0347<>(MMEConstants.SYSTEM_SETTINGS_LOG, Reflection.typeOf(JsonArray.class));
            C0291.m92220454045404540454().add(c03425);
            f271004630463046304630463 = c03425;
            C0347<JsonArray> c03426 = new C0347<>(MMEConstants.TELEPHONY_LOG, Reflection.typeOf(JsonArray.class));
            C0291.m92220454045404540454().add(c03426);
            int i5 = f2708044B044B;
            if ((i5 * (f2705044B044B044B044B + i5)) % f2707044B044B044B044B != 0) {
                f2708044B044B = 48;
                f2706044B044B044B = 3;
            }
            f2730046304630463 = c03426;
            C0347<JsonArray> c03427 = new C0347<>("whitebox_policy_logs", Reflection.typeOf(JsonArray.class));
            C0291.m92220454045404540454().add(c03427);
            f27180463046304630463 = c03427;
            C0347<JsonArray> c03428 = new C0347<>("wifi_connection_logs", Reflection.typeOf(JsonArray.class));
            C0291.m92220454045404540454().add(c03428);
            f27240463046304630463 = c03428;
            C0347<JsonArray> c03429 = new C0347<>("wifi_neighbor_logs", Reflection.typeOf(JsonArray.class));
            C0291.m92220454045404540454().add(c03429);
            f271204630463046304630463 = c03429;
        }

        private C0292() {
        }

        /* JADX INFO: renamed from: ы044B044B044Bы044B044B, reason: contains not printable characters */
        public static int m9254044B044B044B044B044B() {
            return 0;
        }

        /* JADX INFO: renamed from: ы044B044Bыы044B044B, reason: contains not printable characters */
        public static int m9255044B044B044B044B() {
            return 2;
        }

        /* JADX INFO: renamed from: ыы044Bыы044B044B, reason: contains not printable characters */
        public static int m9256044B044B044B() {
            return 1;
        }

        /* JADX INFO: renamed from: ыыы044Bы044B044B, reason: contains not printable characters */
        public static int m9257044B044B044B() {
            return 31;
        }

        /* JADX INFO: renamed from: є0454045404540454є0454, reason: contains not printable characters */
        public final C0347<JsonArray> m925804540454045404540454() {
            C0347<JsonArray> c0347 = f273204630463;
            int i = f2708044B044B;
            if ((i * (f2705044B044B044B044B + i)) % f2707044B044B044B044B != 0) {
                f2708044B044B = 37;
                f2706044B044B044B = m9257044B044B044B();
                int i2 = f2708044B044B;
                if ((i2 * (m9256044B044B044B() + i2)) % m9255044B044B044B044B() != 0) {
                    f2708044B044B = m9257044B044B044B();
                    f2706044B044B044B = m9257044B044B044B();
                }
            }
            return c0347;
        }

        /* JADX INFO: renamed from: є045404540454є04540454, reason: contains not printable characters */
        public final C0347<JsonArray> m925904540454045404540454() {
            C0347<JsonArray> c0347 = f271004630463046304630463;
            int i = f2708044B044B;
            int i2 = f2705044B044B044B044B;
            int i3 = f2707044B044B044B044B;
            int i4 = ((i + i2) * i) % i3;
            int i5 = f2706044B044B044B;
            if ((i * (i2 + i)) % i3 != 0) {
                f2708044B044B = m9257044B044B044B();
                f2706044B044B044B = m9257044B044B044B();
            }
            if (i4 != i5) {
                f2708044B044B = m9257044B044B044B();
                f2706044B044B044B = 26;
            }
            return c0347;
        }

        /* JADX INFO: renamed from: є04540454єє04540454, reason: contains not printable characters */
        public final C0347<JsonArray> m92600454045404540454() {
            C0347<JsonArray> c0347 = f27140463046304630463;
            int i = f2708044B044B;
            if ((i * (f2705044B044B044B044B + i)) % f2707044B044B044B044B != 0) {
                f2708044B044B = m9257044B044B044B();
                f2706044B044B044B = 57;
            }
            return c0347;
        }

        /* JADX INFO: renamed from: є0454є0454є04540454, reason: contains not printable characters */
        public final C0347<JsonArray> m92610454045404540454() {
            int i = f2708044B044B;
            if (((f2705044B044B044B044B + i) * i) % m9255044B044B044B044B() != f2706044B044B044B) {
                f2708044B044B = m9257044B044B044B();
                f2706044B044B044B = m9257044B044B044B();
            }
            C0347<JsonArray> c0347 = f27160463046304630463;
            int i2 = f2708044B044B;
            if ((i2 * (f2705044B044B044B044B + i2)) % m9255044B044B044B044B() != 0) {
                f2708044B044B = m9257044B044B044B();
                f2706044B044B044B = m9257044B044B044B();
            }
            return c0347;
        }

        /* JADX INFO: renamed from: є0454є0454єє0454, reason: contains not printable characters */
        public final C0347<JsonArray> m9262045404540454() {
            if (((f2708044B044B + m9256044B044B044B()) * f2708044B044B) % m9255044B044B044B044B() != f2706044B044B044B) {
                f2708044B044B = m9257044B044B044B();
                f2706044B044B044B = m9257044B044B044B();
            }
            return f2717046304630463;
        }

        /* JADX INFO: renamed from: є0454єє0454є0454, reason: contains not printable characters */
        public final C0347<JsonArray> m9263045404540454() {
            C0347<JsonArray> c0347 = f2719046304630463;
            int i = f2708044B044B;
            if (((f2705044B044B044B044B + i) * i) % f2707044B044B044B044B != m9254044B044B044B044B044B()) {
                f2708044B044B = m9257044B044B044B();
                f2706044B044B044B = m9257044B044B044B();
            }
            int i2 = f2708044B044B;
            if (((f2705044B044B044B044B + i2) * i2) % f2707044B044B044B044B != f2706044B044B044B) {
                f2708044B044B = m9257044B044B044B();
                f2706044B044B044B = m9257044B044B044B();
            }
            return c0347;
        }

        /* JADX INFO: renamed from: єє045404540454є0454, reason: contains not printable characters */
        public final C0347<JsonArray> m92640454045404540454() {
            C0347<JsonArray> c0347 = f270904630463046304630463;
            int i = f2708044B044B;
            if ((i * (f2705044B044B044B044B + i)) % f2707044B044B044B044B != 0) {
                f2708044B044B = m9257044B044B044B();
                f2706044B044B044B = 27;
            }
            return c0347;
        }

        /* JADX INFO: renamed from: єє0454є0454є0454, reason: contains not printable characters */
        public final C0347<JsonArray> m9265045404540454() {
            int i = f2708044B044B;
            int i2 = f2705044B044B044B044B;
            int i3 = (i + i2) * i;
            int i4 = i * (i2 + i);
            int i5 = f2707044B044B044B044B;
            if (i4 % i5 != 0) {
                f2708044B044B = 53;
                f2706044B044B044B = 77;
            }
            if (i3 % i5 != 0) {
                f2708044B044B = m9257044B044B044B();
                f2706044B044B044B = m9257044B044B044B();
            }
            return f2725046304630463;
        }

        /* JADX INFO: renamed from: єє0454єє04540454, reason: contains not printable characters */
        public final C0347<JsonArray> m9266045404540454() {
            int i = f2708044B044B;
            if (((f2705044B044B044B044B + i) * i) % f2707044B044B044B044B != f2706044B044B044B) {
                f2708044B044B = 57;
                f2706044B044B044B = 8;
            }
            return f2726046304630463;
        }

        /* JADX INFO: renamed from: єєє04540454є0454, reason: contains not printable characters */
        public final C0347<JsonArray> m9267045404540454() {
            C0347<JsonArray> c0347 = f2727046304630463;
            int i = f2708044B044B;
            if ((i * (f2705044B044B044B044B + i)) % f2707044B044B044B044B != 0) {
                f2708044B044B = m9257044B044B044B();
                f2706044B044B044B = 6;
            }
            return c0347;
        }

        /* JADX INFO: renamed from: єєє0454є04540454, reason: contains not printable characters */
        public final C0347<JsonArray> m9268045404540454() {
            C0347<JsonArray> c0347 = f2728046304630463;
            int i = f2708044B044B;
            int i2 = f2705044B044B044B044B;
            if (((m9256044B044B044B() + i) * i) % f2707044B044B044B044B != 0) {
                f2708044B044B = m9257044B044B044B();
                f2706044B044B044B = m9257044B044B044B();
            }
            if (((i + i2) * f2708044B044B) % f2707044B044B044B044B != f2706044B044B044B) {
                f2708044B044B = m9257044B044B044B();
                f2706044B044B044B = m9257044B044B044B();
            }
            return c0347;
        }

        /* JADX INFO: renamed from: єєєє045404540454, reason: contains not printable characters */
        public final C0347<JsonArray> m9269045404540454() {
            C0347<JsonArray> c0347 = f2730046304630463;
            int i = f2708044B044B;
            if ((i * (m9256044B044B044B() + i)) % f2707044B044B044B044B != 0) {
                f2708044B044B = m9257044B044B044B();
                f2706044B044B044B = m9257044B044B044B();
            }
            return c0347;
        }

        /* JADX INFO: renamed from: єєєє0454є0454, reason: contains not printable characters */
        public final C0347<JsonArray> m927004540454() {
            C0347<JsonArray> c0347 = f273104630463;
            int i = f2708044B044B;
            if (((f2705044B044B044B044B + i) * i) % f2707044B044B044B044B != f2706044B044B044B) {
                f2708044B044B = 99;
                f2706044B044B044B = m9257044B044B044B();
            }
            return c0347;
        }

        /* JADX INFO: renamed from: єєєєє04540454, reason: contains not printable characters */
        public final C0347<JsonArray> m927104540454() {
            return f2720046304630463;
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ΰΰΰΰΰΰν$ΰνΰΰΰΰν, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0019\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0019\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0019\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0019\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0019\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/inmobile/sse/datacollection/providers/DataIdentifiers$DeviceIDs;", "", "()V", "ADVERTISING", "Lcom/inmobile/sse/datacollection/providers/DataIdentifier;", "", "getADVERTISING", "()Lcom/inmobile/sse/datacollection/providers/DataIdentifier;", "AFA_TOKEN", "getAFA_TOKEN", "ANDROID_ID", "getANDROID_ID", "ANOMALY", "getANOMALY", "DRM", "getDRM", "GSF", "getGSF", "RESILIENT", "getRESILIENT", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDataIdentifiers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataIdentifiers.kt\ncom/inmobile/sse/datacollection/providers/DataIdentifiers$DeviceIDs\n+ 2 DataIdentifiers.kt\ncom/inmobile/sse/datacollection/providers/DataIdentifiers\n*L\n1#1,120:1\n109#2,3:121\n109#2,3:124\n109#2,3:127\n109#2,3:130\n109#2,3:133\n109#2,3:136\n109#2,3:139\n*S KotlinDebug\n*F\n+ 1 DataIdentifiers.kt\ncom/inmobile/sse/datacollection/providers/DataIdentifiers$DeviceIDs\n*L\n97#1:121,3\n98#1:124,3\n99#1:127,3\n100#1:130,3\n101#1:133,3\n102#1:136,3\n103#1:139,3\n*E\n"})
    public static final class C0293 {

        /* JADX INFO: renamed from: ы044Bы044B044Bы044B, reason: contains not printable characters */
        public static int f2733044B044B044B044B = 1;

        /* JADX INFO: renamed from: ы044Bыы044Bы044B, reason: contains not printable characters */
        public static int f2734044B044B044B = 13;

        /* JADX INFO: renamed from: ыы044Bы044Bы044B, reason: contains not printable characters */
        public static int f2735044B044B044B = 0;

        /* JADX INFO: renamed from: ыыы044B044Bы044B, reason: contains not printable characters */
        public static int f2736044B044B044B = 2;

        /* JADX INFO: renamed from: ѣ04630463046304630463ѣ, reason: contains not printable characters */
        private static final C0347<String> f273704630463046304630463;

        /* JADX INFO: renamed from: ѣ04630463ѣѣѣ0463, reason: contains not printable characters */
        private static final C0347<String> f2738046304630463;

        /* JADX INFO: renamed from: ѣ0463ѣ046304630463ѣ, reason: contains not printable characters */
        private static final C0347<String> f27390463046304630463;

        /* JADX INFO: renamed from: ѣ0463ѣѣѣѣ0463, reason: contains not printable characters */
        private static final C0347<String> f274004630463;

        /* JADX INFO: renamed from: ѣѣ0463046304630463ѣ, reason: contains not printable characters */
        private static final C0347<String> f27410463046304630463;

        /* JADX INFO: renamed from: ѣѣ0463ѣѣѣ0463, reason: contains not printable characters */
        private static final C0347<String> f274204630463;

        /* JADX INFO: renamed from: ѣѣѣ046304630463ѣ, reason: contains not printable characters */
        public static final C0293 f2743046304630463 = new C0293();

        /* JADX INFO: renamed from: ѣѣѣѣѣѣ0463, reason: contains not printable characters */
        private static final C0347<String> f27440463;

        static {
            C0291 c0291 = C0291.f26710453045304530453;
            C0347<String> c0347 = new C0347<>("id_afa_token", Reflection.nullableTypeOf(String.class));
            C0291.m92220454045404540454().add(c0347);
            f27390463046304630463 = c0347;
            C0347<String> c0348 = new C0347<>("id_advertising", Reflection.nullableTypeOf(String.class));
            C0291.m92220454045404540454().add(c0348);
            f27410463046304630463 = c0348;
            C0347<String> c0349 = new C0347<>("id_android_id", Reflection.nullableTypeOf(String.class));
            C0291.m92220454045404540454().add(c0349);
            f273704630463046304630463 = c0349;
            C0347<String> c03410 = new C0347<>("id_anomaly", Reflection.typeOf(String.class));
            C0291.m92220454045404540454().add(c03410);
            f27440463 = c03410;
            C0347<String> c03411 = new C0347<>("id_drm", Reflection.nullableTypeOf(String.class));
            if (((m9274044B044B044B044B() + f2733044B044B044B044B) * m9274044B044B044B044B()) % f2736044B044B044B != f2735044B044B044B) {
                f2734044B044B044B = 60;
                f2735044B044B044B = 70;
            }
            C0291.m92220454045404540454().add(c03411);
            f274004630463 = c03411;
            C0347<String> c03412 = new C0347<>("id_gsf", Reflection.nullableTypeOf(String.class));
            C0291.m92220454045404540454().add(c03412);
            f274204630463 = c03412;
            int i = f2734044B044B044B;
            if ((i * (f2733044B044B044B044B + i)) % f2736044B044B044B != 0) {
                f2734044B044B044B = m9274044B044B044B044B();
                f2735044B044B044B = 85;
            }
            C0347<String> c03413 = new C0347<>("id_resilient", Reflection.typeOf(String.class));
            C0291.m92220454045404540454().add(c03413);
            f2738046304630463 = c03413;
        }

        private C0293() {
        }

        /* JADX INFO: renamed from: ы044B044B044B044Bы044B, reason: contains not printable characters */
        public static int m9272044B044B044B044B044B() {
            return 2;
        }

        /* JADX INFO: renamed from: ы044B044Bы044Bы044B, reason: contains not printable characters */
        public static int m9273044B044B044B044B() {
            return 1;
        }

        /* JADX INFO: renamed from: ыы044B044B044Bы044B, reason: contains not printable characters */
        public static int m9274044B044B044B044B() {
            return 65;
        }

        /* JADX INFO: renamed from: є04540454045404540454є, reason: contains not printable characters */
        public final C0347<String> m927504540454045404540454() {
            int iM9273044B044B044B044B = (f2734044B044B044B + m9273044B044B044B044B()) * f2734044B044B044B;
            int i = f2736044B044B044B;
            if (iM9273044B044B044B044B % i != f2735044B044B044B) {
                f2734044B044B044B = 45;
                if ((45 * (f2733044B044B044B044B + 45)) % i != 0) {
                    f2734044B044B044B = 42;
                    f2735044B044B044B = m9274044B044B044B044B();
                }
                f2735044B044B044B = 66;
            }
            return f27390463046304630463;
        }

        /* JADX INFO: renamed from: є04540454єєє0454, reason: contains not printable characters */
        public final C0347<String> m9276045404540454() {
            C0347<String> c0347 = f274204630463;
            if (((f2734044B044B044B + m9273044B044B044B044B()) * f2734044B044B044B) % f2736044B044B044B != f2735044B044B044B) {
                f2734044B044B044B = m9274044B044B044B044B();
                int iM9274044B044B044B044B = m9274044B044B044B044B();
                int i = f2734044B044B044B;
                if ((i * (f2733044B044B044B044B + i)) % f2736044B044B044B != 0) {
                    f2734044B044B044B = m9274044B044B044B044B();
                    f2735044B044B044B = 61;
                }
                f2735044B044B044B = iM9274044B044B044B044B;
            }
            return c0347;
        }

        /* JADX INFO: renamed from: є0454єєєє0454, reason: contains not printable characters */
        public final C0347<String> m927704540454() {
            int i = f2734044B044B044B;
            int i2 = f2733044B044B044B044B;
            int i3 = f2736044B044B044B;
            int i4 = ((i + i2) * i) % i3;
            if ((i * (i2 + i)) % i3 != 0) {
                f2734044B044B044B = 92;
                f2735044B044B044B = m9274044B044B044B044B();
            }
            if (i4 != f2735044B044B044B) {
                f2734044B044B044B = m9274044B044B044B044B();
                f2735044B044B044B = m9274044B044B044B044B();
            }
            return f27440463;
        }

        /* JADX INFO: renamed from: єє0454045404540454є, reason: contains not printable characters */
        public final C0347<String> m92780454045404540454() {
            C0347<String> c0347 = f27410463046304630463;
            int i = f2734044B044B044B;
            if ((i * (f2733044B044B044B044B + i)) % m9272044B044B044B044B044B() != 0) {
                f2734044B044B044B = 73;
                f2735044B044B044B = 13;
                if ((73 * (f2733044B044B044B044B + 73)) % f2736044B044B044B != 0) {
                    f2734044B044B044B = 99;
                    f2735044B044B044B = 37;
                }
            }
            return c0347;
        }

        /* JADX INFO: renamed from: єє0454єєє0454, reason: contains not printable characters */
        public final C0347<String> m927904540454() {
            return f274004630463;
        }

        /* JADX INFO: renamed from: єєє0454єє0454, reason: contains not printable characters */
        public final C0347<String> m928004540454() {
            int i = f2734044B044B044B;
            if (((f2733044B044B044B044B + i) * i) % f2736044B044B044B != f2735044B044B044B) {
                f2734044B044B044B = 91;
                f2735044B044B044B = m9274044B044B044B044B();
            }
            return f2738046304630463;
        }

        /* JADX INFO: renamed from: єєєєєє0454, reason: contains not printable characters */
        public final C0347<String> m92810454() {
            C0347<String> c0347 = f273704630463046304630463;
            int i = f2734044B044B044B;
            if (((f2733044B044B044B044B + i) * i) % f2736044B044B044B != f2735044B044B044B) {
                f2734044B044B044B = 8;
                f2735044B044B044B = 2;
            }
            return c0347;
        }
    }

    static {
        C0347<C0332> c0347 = new C0347<>("accelerometer_snapshot", Reflection.typeOf(C0332.class));
        m92220454045404540454().add(c0347);
        f266804530453045304530453 = c0347;
        int i = f2665044B044B;
        if (((f2664044B044B044B + i) * i) % f2667044B044B != f2666044B044B) {
            f2665044B044B = m9220044B044B044B();
            f2666044B044B = 33;
        }
        C0347<AccelerometerData> c0348 = new C0347<>("accelerometer_gyro_data", Reflection.typeOf(AccelerometerData.class));
        m92220454045404540454().add(c0348);
        f2677045304530453 = c0348;
        KTypeProjection.Companion companion = KTypeProjection.INSTANCE;
        C0347<List<DisplayInfo>> c0349 = new C0347<>("display_info", Reflection.typeOf(List.class, companion.invariant(Reflection.typeOf(DisplayInfo.class))));
        m92220454045404540454().add(c0349);
        f26720453045304530453 = c0349;
        C0347<Boolean> c03410 = new C0347<>("frida_detected", Reflection.typeOf(Boolean.TYPE));
        m92220454045404540454().add(c03410);
        f26750453045304530453 = c03410;
        C0347<Location> c03411 = new C0347<>("location_last_known_gps", Reflection.nullableTypeOf(Location.class));
        m92220454045404540454().add(c03411);
        f266904530453045304530453 = c03411;
        C0347<Location> c03412 = new C0347<>("location_last_known_network", Reflection.nullableTypeOf(Location.class));
        m92220454045404540454().add(c03412);
        f26760453045304530453 = c03412;
        C0347<Location> c03413 = new C0347<>("location_polled_gps", Reflection.nullableTypeOf(Location.class));
        m92220454045404540454().add(c03413);
        f267004530453045304530453 = c03413;
        C0347<Location> c03414 = new C0347<>("location_polled_network", Reflection.nullableTypeOf(Location.class));
        m92220454045404540454().add(c03414);
        f267304530453045304530453 = c03414;
        C0347<MalwareLog> c03415 = new C0347<>("malware_report", Reflection.typeOf(MalwareLog.class));
        m92220454045404540454().add(c03415);
        f26910463 = c03415;
        C0347<String> c03416 = new C0347<>("malware_sigfile_version", Reflection.typeOf(String.class));
        m92220454045404540454().add(c03416);
        f26980463 = c03416;
        C0347<List<String>> c03417 = new C0347<>("telephone_numbers", Reflection.typeOf(List.class, companion.invariant(Reflection.typeOf(String.class))));
        m92220454045404540454().add(c03417);
        f268404630463 = c03417;
        C0347<Integer> c03418 = new C0347<>("cell_tower_id", Reflection.nullableTypeOf(Integer.class));
        m92220454045404540454().add(c03418);
        f27010463 = c03418;
        C0347<Integer> c03419 = new C0347<>("local_area_code", Reflection.nullableTypeOf(Integer.class));
        m92220454045404540454().add(c03419);
        f268704630463 = c03419;
        int i2 = f2665044B044B;
        if (((f2664044B044B044B + i2) * i2) % f2667044B044B != f2666044B044B) {
            f2665044B044B = m9220044B044B044B();
            f2666044B044B = 70;
        }
        C0347<String> c03420 = new C0347<>("mobile_country_code", Reflection.nullableTypeOf(String.class));
        m92220454045404540454().add(c03420);
        f269404630463 = c03420;
        C0347<String> c03421 = new C0347<>("iso_country_code", Reflection.nullableTypeOf(String.class));
        m92220454045404540454().add(c03421);
        f2680046304630463 = c03421;
        int i3 = f2665044B044B;
        if ((i3 * (f2664044B044B044B + i3)) % f2667044B044B != 0) {
            f2665044B044B = 9;
            f2666044B044B = m9220044B044B044B();
        }
        KType kTypeNullableTypeOf = Reflection.nullableTypeOf(String.class);
        int i4 = f2665044B044B;
        if (((f2664044B044B044B + i4) * i4) % f2667044B044B != f2666044B044B) {
            f2665044B044B = 9;
            f2666044B044B = 56;
        }
        C0347<String> c03422 = new C0347<>("mobile_network_code", kTypeNullableTypeOf);
        m92220454045404540454().add(c03422);
        f27030463 = c03422;
        C0347<Integer> c03423 = new C0347<>("cell_tower_longitude", Reflection.nullableTypeOf(Integer.class));
        m92220454045404540454().add(c03423);
        f268904630463 = c03423;
        C0347<Integer> c03424 = new C0347<>("cell_tower_latitude", Reflection.nullableTypeOf(Integer.class));
        m92220454045404540454().add(c03424);
        f269604630463 = c03424;
        C0347<String> c03425 = new C0347<>("subscriber_id", Reflection.nullableTypeOf(String.class));
        m92220454045404540454().add(c03425);
        f2682046304630463 = c03425;
        C0347<String> c03426 = new C0347<>("network_type", Reflection.nullableTypeOf(String.class));
        m92220454045404540454().add(c03426);
        f269904630463 = c03426;
        int i5 = f2665044B044B;
        if ((i5 * (f2664044B044B044B + i5)) % f2667044B044B != 0) {
            f2665044B044B = 9;
            f2666044B044B = m9220044B044B044B();
        }
        C0347<String> c03427 = new C0347<>("phone_type", Reflection.nullableTypeOf(String.class));
        m92220454045404540454().add(c03427);
        int i6 = f2665044B044B;
        if ((i6 * (f2664044B044B044B + i6)) % f2667044B044B != 0) {
            f2665044B044B = 52;
            f2666044B044B = 76;
        }
        f2685046304630463 = c03427;
        KType kTypeNullableTypeOf2 = Reflection.nullableTypeOf(String.class);
        int iM9220044B044B044B = m9220044B044B044B();
        if ((iM9220044B044B044B * (f2664044B044B044B + iM9220044B044B044B)) % f2667044B044B != 0) {
            f2665044B044B = m9220044B044B044B();
            f2666044B044B = 66;
        }
        C0347<String> c03428 = new C0347<>("sim_state", kTypeNullableTypeOf2);
        m92220454045404540454().add(c03428);
        f2692046304630463 = c03428;
        C0347<String> c03429 = new C0347<>("network_name", Reflection.nullableTypeOf(String.class));
        m92220454045404540454().add(c03429);
        f26780463046304630463 = c03429;
        C0347<String> c03430 = new C0347<>("group_identifier_level1", Reflection.nullableTypeOf(String.class));
        m92220454045404540454().add(c03430);
        f27040463 = c03430;
        C0347<String> c03431 = new C0347<>("mms_user_agent_profile", Reflection.nullableTypeOf(String.class));
        m92220454045404540454().add(c03431);
        f269004630463 = c03431;
        C0347<String> c03432 = new C0347<>("mms_user_agent", Reflection.nullableTypeOf(String.class));
        m92220454045404540454().add(c03432);
        f269704630463 = c03432;
        C0347<String> c03433 = new C0347<>("network_country_iso", Reflection.nullableTypeOf(String.class));
        m92220454045404540454().add(c03433);
        f2683046304630463 = c03433;
        C0347<Integer> c03434 = new C0347<>("phone_count", Reflection.nullableTypeOf(Integer.class));
        m92220454045404540454().add(c03434);
        f270004630463 = c03434;
        C0347<Boolean> c03435 = new C0347<>("has_icc_card", Reflection.nullableTypeOf(Boolean.class));
        m92220454045404540454().add(c03435);
        f2686046304630463 = c03435;
        C0347<Boolean> c03436 = new C0347<>("hearing_aid_compatible", Reflection.nullableTypeOf(Boolean.class));
        m92220454045404540454().add(c03436);
        f2693046304630463 = c03436;
        C0347<Boolean> c03437 = new C0347<>("is_network_roaming", Reflection.nullableTypeOf(Boolean.class));
        m92220454045404540454().add(c03437);
        f26790463046304630463 = c03437;
        C0347<Boolean> c03438 = new C0347<>("is_sms_capable", Reflection.nullableTypeOf(Boolean.class));
        m92220454045404540454().add(c03438);
        f270204630463 = c03438;
        C0347<Boolean> c03439 = new C0347<>("is_tty_mode_supported", Reflection.nullableTypeOf(Boolean.class));
        m92220454045404540454().add(c03439);
        f2688046304630463 = c03439;
        C0347<Boolean> c03440 = new C0347<>("is_voice_capable", Reflection.nullableTypeOf(Boolean.class));
        m92220454045404540454().add(c03440);
        f2695046304630463 = c03440;
        C0347<Boolean> c03441 = new C0347<>("is_world_phone", Reflection.nullableTypeOf(Boolean.class));
        m92220454045404540454().add(c03441);
        f26810463046304630463 = c03441;
    }

    private C0291() {
    }

    /* JADX INFO: renamed from: ы044B044B044Bыы044B, reason: contains not printable characters */
    public static int m9218044B044B044B044B() {
        return 1;
    }

    /* JADX INFO: renamed from: ы044Bы044Bыы044B, reason: contains not printable characters */
    public static int m9219044B044B044B() {
        return 0;
    }

    /* JADX INFO: renamed from: ыы044B044Bыы044B, reason: contains not printable characters */
    public static int m9220044B044B044B() {
        return 76;
    }

    /* JADX INFO: renamed from: ыыыы044Bы044B, reason: contains not printable characters */
    public static int m9221044B044B() {
        return 2;
    }

    /* JADX INFO: renamed from: єєє0454045404540454, reason: contains not printable characters */
    public static final /* synthetic */ List m92220454045404540454() {
        List<C0347<?>> list = f26740453045304530453;
        int i = f2665044B044B;
        int i2 = (f2664044B044B044B + i) * i;
        int iM9221044B044B = m9221044B044B();
        int i3 = f2665044B044B;
        if (((f2664044B044B044B + i3) * i3) % m9221044B044B() != m9219044B044B044B()) {
            f2665044B044B = 19;
            f2666044B044B = m9220044B044B044B();
        }
        if (i2 % iM9221044B044B != f2666044B044B) {
            f2665044B044B = m9220044B044B044B();
            f2666044B044B = m9220044B044B044B();
        }
        return list;
    }

    /* JADX INFO: renamed from: У04230423042304230423У, reason: contains not printable characters */
    public final C0347<Integer> m922304230423042304230423() {
        int i = f2665044B044B;
        if ((i * (f2664044B044B044B + i)) % f2667044B044B != 0) {
            f2665044B044B = m9220044B044B044B();
            f2666044B044B = m9220044B044B044B();
        }
        int i2 = f2665044B044B;
        if ((i2 * (f2664044B044B044B + i2)) % f2667044B044B != 0) {
            f2665044B044B = m9220044B044B044B();
            f2666044B044B = m9220044B044B044B();
        }
        return f270004630463;
    }

    /* JADX INFO: renamed from: У0423042304230423УУ, reason: contains not printable characters */
    public final C0347<Boolean> m92240423042304230423() {
        C0347<Boolean> c0347 = f2686046304630463;
        int i = f2665044B044B;
        if ((i * (f2664044B044B044B + i)) % f2667044B044B != 0) {
            f2665044B044B = 90;
            f2666044B044B = m9220044B044B044B();
        }
        return c0347;
    }

    /* JADX INFO: renamed from: У042304230423У0423У, reason: contains not printable characters */
    public final C0347<Integer> m92250423042304230423() {
        C0347<Integer> c0347 = f268704630463;
        if (((f2665044B044B + m9218044B044B044B044B()) * f2665044B044B) % m9221044B044B() != f2666044B044B) {
            int i = f2665044B044B;
            if (((f2664044B044B044B + i) * i) % f2667044B044B != m9219044B044B044B()) {
                f2665044B044B = 41;
                f2666044B044B = m9220044B044B044B();
            }
            f2665044B044B = m9220044B044B044B();
            f2666044B044B = 70;
        }
        return c0347;
    }

    /* JADX INFO: renamed from: У04230423У04230423У, reason: contains not printable characters */
    public final C0347<String> m92260423042304230423() {
        int i = f2665044B044B;
        if (((f2664044B044B044B + i) * i) % f2667044B044B != f2666044B044B) {
            f2665044B044B = m9220044B044B044B();
            f2666044B044B = m9220044B044B044B();
            if (((m9220044B044B044B() + m9218044B044B044B044B()) * m9220044B044B044B()) % f2667044B044B != m9219044B044B044B()) {
                f2665044B044B = m9220044B044B044B();
                f2666044B044B = 12;
            }
        }
        return f27030463;
    }

    /* JADX INFO: renamed from: У04230423У0423УУ, reason: contains not printable characters */
    public final C0347<Integer> m9227042304230423() {
        C0347<Integer> c0347 = f27010463;
        int i = f2665044B044B;
        if (((f2664044B044B044B + i) * i) % f2667044B044B != f2666044B044B) {
            int iM9220044B044B044B = m9220044B044B044B();
            int i2 = f2665044B044B;
            if ((i2 * (f2664044B044B044B + i2)) % f2667044B044B != 0) {
                f2665044B044B = 62;
                f2666044B044B = 3;
            }
            f2665044B044B = iM9220044B044B044B;
            f2666044B044B = 40;
        }
        return c0347;
    }

    /* JADX INFO: renamed from: У04230423УУ0423У, reason: contains not printable characters */
    public final C0347<Boolean> m9228042304230423() {
        C0347<Boolean> c0347 = f270204630463;
        int i = f2665044B044B;
        if (((f2664044B044B044B + i) * i) % m9221044B044B() != f2666044B044B) {
            int i2 = f2665044B044B;
            if ((i2 * (f2664044B044B044B + i2)) % f2667044B044B != 0) {
                f2665044B044B = 47;
                f2666044B044B = 9;
            }
            f2665044B044B = m9220044B044B044B();
            f2666044B044B = 63;
        }
        return c0347;
    }

    /* JADX INFO: renamed from: У04230423УУУУ, reason: contains not printable characters */
    public final C0347<Boolean> m922904230423() {
        C0347<Boolean> c0347 = f26750453045304530453;
        int i = f2665044B044B;
        if (((f2664044B044B044B + i) * i) % f2667044B044B != f2666044B044B) {
            f2665044B044B = 29;
            f2666044B044B = m9220044B044B044B();
        }
        return c0347;
    }

    /* JADX INFO: renamed from: У0423У042304230423У, reason: contains not printable characters */
    public final C0347<String> m92300423042304230423() {
        int i = f2665044B044B;
        int i2 = f2664044B044B044B;
        int i3 = f2667044B044B;
        int i4 = ((i + i2) * i) % i3;
        int i5 = f2666044B044B;
        if (((i2 + i) * i) % i3 != i5) {
            f2665044B044B = m9220044B044B044B();
            f2666044B044B = 3;
        }
        if (i4 != i5) {
            f2665044B044B = 14;
            f2666044B044B = 28;
        }
        return f26780463046304630463;
    }

    /* JADX INFO: renamed from: У0423У04230423УУ, reason: contains not printable characters */
    public final C0347<Integer> m9231042304230423() {
        C0347<Integer> c0347 = f268904630463;
        int i = f2665044B044B;
        int i2 = f2664044B044B044B;
        if ((i * (i + i2)) % f2667044B044B != 0) {
            f2665044B044B = 97;
            f2666044B044B = 78;
        }
        int i3 = f2665044B044B;
        if (((i2 + i3) * i3) % m9221044B044B() != f2666044B044B) {
            f2665044B044B = m9220044B044B044B();
            f2666044B044B = m9220044B044B044B();
        }
        return c0347;
    }

    /* JADX INFO: renamed from: У0423У0423У0423У, reason: contains not printable characters */
    public final C0347<Boolean> m9232042304230423() {
        int i = f2665044B044B;
        if (((f2664044B044B044B + i) * i) % f2667044B044B != f2666044B044B) {
            f2665044B044B = m9220044B044B044B();
            f2666044B044B = m9220044B044B044B();
        }
        C0347<Boolean> c0347 = f2695046304630463;
        if (((m9220044B044B044B() + m9218044B044B044B044B()) * m9220044B044B044B()) % f2667044B044B != m9219044B044B044B()) {
            f2665044B044B = m9220044B044B044B();
            f2666044B044B = m9220044B044B044B();
        }
        return c0347;
    }

    /* JADX INFO: renamed from: У0423УУ04230423У, reason: contains not printable characters */
    public final C0347<String> m9233042304230423() {
        int i = f2665044B044B;
        if (((f2664044B044B044B + i) * i) % f2667044B044B != f2666044B044B) {
            f2665044B044B = m9220044B044B044B();
            f2666044B044B = m9220044B044B044B();
            int i2 = f2665044B044B;
            if (((f2664044B044B044B + i2) * i2) % m9221044B044B() != f2666044B044B) {
                f2665044B044B = 94;
                f2666044B044B = m9220044B044B044B();
            }
        }
        return f269004630463;
    }

    /* JADX INFO: renamed from: У0423УУ0423УУ, reason: contains not printable characters */
    public final C0347<String> m923404230423() {
        C0347<String> c0347 = f26980463;
        if (((m9220044B044B044B() + f2664044B044B044B) * m9220044B044B044B()) % f2667044B044B != f2666044B044B) {
            if (((m9220044B044B044B() + f2664044B044B044B) * m9220044B044B044B()) % f2667044B044B != f2666044B044B) {
                f2665044B044B = 44;
                f2666044B044B = m9220044B044B044B();
            }
            f2665044B044B = 21;
            f2666044B044B = m9220044B044B044B();
        }
        return c0347;
    }

    /* JADX INFO: renamed from: У0423УУУ0423У, reason: contains not printable characters */
    public final C0347<String> m923504230423() {
        C0347<String> c0347 = f2680046304630463;
        int i = f2665044B044B;
        if (((f2664044B044B044B + i) * i) % f2667044B044B != f2666044B044B) {
            f2665044B044B = m9220044B044B044B();
            f2666044B044B = m9220044B044B044B();
        }
        int i2 = f2665044B044B;
        if (((f2664044B044B044B + i2) * i2) % f2667044B044B != f2666044B044B) {
            f2665044B044B = m9220044B044B044B();
            f2666044B044B = m9220044B044B044B();
        }
        return c0347;
    }

    /* JADX INFO: renamed from: У0423УУУУ0423, reason: contains not printable characters */
    public final C0347<String> m923604230423() {
        C0347<String> c0347 = f2692046304630463;
        int i = f2665044B044B;
        if ((i * (f2664044B044B044B + i)) % f2667044B044B != 0) {
            f2665044B044B = m9220044B044B044B();
            f2666044B044B = 14;
        }
        int i2 = f2665044B044B;
        if ((i2 * (f2664044B044B044B + i2)) % f2667044B044B != 0) {
            f2665044B044B = 34;
            f2666044B044B = m9220044B044B044B();
        }
        return c0347;
    }

    /* JADX INFO: renamed from: У0423УУУУУ, reason: contains not printable characters */
    public final C0347<C0332> m92370423() {
        C0347<C0332> c0347 = f266804530453045304530453;
        int i = f2665044B044B;
        int i2 = f2664044B044B044B;
        int i3 = f2667044B044B;
        if (((i + i2) * i) % i3 != f2666044B044B) {
            if (((i2 + i) * i) % i3 != m9219044B044B044B()) {
                f2665044B044B = m9220044B044B044B();
                f2666044B044B = m9220044B044B044B();
            }
            f2665044B044B = 6;
            f2666044B044B = 99;
        }
        return c0347;
    }

    /* JADX INFO: renamed from: УУ0423042304230423У, reason: contains not printable characters */
    public final C0347<String> m92380423042304230423() {
        C0347<String> c0347 = f269904630463;
        int i = f2665044B044B;
        int i2 = f2664044B044B044B;
        int i3 = f2667044B044B;
        if (((i + i2) * i) % i3 != f2666044B044B) {
            if ((i * (i2 + i)) % i3 != 0) {
                f2665044B044B = 72;
                f2666044B044B = m9220044B044B044B();
            }
            f2665044B044B = m9220044B044B044B();
            f2666044B044B = 72;
        }
        return c0347;
    }

    /* JADX INFO: renamed from: УУ042304230423УУ, reason: contains not printable characters */
    public final C0347<String> m9239042304230423() {
        int i = f2665044B044B;
        int i2 = f2664044B044B044B;
        int i3 = i + i2;
        if (((i2 + i) * i) % f2667044B044B != m9219044B044B044B()) {
            f2665044B044B = m9220044B044B044B();
            f2666044B044B = m9220044B044B044B();
        }
        if ((i3 * i) % m9221044B044B() != f2666044B044B) {
            f2665044B044B = m9220044B044B044B();
            f2666044B044B = 66;
        }
        return f27040463;
    }

    /* JADX INFO: renamed from: УУ04230423У0423У, reason: contains not printable characters */
    public final C0347<Boolean> m9240042304230423() {
        int i = f2665044B044B;
        if (((f2664044B044B044B + i) * i) % f2667044B044B != f2666044B044B) {
            f2665044B044B = m9220044B044B044B();
            f2666044B044B = m9220044B044B044B();
        }
        C0347<Boolean> c0347 = f26810463046304630463;
        int i2 = f2665044B044B;
        if (((f2664044B044B044B + i2) * i2) % m9221044B044B() != f2666044B044B) {
            f2665044B044B = 93;
            f2666044B044B = m9220044B044B044B();
        }
        return c0347;
    }

    /* JADX INFO: renamed from: УУ0423У04230423У, reason: contains not printable characters */
    public final C0347<String> m9241042304230423() {
        int iM9220044B044B044B = (m9220044B044B044B() + f2664044B044B044B) * m9220044B044B044B();
        int i = f2667044B044B;
        if (((f2665044B044B + m9218044B044B044B044B()) * f2665044B044B) % f2667044B044B != f2666044B044B) {
            f2665044B044B = m9220044B044B044B();
            f2666044B044B = m9220044B044B044B();
        }
        if (iM9220044B044B044B % i != m9219044B044B044B()) {
            f2665044B044B = m9220044B044B044B();
            f2666044B044B = 46;
        }
        return f269404630463;
    }

    /* JADX INFO: renamed from: УУ0423У0423УУ, reason: contains not printable characters */
    public final C0347<List<String>> m924204230423() {
        int i = f2665044B044B;
        if ((i * (f2664044B044B044B + i)) % f2667044B044B != 0) {
            f2665044B044B = m9220044B044B044B();
            f2666044B044B = m9220044B044B044B();
        }
        C0347<List<String>> c0347 = f268404630463;
        int i2 = f2665044B044B;
        if ((i2 * (f2664044B044B044B + i2)) % f2667044B044B != 0) {
            f2665044B044B = m9220044B044B044B();
            f2666044B044B = m9220044B044B044B();
        }
        return c0347;
    }

    /* JADX INFO: renamed from: УУ0423УУ0423У, reason: contains not printable characters */
    public final C0347<Boolean> m924304230423() {
        C0347<Boolean> c0347 = f26790463046304630463;
        int i = f2665044B044B;
        if ((i * (f2664044B044B044B + i)) % m9221044B044B() != 0) {
            int i2 = f2665044B044B;
            if ((i2 * (f2664044B044B044B + i2)) % f2667044B044B != 0) {
                f2665044B044B = 7;
                f2666044B044B = 65;
            }
            f2665044B044B = m9220044B044B044B();
            f2666044B044B = 19;
        }
        return c0347;
    }

    /* JADX INFO: renamed from: УУ0423УУУ0423, reason: contains not printable characters */
    public final C0347<String> m924404230423() {
        C0347<String> c0347 = f2682046304630463;
        int i = f2665044B044B;
        int i2 = f2664044B044B044B;
        if (((i + i2) * i) % f2667044B044B != f2666044B044B) {
            f2665044B044B = 50;
            f2666044B044B = 89;
            if (((i2 + 50) * 50) % m9221044B044B() != f2666044B044B) {
                f2665044B044B = m9220044B044B044B();
                f2666044B044B = m9220044B044B044B();
            }
        }
        return c0347;
    }

    /* JADX INFO: renamed from: УУ0423УУУУ, reason: contains not printable characters */
    public final C0347<List<DisplayInfo>> m92450423() {
        int i = f2665044B044B;
        if ((i * (m9218044B044B044B044B() + i)) % f2667044B044B != 0) {
            f2665044B044B = m9220044B044B044B();
            f2666044B044B = 60;
        }
        C0347<List<DisplayInfo>> c0347 = f26720453045304530453;
        if (((f2665044B044B + m9218044B044B044B044B()) * f2665044B044B) % f2667044B044B != f2666044B044B) {
            f2665044B044B = 81;
            f2666044B044B = m9220044B044B044B();
        }
        return c0347;
    }

    /* JADX INFO: renamed from: УУУ042304230423У, reason: contains not printable characters */
    public final C0347<String> m9246042304230423() {
        C0347<String> c0347 = f2683046304630463;
        int i = f2665044B044B;
        int i2 = f2664044B044B044B;
        int i3 = f2667044B044B;
        if (((i + i2) * i) % i3 != 0) {
            if (((i2 + i) * i) % i3 != m9219044B044B044B()) {
                f2665044B044B = 29;
                f2666044B044B = m9220044B044B044B();
            }
            f2665044B044B = m9220044B044B044B();
            f2666044B044B = 3;
        }
        return c0347;
    }

    /* JADX INFO: renamed from: УУУ04230423УУ, reason: contains not printable characters */
    public final C0347<Integer> m924704230423() {
        return f269604630463;
    }

    /* JADX INFO: renamed from: УУУ0423У0423У, reason: contains not printable characters */
    public final C0347<Boolean> m924804230423() {
        int i = f2665044B044B;
        if ((i * (f2664044B044B044B + i)) % f2667044B044B != 0) {
            f2665044B044B = 22;
            f2666044B044B = 71;
        }
        return f2688046304630463;
    }

    /* JADX INFO: renamed from: УУУУ04230423У, reason: contains not printable characters */
    public final C0347<String> m924904230423() {
        int i = f2665044B044B;
        int i2 = i * (f2664044B044B044B + i);
        int iM9221044B044B = m9221044B044B();
        int i3 = f2665044B044B;
        if ((i3 * (f2664044B044B044B + i3)) % f2667044B044B != 0) {
            f2665044B044B = m9220044B044B044B();
            f2666044B044B = 81;
        }
        if (i2 % iM9221044B044B != 0) {
            f2665044B044B = m9220044B044B044B();
            f2666044B044B = m9220044B044B044B();
        }
        return f269704630463;
    }

    /* JADX INFO: renamed from: УУУУ0423УУ, reason: contains not printable characters */
    public final C0347<MalwareLog> m92500423() {
        int i = f2665044B044B;
        if (((f2664044B044B044B + i) * i) % f2667044B044B != m9219044B044B044B()) {
            f2665044B044B = 41;
            f2666044B044B = 71;
            if (((41 + m9218044B044B044B044B()) * f2665044B044B) % f2667044B044B != f2666044B044B) {
                f2665044B044B = 84;
                f2666044B044B = 90;
            }
        }
        return f26910463;
    }

    /* JADX INFO: renamed from: УУУУУ0423У, reason: contains not printable characters */
    public final C0347<Boolean> m92510423() {
        C0347<Boolean> c0347 = f2693046304630463;
        int i = f2665044B044B;
        if (((f2664044B044B044B + i) * i) % f2667044B044B != f2666044B044B) {
            f2665044B044B = 98;
            f2666044B044B = m9220044B044B044B();
            int i2 = f2665044B044B;
            if ((i2 * (f2664044B044B044B + i2)) % f2667044B044B != 0) {
                f2665044B044B = m9220044B044B044B();
                f2666044B044B = m9220044B044B044B();
            }
        }
        return c0347;
    }

    /* JADX INFO: renamed from: УУУУУУ0423, reason: contains not printable characters */
    public final C0347<String> m92520423() {
        C0347<String> c0347 = f2685046304630463;
        int i = f2665044B044B;
        int i2 = f2664044B044B044B;
        int i3 = i * (i + i2);
        int i4 = f2667044B044B;
        if (i3 % i4 != 0) {
            f2665044B044B = 18;
            f2666044B044B = 59;
            if ((18 * (i2 + 18)) % i4 != 0) {
                f2665044B044B = m9220044B044B044B();
                f2666044B044B = m9220044B044B044B();
            }
        }
        return c0347;
    }

    /* JADX INFO: renamed from: єє04540454045404540454, reason: contains not printable characters */
    public final C0347<AccelerometerData> m925304540454045404540454() {
        return f2677045304530453;
    }
}
