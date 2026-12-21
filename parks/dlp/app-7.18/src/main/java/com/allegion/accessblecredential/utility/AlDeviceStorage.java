package com.allegion.accessblecredential.utility;

import com.allegion.alsecurity.exceptions.AlSecurityException;
import com.allegion.alsecurity.interfaces.IAlSecureStorage;
import com.allegion.altranslation.AlJson;
import com.allegion.altranslation.utility.AlTranslationComponentException;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\t\u001a\u00020\nJ8\u0010\u000b\u001a*\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\r0\fj\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\r`\u000e2\u0006\u0010\u000f\u001a\u00020\u0006H\u0002J8\u0010\u0010\u001a\u00020\u00062.\u0010\u0011\u001a*\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\r0\fj\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\r`\u000eH\u0002J\u001e\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\r2\u0006\u0010\u0013\u001a\u00020\u0014J\u001e\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\r2\u0006\u0010\u0016\u001a\u00020\u0006J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0014J\f\u0010\u001a\u001a\u00020\u0006*\u00020\u0014H\u0002R\u0014\u0010\u0005\u001a\u00020\u0006X\u0080D¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/allegion/accessblecredential/utility/AlDeviceStorage;", "", "storage", "Lcom/allegion/alsecurity/interfaces/IAlSecureStorage;", "(Lcom/allegion/alsecurity/interfaces/IAlSecureStorage;)V", "DEVICE_STORAGE_REF", "", "getDEVICE_STORAGE_REF$AccessBleCredential_release", "()Ljava/lang/String;", "clearAllDevicePins", "", "deviceListFromString", "Ljava/util/ArrayList;", "Lkotlin/Pair;", "Lkotlin/collections/ArrayList;", "value", "deviceListToString", "deviceList", "retrieveDeviceByPin", "devicePin", "", "retrieveDeviceBySerial", "serialNumber", "storeDevicePin", "", "pinValue", "toHexString", "AccessBleCredential_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAlDeviceStorage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlDeviceStorage.kt\ncom/allegion/accessblecredential/utility/AlDeviceStorage\n+ 2 AlJson.kt\ncom/allegion/altranslation/AlJson\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,90:1\n48#2,7:91\n1855#3,2:98\n*S KotlinDebug\n*F\n+ 1 AlDeviceStorage.kt\ncom/allegion/accessblecredential/utility/AlDeviceStorage\n*L\n78#1:91,7\n79#1:98,2\n*E\n"})
public final class AlDeviceStorage {

    @NotNull
    private final String DEVICE_STORAGE_REF;

    @NotNull
    private final IAlSecureStorage storage;

    public AlDeviceStorage(@NotNull IAlSecureStorage iAlSecureStorage) {
        Intrinsics.checkNotNullParameter(iAlSecureStorage, "storage");
        this.storage = iAlSecureStorage;
        this.DEVICE_STORAGE_REF = "devicePins";
    }

    private final ArrayList<Pair<String, String>> deviceListFromString(String value) throws AlTranslationComponentException {
        if (value.length() == 0) {
            return new ArrayList<>();
        }
        ArrayList<Pair<String, String>> arrayList = new ArrayList<>();
        try {
            ArrayList<LinkedHashMap> arrayList2 = (ArrayList) new ObjectMapper().readValue(value, ArrayList.class);
            if (arrayList2 != null) {
                for (LinkedHashMap linkedHashMap : arrayList2) {
                    Collection collectionValues = linkedHashMap.values();
                    Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                    Object objFirst = CollectionsKt.first(collectionValues);
                    Collection collectionValues2 = linkedHashMap.values();
                    Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
                    arrayList.add(new Pair<>(objFirst, CollectionsKt.last(collectionValues2)));
                }
            }
            return arrayList;
        } catch (IOException e) {
            throw new AlTranslationComponentException(AlJson.EXCEPTION_JSON_PARSING, e);
        }
    }

    private final String deviceListToString(ArrayList<Pair<String, String>> deviceList) {
        return AlJson.toJson(deviceList);
    }

    private final String toHexString(byte[] bArr) {
        return ArraysKt.joinToString$default(bArr, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1<Byte, CharSequence>() { // from class: com.allegion.accessblecredential.utility.AlDeviceStorage.toHexString.1
            @NotNull
            public final CharSequence invoke(byte b) {
                String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                return str;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).byteValue());
            }
        }, 30, (Object) null);
    }

    public final void clearAllDevicePins() {
        this.storage.remove(this.DEVICE_STORAGE_REF);
    }

    @NotNull
    /* JADX INFO: renamed from: getDEVICE_STORAGE_REF$AccessBleCredential_release, reason: from getter */
    public final String getDEVICE_STORAGE_REF() {
        return this.DEVICE_STORAGE_REF;
    }

    @Nullable
    public final Pair<String, String> retrieveDeviceByPin(@NotNull byte[] devicePin) {
        ArrayList<Pair<String, String>> arrayListDeviceListFromString;
        Intrinsics.checkNotNullParameter(devicePin, "devicePin");
        if (!this.storage.contains(this.DEVICE_STORAGE_REF) || (arrayListDeviceListFromString = deviceListFromString(this.storage.retrieve(this.DEVICE_STORAGE_REF))) == null || arrayListDeviceListFromString.isEmpty()) {
            return null;
        }
        for (Pair<String, String> pair : arrayListDeviceListFromString) {
            Intrinsics.checkNotNullExpressionValue(pair, "next(...)");
            Pair<String, String> pair2 = pair;
            if (Intrinsics.areEqual(pair2.getSecond(), toHexString(devicePin))) {
                return pair2;
            }
        }
        return null;
    }

    @Nullable
    public final Pair<String, String> retrieveDeviceBySerial(@NotNull String serialNumber) {
        ArrayList<Pair<String, String>> arrayListDeviceListFromString;
        Intrinsics.checkNotNullParameter(serialNumber, "serialNumber");
        if (!this.storage.contains(this.DEVICE_STORAGE_REF) || (arrayListDeviceListFromString = deviceListFromString(this.storage.retrieve(this.DEVICE_STORAGE_REF))) == null || arrayListDeviceListFromString.isEmpty()) {
            return null;
        }
        for (Pair<String, String> pair : arrayListDeviceListFromString) {
            Intrinsics.checkNotNullExpressionValue(pair, "next(...)");
            Pair<String, String> pair2 = pair;
            if (Intrinsics.areEqual(pair2.getFirst(), serialNumber)) {
                return pair2;
            }
        }
        return null;
    }

    public final boolean storeDevicePin(@NotNull String serialNumber, @NotNull byte[] pinValue) throws AlTranslationComponentException, AlSecurityException {
        Intrinsics.checkNotNullParameter(serialNumber, "serialNumber");
        Intrinsics.checkNotNullParameter(pinValue, "pinValue");
        ArrayList<Pair<String, String>> arrayListDeviceListFromString = deviceListFromString(this.storage.contains(this.DEVICE_STORAGE_REF) ? this.storage.retrieve(this.DEVICE_STORAGE_REF) : "");
        if (arrayListDeviceListFromString.size() >= 20) {
            arrayListDeviceListFromString.remove(CollectionsKt.first(arrayListDeviceListFromString));
        }
        arrayListDeviceListFromString.add(new Pair<>(serialNumber, toHexString(pinValue)));
        this.storage.store(this.DEVICE_STORAGE_REF, deviceListToString(arrayListDeviceListFromString));
        return true;
    }
}
