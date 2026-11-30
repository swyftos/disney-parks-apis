package com.disney.hkdlcore.domain;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.data.repository.DataFileRepository;
import com.disney.hkdlcore.domain.entity.RedemptionLocationPropertyPath;
import com.disney.hkdlcore.domain.entity.UICommonPropertyPath;
import com.disney.hkdlcore.utilities.LocaleUtility;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\nJ\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\f2\u0006\u0010\r\u001a\u00020\bJ\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\f2\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/hkdlcore/domain/TranslationUseCase;", C4Constants.LogDomain.DEFAULT, "dataFileRepository", "Lcom/disney/hkdlcore/data/repository/DataFileRepository;", "<init>", "(Lcom/disney/hkdlcore/data/repository/DataFileRepository;)V", "getGeneralPropertyPaths", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "getGeneralPropertyContent", C4Constants.LogDomain.DEFAULT, "getPropertyContent", C4Constants.LogDomain.DEFAULT, "path", "loadLocalTranslation", "context", "Landroid/content/Context;", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nTranslationUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TranslationUseCase.kt\ncom/disney/hkdlcore/domain/TranslationUseCase\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,128:1\n11561#2:129\n11896#2,3:130\n11561#2:133\n11896#2,3:134\n11561#2:149\n11896#2,3:150\n11561#2:153\n11896#2,3:154\n1563#3:137\n1634#3,3:138\n1869#3,2:141\n1252#3,4:145\n1563#3:157\n1634#3,3:158\n1563#3:161\n1634#3,3:162\n1563#3:165\n1634#3,3:166\n1563#3:169\n1634#3,2:170\n1252#3,4:175\n1636#3:179\n1869#3,2:180\n463#4:143\n413#4:144\n463#4:173\n413#4:174\n1#5:172\n*S KotlinDebug\n*F\n+ 1 TranslationUseCase.kt\ncom/disney/hkdlcore/domain/TranslationUseCase\n*L\n34#1:129\n34#1:130,3\n36#1:133\n36#1:134,3\n89#1:149\n89#1:150,3\n91#1:153\n91#1:154,3\n39#1:137\n39#1:138,3\n44#1:141,2\n77#1:145,4\n96#1:157\n96#1:158,3\n97#1:161\n97#1:162,3\n98#1:165\n98#1:166,3\n99#1:169\n99#1:170,2\n113#1:175,4\n99#1:179\n120#1:180,2\n77#1:143\n77#1:144\n113#1:173\n113#1:174\n*E\n"})
public final class TranslationUseCase {
    public static final int $stable = 8;
    private final DataFileRepository dataFileRepository;

    @Inject
    public TranslationUseCase(DataFileRepository dataFileRepository) {
        Intrinsics.checkNotNullParameter(dataFileRepository, "dataFileRepository");
        this.dataFileRepository = dataFileRepository;
    }

