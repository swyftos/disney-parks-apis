package com.allegion.core.enums;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\bB\b\u0086\u0081\u0002\u0018\u0000 D2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001DB\u001f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0006\u0010\u000b\u001a\u00020\u0003J\u0006\u0010\f\u001a\u00020\u0003J\b\u0010\r\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bC¨\u0006E"}, d2 = {"Lcom/allegion/core/enums/AlBLEDeviceType;", "", "deviceType", "", "productName", "model", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDeviceType", "()Ljava/lang/String;", "getModel", "getProductName", "toModel", "toProductName", "toString", "SWORDFISH", "JAGUAR", "KRILL", "TRIDENT", "GATEWAY", "OEM", "MARLIN", "LEOPARD", "DENALI", "ARGOS", "BARRACUDA", "WIFI", "GHI_TRILOCK", "GHI_GATEWAY", "TOPAZ", "CO110", "SWITCHBACK", "E_SIGNO_LOCK", "E_SIGNO_READER", "JACKALOPE", "ENCODE_LEVER", "E_SIGNO_LOCK_OUTDOOR", "E_SIGNO_READER_OUTDOOR", "E_SIGNO_READER_PLASTIC", "UWE", "ZION", "ZION_AT_DEADBOLT", "GHI_JACKALOPE", "GHI_JACKALOPE_LEVER", "GHI_WIFI_TRILOCK", "INTERFLEX_READER", "INTERFLEX_LOCK", "WIFI_KEYPAD_DEADBOLT", "E_SIGNO_SMARTLOCKER", "E_SIGNO_ECYLINDER", "E_SIGNO_SMARTHANDLE", "CISA_RESERVED", "WALTON", "GAINSBOROUGH_SELENE_ENTRANCE", "GAINSBOROUGH_SELENE_SECURE", "HELIOS_READER_CYLINDER", "HELIOS_LECTURE_CYLINDER", "HELIOS_LECTURE_USB", "HELIOS_E_CYLINDER", "HELIOS_KEYPAD_CYLINDER", "HELIOS_INTERNAL_USB", "HELIOS_INTERNE_USB", "ORION_LCN_SENIOR_SWING", "ORION_LCN_RELIA_SWING", "ORION_FALCON_FREESTYLE", "ADX_LOCK", "SCHLAGE_SELENE_ENTRANCE", "SCHLAGE_SELENE_SECURE", "UNKNOWN", "Companion", "AlBle_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public enum AlBLEDeviceType {
    SWORDFISH("NDE", "NDE", "NDE"),
    JAGUAR("Jaguar", "Control Lock", "BE467/FE410"),
    KRILL("Krill", "MT20W", "MT20W"),
    TRIDENT("ADE", "ADE", "ADE"),
    GATEWAY("Gateway", "Gateway", "GWE/GWE2"),
    OEM("OEM Product", "OEM Product", "OEM"),
    MARLIN("LE", "LE", "LEMB/LEMS/LEMD"),
    LEOPARD("Sense", "Sense", ""),
    DENALI("Encode", "Encode", ""),
    ARGOS("Argos", "Exit Device", "RM/RU"),
    BARRACUDA("CTE", "CTE", "CTE"),
    WIFI("Connected Home Module", "Connected Home Module", ""),
    GHI_TRILOCK("Trilock", "Trilock", "Trilock"),
    GHI_GATEWAY("Gateway (GHI)", "Gateway (GHI)", "GHI GWE"),
    TOPAZ("Topaz", "BLE Wall Mount Reader", "MTB"),
    CO110("CO110 Lock", "CO110 Lock", "CO110"),
    SWITCHBACK("RC05", "Reader-Controller", "RC05"),
    E_SIGNO_LOCK("CISA eSigno Lock", "CISA eSigno Lock", "eSigno Lock"),
    E_SIGNO_READER("CISA Wall Reader", "CISA Wall Reader", "Glass Indoor Design Range (A0RC2)"),
    JACKALOPE("Encode Plus", "Encode Plus", "be499"),
    ENCODE_LEVER("Encode Lever", "Encode Lever", "fe789"),
    E_SIGNO_LOCK_OUTDOOR("CISA eSigno Lock", "CISA eSigno Lock", "eSigno Lock Outdoor"),
    E_SIGNO_READER_OUTDOOR("CISA Wall Reader", "CISA Wall Reader", "Glass Outdoor Design Range"),
    E_SIGNO_READER_PLASTIC("CISA Wall Reader", "CISA Wall Reader", "Plastic Outdoor Design Range"),
    UWE("XE360", "XE360 Escutcheon", "XE360I/XE360B/XE360D/xe360uwertwf"),
    ZION("XE360 MT Deadbolt", "XE360 MT Deadbolt", "xe360dbrtwfmtd"),
    ZION_AT_DEADBOLT("XE360 AT Deadbolt", "XE360 AT Deadbolt", "xe360dbrtwfatd"),
    GHI_JACKALOPE("Encode Plus (GHI)", "Encode Plus (GHI)", ""),
    GHI_JACKALOPE_LEVER("Encode Plus Lever (GHI)", "Encode Plus Lever (GHI)", ""),
    GHI_WIFI_TRILOCK("Wi-Fi Trilock", "Wi-Fi Trilock", ""),
    INTERFLEX_READER("Interflex mains-powered Device", "Interflex mains-powered Device", "Opendor Reader"),
    INTERFLEX_LOCK("Interflex battery-powered Device", "Interflex battery-powered Device", "Opendor Lock"),
    WIFI_KEYPAD_DEADBOLT("Wi-Fi Keypad Deadbolt", "Wi-Fi Keypad Deadbolt", "be459"),
    E_SIGNO_SMARTLOCKER("CISA SmartLocker", "CISA SmartLocker", "SmartLocker"),
    E_SIGNO_ECYLINDER("CISA eCylinder", "CISA eCylinder", "eCylinder"),
    E_SIGNO_SMARTHANDLE("CISA SmartHandle", "CISA SmartHandle", "SmartHandle"),
    CISA_RESERVED("CISA Undefined", "CISA Undefined", "Undefined"),
    WALTON("Walton", "Walton", "be889"),
    GAINSBOROUGH_SELENE_ENTRANCE("GSELENT", "Selene Entrance", ""),
    GAINSBOROUGH_SELENE_SECURE("GSELSEC", "Selene Security", ""),
    HELIOS_READER_CYLINDER("XE360 Reader Cylinder", "XE360 Reader Cylinder", "xe360aewertwf"),
    HELIOS_LECTURE_CYLINDER("XE360 Lecteur Cylinder", "XE360 Lecteur Cylinder", "xe360aewertwf"),
    HELIOS_LECTURE_USB("XE360 Lecteur USB", "XE360 Lecteur USB", "xe360aewertwf"),
    HELIOS_E_CYLINDER("XE360 E-Cylinder", "XE360 E-Cylinder", "xe360aewertwf"),
    HELIOS_KEYPAD_CYLINDER("XE360 Keypad Cylinder", "XE360 Keypad Cylinder", "xe360aewertwf"),
    HELIOS_INTERNAL_USB("XE360 Internal USB", "XE360 Internal USB", "xe360aewertwf"),
    HELIOS_INTERNE_USB("XE360 Interne USB", "XE360 Interne USB", "xe360aewertwf"),
    ORION_LCN_SENIOR_SWING("9500IQ Auto Operator LCN Senior Swing", "9500IQ Auto Operator LCN Senior Swing", "aohpp"),
    ORION_LCN_RELIA_SWING("9200IQ Auto Operator LCN Relia Swing", "9200IQ Auto Operator LCN Relia Swing", "aompplpp"),
    ORION_FALCON_FREESTYLE("8100IQ Auto Operator Falcon Freestyle", "8100IQ Auto Operator Falcon Freestyle", "aompplpp"),
    ADX_LOCK("ADx lock", "ADx lock", "adxrtwf"),
    SCHLAGE_SELENE_ENTRANCE("SSELENT", "Selene Entrance", ""),
    SCHLAGE_SELENE_SECURE("SSELSEC", "Selene Security", ""),
    UNKNOWN("Unknown", "Unknown", "");


    @NotNull
    private final String deviceType;

    @NotNull
    private final String model;

    @NotNull
    private final String productName;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmStatic
    @NotNull
    public static final AlBLEDeviceType fromByteArray(@NotNull byte[] bArr) {
        return INSTANCE.fromByteArray(bArr);
    }

    @JvmStatic
    @Nullable
    public static final AlBLEDeviceType fromString(@NotNull String str) {
        return INSTANCE.fromString(str);
    }

    @NotNull
    public static EnumEntries<AlBLEDeviceType> getEntries() {
        return $ENTRIES;
    }

    AlBLEDeviceType(String str, String str2, String str3) {
        this.deviceType = str;
        this.productName = str2;
        this.model = str3;
    }

    @NotNull
    public final String getDeviceType() {
        return this.deviceType;
    }

    @NotNull
    public final String getModel() {
        return this.model;
    }

    @NotNull
    public final String getProductName() {
        return this.productName;
    }

    @Override // java.lang.Enum
    @NotNull
    public String toString() {
        return this.deviceType;
    }

    @NotNull
    public final String toModel() {
        return this.model;
    }

    @NotNull
    public final String toProductName() {
        return this.productName;
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\bH\u0007¨\u0006\t"}, d2 = {"Lcom/allegion/core/enums/AlBLEDeviceType$Companion;", "", "()V", "fromByteArray", "Lcom/allegion/core/enums/AlBLEDeviceType;", "value", "", "fromString", "", "AlBle_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAlBLEDeviceType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlBLEDeviceType.kt\ncom/allegion/core/enums/AlBLEDeviceType$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,137:1\n1282#2,2:138\n*S KotlinDebug\n*F\n+ 1 AlBLEDeviceType.kt\ncom/allegion/core/enums/AlBLEDeviceType$Companion\n*L\n134#1:138,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        @NotNull
        public final AlBLEDeviceType fromByteArray(@NotNull byte[] value) {
            Intrinsics.checkNotNullParameter(value, "value");
            if (Arrays.equals(value, new byte[]{0, 1}) || Arrays.equals(value, new byte[]{0, 16})) {
                return AlBLEDeviceType.SWORDFISH;
            }
            if (Arrays.equals(value, new byte[]{0, 2}) || Arrays.equals(value, new byte[]{0, 17})) {
                return AlBLEDeviceType.JAGUAR;
            }
            if (Arrays.equals(value, new byte[]{0, 3})) {
                return AlBLEDeviceType.KRILL;
            }
            if (Arrays.equals(value, new byte[]{0, 4})) {
                return AlBLEDeviceType.TRIDENT;
            }
            if (Arrays.equals(value, new byte[]{0, 5})) {
                return AlBLEDeviceType.GATEWAY;
            }
            if (Arrays.equals(value, new byte[]{0, 6})) {
                return AlBLEDeviceType.OEM;
            }
            if (Arrays.equals(value, new byte[]{0, 7}) || Arrays.equals(value, new byte[]{0, 18})) {
                return AlBLEDeviceType.MARLIN;
            }
            if (Arrays.equals(value, new byte[]{0, 8})) {
                return AlBLEDeviceType.LEOPARD;
            }
            if (Arrays.equals(value, new byte[]{0, 9})) {
                return AlBLEDeviceType.DENALI;
            }
            if (Arrays.equals(value, new byte[]{0, 10})) {
                return AlBLEDeviceType.ARGOS;
            }
            if (Arrays.equals(value, new byte[]{0, 11})) {
                return AlBLEDeviceType.BARRACUDA;
            }
            if (Arrays.equals(value, new byte[]{0, 12})) {
                return AlBLEDeviceType.WIFI;
            }
            if (Arrays.equals(value, new byte[]{0, 13})) {
                return AlBLEDeviceType.GHI_TRILOCK;
            }
            if (Arrays.equals(value, new byte[]{0, 14})) {
                return AlBLEDeviceType.GHI_GATEWAY;
            }
            if (Arrays.equals(value, new byte[]{0, 15})) {
                return AlBLEDeviceType.TOPAZ;
            }
            if (Arrays.equals(value, new byte[]{0, 19})) {
                return AlBLEDeviceType.CO110;
            }
            if (Arrays.equals(value, new byte[]{0, 20})) {
                return AlBLEDeviceType.SWITCHBACK;
            }
            if (Arrays.equals(value, new byte[]{0, 21})) {
                return AlBLEDeviceType.E_SIGNO_LOCK;
            }
            if (Arrays.equals(value, new byte[]{0, 22})) {
                return AlBLEDeviceType.E_SIGNO_READER;
            }
            if (Arrays.equals(value, new byte[]{0, 23})) {
                return AlBLEDeviceType.JACKALOPE;
            }
            if (Arrays.equals(value, new byte[]{0, 24})) {
                return AlBLEDeviceType.ENCODE_LEVER;
            }
            if (Arrays.equals(value, new byte[]{0, 25})) {
                return AlBLEDeviceType.E_SIGNO_LOCK_OUTDOOR;
            }
            if (Arrays.equals(value, new byte[]{0, 26})) {
                return AlBLEDeviceType.E_SIGNO_SMARTLOCKER;
            }
            if (Arrays.equals(value, new byte[]{0, 27})) {
                return AlBLEDeviceType.E_SIGNO_ECYLINDER;
            }
            if (Arrays.equals(value, new byte[]{0, 28})) {
                return AlBLEDeviceType.E_SIGNO_SMARTHANDLE;
            }
            if (Arrays.equals(value, new byte[]{0, 29}) || Arrays.equals(value, new byte[]{0, 30}) || Arrays.equals(value, new byte[]{0, 31})) {
                return AlBLEDeviceType.CISA_RESERVED;
            }
            if (Arrays.equals(value, new byte[]{0, 32})) {
                return AlBLEDeviceType.E_SIGNO_READER_OUTDOOR;
            }
            if (Arrays.equals(value, new byte[]{0, 33})) {
                return AlBLEDeviceType.E_SIGNO_READER_PLASTIC;
            }
            if (Arrays.equals(value, new byte[]{0, 34})) {
                return AlBLEDeviceType.UWE;
            }
            if (Arrays.equals(value, new byte[]{0, 35})) {
                return AlBLEDeviceType.ZION;
            }
            if (Arrays.equals(value, new byte[]{0, 36})) {
                return AlBLEDeviceType.GHI_JACKALOPE;
            }
            if (Arrays.equals(value, new byte[]{0, 37})) {
                return AlBLEDeviceType.GHI_JACKALOPE_LEVER;
            }
            if (Arrays.equals(value, new byte[]{0, 38})) {
                return AlBLEDeviceType.GHI_WIFI_TRILOCK;
            }
            if (Arrays.equals(value, new byte[]{0, 39})) {
                return AlBLEDeviceType.INTERFLEX_READER;
            }
            if (Arrays.equals(value, new byte[]{0, 40})) {
                return AlBLEDeviceType.INTERFLEX_LOCK;
            }
            if (Arrays.equals(value, new byte[]{0, 41})) {
                return AlBLEDeviceType.WIFI_KEYPAD_DEADBOLT;
            }
            if (Arrays.equals(value, new byte[]{0, 48})) {
                return AlBLEDeviceType.WALTON;
            }
            if (Arrays.equals(value, new byte[]{0, 49})) {
                return AlBLEDeviceType.GAINSBOROUGH_SELENE_ENTRANCE;
            }
            if (Arrays.equals(value, new byte[]{0, 50})) {
                return AlBLEDeviceType.GAINSBOROUGH_SELENE_SECURE;
            }
            if (Arrays.equals(value, new byte[]{0, 51})) {
                return AlBLEDeviceType.HELIOS_READER_CYLINDER;
            }
            if (Arrays.equals(value, new byte[]{0, 52})) {
                return AlBLEDeviceType.HELIOS_LECTURE_CYLINDER;
            }
            if (Arrays.equals(value, new byte[]{0, 53})) {
                return AlBLEDeviceType.HELIOS_LECTURE_USB;
            }
            if (Arrays.equals(value, new byte[]{0, 54})) {
                return AlBLEDeviceType.HELIOS_E_CYLINDER;
            }
            if (Arrays.equals(value, new byte[]{0, 55}) || Arrays.equals(value, new byte[]{0, 56})) {
                return AlBLEDeviceType.HELIOS_KEYPAD_CYLINDER;
            }
            if (Arrays.equals(value, new byte[]{0, 57})) {
                return AlBLEDeviceType.HELIOS_INTERNAL_USB;
            }
            if (Arrays.equals(value, new byte[]{0, 58})) {
                return AlBLEDeviceType.HELIOS_INTERNE_USB;
            }
            if (Arrays.equals(value, new byte[]{0, 59})) {
                return AlBLEDeviceType.ZION_AT_DEADBOLT;
            }
            if (Arrays.equals(value, new byte[]{0, 60})) {
                return AlBLEDeviceType.ORION_LCN_SENIOR_SWING;
            }
            if (Arrays.equals(value, new byte[]{0, 61})) {
                return AlBLEDeviceType.ORION_LCN_RELIA_SWING;
            }
            if (Arrays.equals(value, new byte[]{0, 62})) {
                return AlBLEDeviceType.ORION_FALCON_FREESTYLE;
            }
            if (Arrays.equals(value, new byte[]{0, 64})) {
                return AlBLEDeviceType.ADX_LOCK;
            }
            if (Arrays.equals(value, new byte[]{0, 65})) {
                return AlBLEDeviceType.SCHLAGE_SELENE_ENTRANCE;
            }
            return Arrays.equals(value, new byte[]{0, 66}) ? AlBLEDeviceType.SCHLAGE_SELENE_SECURE : AlBLEDeviceType.UNKNOWN;
        }

        @JvmStatic
        @Nullable
        public final AlBLEDeviceType fromString(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            for (AlBLEDeviceType alBLEDeviceType : AlBLEDeviceType.values()) {
                if (alBLEDeviceType.getDeviceType().contentEquals(value)) {
                    return alBLEDeviceType;
                }
            }
            return null;
        }
    }
}