    public final Map<String, String> getGeneralPropertyContent() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        UICommonPropertyPath[] uICommonPropertyPathArrValues = UICommonPropertyPath.values();
        ArrayList arrayList = new ArrayList(uICommonPropertyPathArrValues.length);
        for (UICommonPropertyPath uICommonPropertyPath : uICommonPropertyPathArrValues) {
            arrayList.add(uICommonPropertyPath.getPath());
        }
        List listPlus = CollectionsKt.plus(arrayList, getGeneralPropertyPaths());
        RedemptionLocationPropertyPath[] redemptionLocationPropertyPathArrValues = RedemptionLocationPropertyPath.values();
        ArrayList arrayList2 = new ArrayList(redemptionLocationPropertyPathArrValues.length);
        for (RedemptionLocationPropertyPath redemptionLocationPropertyPath : redemptionLocationPropertyPathArrValues) {
            arrayList2.add(redemptionLocationPropertyPath.getPath());
        }
        List listPlus2 = CollectionsKt.plus(listPlus, arrayList2);
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listPlus2, 10));
        Iterator it = listPlus2.iterator();
        while (it.hasNext()) {
            arrayList3.add(getPropertyContent((String) it.next()));
        }
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            linkedHashMap.putAll((Map) it2.next());
        }
        return linkedHashMap;
    }

    public final List<String> getGeneralPropertyPaths() {
        return CollectionsKt.listOf(new String[]{"/property/hkdlapp-translations/general/property", "/property/entitlement/type/property", "/property/ui-response/error/property", "/property/payment/checkout/property"});
    }

    public final Map<String, String> getPropertyContent(String path) {
        Object obj;
        Map mapEmptyMap;
        Intrinsics.checkNotNullParameter(path, "path");
        try {
            Result.Companion companion = Result.Companion;
            String locale$default = LocaleUtility.getLocale$default(LocaleUtility.INSTANCE, null, 1, null);
            String strRemoveSuffix = StringsKt.removeSuffix(path, ".json");
            String fileByFilePath = this.dataFileRepository.readFileByFilePath(strRemoveSuffix + "_" + locale$default + ".json");
            if (fileByFilePath == null || !StringsKt.isBlank(fileByFilePath)) {
                if (fileByFilePath == null) {
                    fileByFilePath = this.dataFileRepository.getRawFileContent(this.dataFileRepository.formatFileName(strRemoveSuffix + "_" + locale$default));
                }
                Type type = new TypeToken<Map<String, ? extends Map<String, ? extends String>>>() { // from class: com.disney.hkdlcore.domain.TranslationUseCase$getPropertyContent$1$listType$1
                }.getType();
                Gson gsonCreate = new GsonBuilder().create();
                Object objFromJson = gsonCreate == null ? gsonCreate.fromJson(fileByFilePath, type) : GsonInstrumentation.fromJson(gsonCreate, fileByFilePath, type);
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                Map map = (Map) objFromJson;
                LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(map.size()));
                for (Object obj2 : map.entrySet()) {
                    Object key = ((Map.Entry) obj2).getKey();
                    String str = (String) ((Map) ((Map.Entry) obj2).getValue()).get("txt");
                    if (str == null) {
                        str = C4Constants.LogDomain.DEFAULT;
                    }
                    linkedHashMap.put(key, str);
                }
                mapEmptyMap = linkedHashMap;
            } else {
                mapEmptyMap = MapsKt.emptyMap();
            }
            obj = Result.constructor-impl(mapEmptyMap);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Map<String, String> map2 = (Map) (Result.isFailure-impl(obj) ? null : obj);
        return map2 == null ? MapsKt.emptyMap() : map2;
    }

    public final Map<String, String> loadLocalTranslation(Context context) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        String locale$default = LocaleUtility.getLocale$default(LocaleUtility.INSTANCE, null, 1, null);
        UICommonPropertyPath[] uICommonPropertyPathArrValues = UICommonPropertyPath.values();
        ArrayList arrayList = new ArrayList(uICommonPropertyPathArrValues.length);
        for (UICommonPropertyPath uICommonPropertyPath : uICommonPropertyPathArrValues) {
            arrayList.add(uICommonPropertyPath.getPath());
        }
        List listPlus = CollectionsKt.plus(arrayList, getGeneralPropertyPaths());
        RedemptionLocationPropertyPath[] redemptionLocationPropertyPathArrValues = RedemptionLocationPropertyPath.values();
        ArrayList arrayList2 = new ArrayList(redemptionLocationPropertyPathArrValues.length);
        for (RedemptionLocationPropertyPath redemptionLocationPropertyPath : redemptionLocationPropertyPathArrValues) {
            arrayList2.add(redemptionLocationPropertyPath.getPath());
        }
        List listPlus2 = CollectionsKt.plus(listPlus, arrayList2);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List list = listPlus2;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList3.add(StringsKt.replace$default(StringsKt.replace$default((String) it.next(), "/", "_", false, 4, (Object) null), "-", "_", false, 4, (Object) null));
        }
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            arrayList4.add(((String) it2.next()) + "_" + StringsKt.replace$default(locale$default, "-", "_", false, 4, (Object) null));
        }
        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
        Iterator it3 = arrayList4.iterator();
        while (it3.hasNext()) {
            arrayList5.add(Integer.valueOf(context.getResources().getIdentifier((String) it3.next(), "raw", context.getPackageName())));
        }
        ArrayList<Map> arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList5, 10));
        Iterator it4 = arrayList5.iterator();
        while (it4.hasNext()) {
            int iIntValue = ((Number) it4.next()).intValue();
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            try {
                Result.Companion companion = Result.Companion;
                InputStream inputStreamOpenRawResource = context.getResources().openRawResource(iIntValue);
                Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource, "openRawResource(...)");
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpenRawResource, Charsets.UTF_8), 8192);
                try {
                    String text = TextStreamsKt.readText(bufferedReader);
                    CloseableKt.closeFinally(bufferedReader, (Throwable) null);
                    if (StringsKt.isBlank(text)) {
                        objectRef.element = MapsKt.emptyMap();
                    } else {
                        Type type = new TypeToken<Map<String, ? extends Map<String, ? extends String>>>() { // from class: com.disney.hkdlcore.domain.TranslationUseCase$loadLocalTranslation$4$1$listType$1
                        }.getType();
                        Gson gsonCreate = new GsonBuilder().create();
                        Object objFromJson = gsonCreate == null ? gsonCreate.fromJson(text, type) : GsonInstrumentation.fromJson(gsonCreate, text, type);
                        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                        Map map = (Map) objFromJson;
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(map.size()));
                        for (Object obj2 : map.entrySet()) {
                            Object key = ((Map.Entry) obj2).getKey();
                            String str = (String) ((Map) ((Map.Entry) obj2).getValue()).get("txt");
                            if (str == null) {
                                str = C4Constants.LogDomain.DEFAULT;
                            }
                            linkedHashMap2.put(key, str);
                        }
                        objectRef.element = linkedHashMap2;
                    }
                    obj = Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(bufferedReader, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th3));
            }
            Throwable th4 = Result.exceptionOrNull-impl(obj);
            if (th4 != null) {
                th4.getLocalizedMessage();
            }
            arrayList6.add((Map) objectRef.element);
        }
        for (Map map2 : arrayList6) {
            if (map2 != null) {
                linkedHashMap.putAll(map2);
            }
        }
        return linkedHashMap;
    }
}
