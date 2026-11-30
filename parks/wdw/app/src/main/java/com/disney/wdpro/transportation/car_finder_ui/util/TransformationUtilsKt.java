package com.disney.wdpro.transportation.car_finder_ui.util;

import android.content.res.Resources;
import android.graphics.Color;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.util.TypedValue;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.ticketsandpasses.utils.TicketsAndPassesStringUtils;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.CarFinderModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.GarageModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.GuestParkingModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.LevelModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.ParkModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.SavedParkInformationModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.SectionModel;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KFunction;
import kotlin.reflect.KParameter;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u000e\u0010\u0005\u001a\u0004\u0018\u00010\u0006*\u0004\u0018\u00010\u0002\u001a\u001a\u0010\u0007\u001a\u00020\b*\u00020\u00022\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000b\u001a&\u0010\f\u001a\u0002H\r\"\u0006\b\u0000\u0010\r\u0018\u0001*\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u000eH\u0086\b¢\u0006\u0002\u0010\u000f\u001a\n\u0010\u0010\u001a\u00020\u000b*\u00020\u0011\u001a\u001a\u0010\f\u001a\u0002H\r\"\u0006\b\u0000\u0010\r\u0018\u0001*\u00020\u0012H\u0086\b¢\u0006\u0002\u0010\u0013\u001a\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u0015*\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u001a\f\u0010\u0019\u001a\u00020\u000b*\u0004\u0018\u00010\u0002\u001a&\u0010\u001a\u001a\u0002H\r\"\n\b\u0000\u0010\r\u0018\u0001*\u00020\u0012*\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u0002H\u0086\b¢\u0006\u0002\u0010\u001c\u001a\u0016\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020 \u001a4\u0010!\u001a\n\u0012\u0004\u0012\u0002H\r\u0018\u00010\u0003\"\u0006\b\u0000\u0010\r\u0018\u0001*\n\u0012\u0004\u0012\u0002H\r\u0018\u00010\u00032\b\u0010\"\u001a\u0004\u0018\u0001H\rH\u0086\b¢\u0006\u0002\u0010#\u001a\u0014\u0010$\u001a\u00020\u0016*\u00020\u00162\b\u0010%\u001a\u0004\u0018\u00010\u0002\u001a&\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003*\u0018\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00030\u0004j\u0002`'\u001a>\u0010(\u001a\u0018\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00030\u0004j\u0002`'*\u0018\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00030\u0004j\u0002`'2\u0006\u0010)\u001a\u00020\u0002\u001a\u0011\u0010*\u001a\u00020\u000b*\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010+\u001a\u0018\u0010,\u001a\u0004\u0018\u00010\u0015*\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0002\u001a\u0018\u0010-\u001a\u0004\u0018\u00010\u0015*\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0002\u001a\n\u0010.\u001a\u00020\u0002*\u00020\u0002*D\u0010\u0000\"\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0003`\u00012*\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00030\u0004j\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0003`\u0001¨\u0006/"}, d2 = {"DlrSectionMap", "Lkotlin/collections/HashMap;", "", "", "Ljava/util/HashMap;", "toHtml", "Landroid/text/Spanned;", "toColoredSpannable", "Landroid/text/SpannableStringBuilder;", "textHighlight", "color", "", "toModel", "T", "", "(Ljava/util/Map;)Ljava/lang/Object;", "toPx", "", "", "(Ljava/lang/Object;)Ljava/lang/Object;", "toSaveParkingModel", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/SavedParkInformationModel;", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkModel;", "guestParkingModel", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GuestParkingModel;", "toColor", "jsonFileToModel", "file", "(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;", "encryptedFileToModel", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderModel;", "decryptionHandler", "Lcom/disney/wdpro/transportation/car_finder_ui/util/DecryptionHandler;", "prepend", "element", "(Ljava/util/List;Ljava/lang/Object;)Ljava/util/List;", "prependPleaseSelectRow", "pleaseSelectText", "toListOfKeys", "Lcom/disney/wdpro/transportation/car_finder_ui/util/DlrSectionMap;", "prependInValueLists", "textToPrepend", "orZero", "(Ljava/lang/Integer;)I", "getDLRSavedParkInformationModel", "getWDWSavedParkInformationModel", "removeLineBreak", "car-locator-ui_release"}, k = 2, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nTransformationUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransformationUtils.kt\ncom/disney/wdpro/transportation/car_finder_ui/util/TransformationUtilsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,208:1\n99#1,5:221\n99#1,5:239\n99#1,5:246\n99#1,5:260\n99#1,5:272\n1285#2,2:209\n1299#2,4:211\n1374#2:215\n1460#2,5:216\n1869#2:228\n1374#2:229\n1460#2,5:230\n1563#2:235\n1634#2,3:236\n1869#2:253\n1374#2:254\n1460#2,5:255\n1870#2:267\n1870#2:268\n37#3,2:226\n37#3,2:244\n37#3,2:251\n37#3,2:265\n216#4,2:269\n216#4:271\n217#4:277\n1#5:278\n*S KotlinDebug\n*F\n+ 1 TransformationUtils.kt\ncom/disney/wdpro/transportation/car_finder_ui/util/TransformationUtilsKt\n*L\n117#1:221,5\n127#1:239,5\n130#1:246,5\n133#1:260,5\n156#1:272,5\n53#1:209,2\n53#1:211,4\n112#1:215\n112#1:216,5\n119#1:228\n120#1:229\n120#1:230,5\n125#1:235\n125#1:236,3\n131#1:253\n133#1:254\n133#1:255,5\n131#1:267\n119#1:268\n117#1:226,2\n127#1:244,2\n130#1:251,2\n133#1:265,2\n142#1:269,2\n156#1:271\n156#1:277\n*E\n"})
public final class TransformationUtilsKt {
    @NotNull
    public static final CarFinderModel encryptedFileToModel(@NotNull String str, @NotNull DecryptionHandler decryptionHandler) {
        byte[] bytes;
        Intrinsics.checkNotNullParameter(str, "file");
        Intrinsics.checkNotNullParameter(decryptionHandler, "decryptionHandler");
        String strDecryptAssetFile = decryptionHandler.decryptAssetFile(str + ".bin");
        if (strDecryptAssetFile != null) {
            Charset charset = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(charset, "UTF_8");
            bytes = strDecryptAssetFile.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        } else {
            bytes = null;
        }
        Object objFromJson = GsonInstrumentation.fromJson(new Gson(), new BufferedReader(new InputStreamReader(new ByteArrayInputStream(bytes))), CarFinderModel.class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        return (CarFinderModel) objFromJson;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0050 A[PHI: r1
  0x0050: PHI (r1v5 java.lang.String) = (r1v3 java.lang.String), (r1v12 java.lang.String) binds: [B:26:0x005a, B:20:0x004c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:37:0x0077  */
    /* JADX WARN: Code duplicated, block: B:38:0x0079  */
    /* JADX WARN: Code duplicated, block: B:41:0x0082  */
    private static final SavedParkInformationModel getDLRSavedParkInformationModel(ParkModel parkModel, GuestParkingModel guestParkingModel) {
        GarageModel garageModel;
        String image;
        String str;
        String str2;
        String title;
        String title2;
        Object next;
        GarageModel garageModel2;
        if (guestParkingModel == null) {
            return null;
        }
        List<GarageModel> garages = parkModel.getGarages();
        if (garages != null) {
            Iterator<T> it = garages.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                garageModel2 = (GarageModel) next;
                if (Intrinsics.areEqual(garageModel2.getId(), guestParkingModel.getLevelId())) {
                    break;
                }
            } while (!Intrinsics.areEqual(garageModel2.getId(), guestParkingModel.getLotId()));
            garageModel = (GarageModel) next;
        } else {
            garageModel = null;
        }
        ParkModel.Type type = parkModel.getType();
        ParkModel.Type type2 = ParkModel.Type.TWO_TIER_PARK;
        if (type == type2) {
            image = parkModel.getLotImage();
            if (image == null) {
                str = "";
            } else {
                str = image;
            }
        } else {
            image = garageModel != null ? garageModel.getImage() : null;
            if (image == null) {
                str = "";
            } else {
                str = image;
            }
        }
        if (parkModel.getType() != type2) {
            if (garageModel != null) {
                title = garageModel.getTitle();
            } else {
                str2 = null;
            }
            if (parkModel.getType() == type2) {
                title2 = null;
            } else {
                title2 = parkModel.getTitle();
            }
            return new SavedParkInformationModel(title2, str2, garageModel != null ? garageModel.getDescription() : null, guestParkingModel.getAisleVal(), guestParkingModel.getSectionVal(), str, parkModel.getGradientColor());
        }
        title = parkModel.getTitle();
        str2 = title;
        if (parkModel.getType() == type2) {
            title2 = null;
        } else {
            title2 = parkModel.getTitle();
        }
        return new SavedParkInformationModel(title2, str2, garageModel != null ? garageModel.getDescription() : null, guestParkingModel.getAisleVal(), guestParkingModel.getSectionVal(), str, parkModel.getGradientColor());
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0050 A[PHI: r1
  0x0050: PHI (r1v5 java.lang.String) = (r1v3 java.lang.String), (r1v16 java.lang.String) binds: [B:26:0x005a, B:20:0x004c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:37:0x0077  */
    /* JADX WARN: Code duplicated, block: B:38:0x0079  */
    /* JADX WARN: Code duplicated, block: B:40:0x0080  */
    /* JADX WARN: Code duplicated, block: B:41:0x0086  */
    /* JADX WARN: Code duplicated, block: B:48:0x009b  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b1 A[SYNTHETIC] */
    private static final SavedParkInformationModel getWDWSavedParkInformationModel(ParkModel parkModel, GuestParkingModel guestParkingModel) {
        GarageModel garageModel;
        String image;
        String str;
        String str2;
        String title;
        String title2;
        String description;
        List<LevelModel> levels;
        Iterator<T> it;
        Object next;
        LevelModel levelModel;
        Object next2;
        GarageModel garageModel2;
        String title3 = null;
        if (guestParkingModel == null) {
            return null;
        }
        List<GarageModel> garages = parkModel.getGarages();
        if (garages != null) {
            Iterator<T> it2 = garages.iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
                garageModel2 = (GarageModel) next2;
                if (Intrinsics.areEqual(garageModel2.getId(), guestParkingModel.getGarageId())) {
                    break;
                }
            } while (!Intrinsics.areEqual(garageModel2.getId(), guestParkingModel.getLotId()));
            garageModel = (GarageModel) next2;
        } else {
            garageModel = null;
        }
        ParkModel.Type type = parkModel.getType();
        ParkModel.Type type2 = ParkModel.Type.TWO_TIER_PARK;
        if (type == type2) {
            image = parkModel.getLotImage();
            if (image == null) {
                str = "";
            } else {
                str = image;
            }
        } else {
            image = garageModel != null ? garageModel.getImage() : null;
            if (image == null) {
                str = "";
            } else {
                str = image;
            }
        }
        if (parkModel.getType() != type2) {
            if (garageModel != null) {
                title = garageModel.getTitle();
            } else {
                str2 = null;
            }
            if (parkModel.getType() == type2) {
                title2 = null;
            } else {
                title2 = parkModel.getTitle();
            }
            if (garageModel != null) {
                description = garageModel.getDescription();
            } else {
                description = null;
            }
            if (garageModel != null && (levels = garageModel.getLevels()) != null) {
                it = levels.iterator();
                do {
                    if (it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.areEqual(((LevelModel) next).getId(), guestParkingModel.getLevelId()));
                levelModel = (LevelModel) next;
                if (levelModel != null) {
                    title3 = levelModel.getTitle();
                }
            }
            return new SavedParkInformationModel(title2, str2, description, title3, guestParkingModel.getRowVal(), str, parkModel.getGradientColor());
        }
        title = parkModel.getTitle();
        str2 = title;
        if (parkModel.getType() == type2) {
            title2 = null;
        } else {
            title2 = parkModel.getTitle();
        }
        if (garageModel != null) {
            description = garageModel.getDescription();
        } else {
            description = null;
        }
        if (garageModel != null) {
            it = levels.iterator();
            do {
                if (it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((LevelModel) next).getId(), guestParkingModel.getLevelId()));
            levelModel = (LevelModel) next;
            if (levelModel != null) {
                title3 = levelModel.getTitle();
            }
        }
        return new SavedParkInformationModel(title2, str2, description, title3, guestParkingModel.getRowVal(), str, parkModel.getGradientColor());
    }

    public static final /* synthetic */ <T> T jsonFileToModel(Object obj, String str) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        Intrinsics.checkNotNullParameter(str, "file");
        h.a aVar = new h.a();
        ClassLoader classLoader = obj.getClass().getClassLoader();
        InputStream resourceAsStream = classLoader != null ? classLoader.getResourceAsStream(str) : null;
        Intrinsics.reifiedOperationMarker(4, "T");
        T t = (T) aVar.decode(resourceAsStream, Object.class);
        Intrinsics.reifiedOperationMarker(1, "T");
        return t;
    }

    public static final int orZero(@Nullable Integer num) {
        if (num == null || num.intValue() < 0) {
            return 0;
        }
        return num.intValue();
    }

    public static final /* synthetic */ <T> List<T> prepend(List<? extends T> list, T t) {
        List<T> mutableList = list != null ? CollectionsKt.toMutableList(list) : null;
        if (t != null && mutableList != null) {
            mutableList.add(0, t);
        }
        return mutableList;
    }

    @NotNull
    public static final HashMap<String, List<String>> prependInValueLists(@NotNull HashMap<String, List<String>> map, @NotNull String str) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(str, "textToPrepend");
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            String key = entry.getKey();
            List<String> value = entry.getValue();
            List<String> mutableList = value != null ? CollectionsKt.toMutableList(value) : null;
            if (mutableList != null) {
                mutableList.add(0, str);
            }
            if (mutableList == null) {
                mutableList = CollectionsKt.emptyList();
            }
            map.replace(key, mutableList);
        }
        return map;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0044  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d2  */
    @NotNull
    public static final ParkModel prependPleaseSelectRow(@NotNull ParkModel parkModel, @Nullable String str) {
        HashMap<String, List<String>> mapPrependInValueLists;
        Collection listOfKeys;
        String[] strArr;
        ArrayList arrayList;
        List<String> listOfKeys2;
        String[] strArr2;
        String[] strArr3;
        ArrayList arrayList2;
        String[] strArr4;
        HashMap<String, List<String>> mapPrependInValueLists2;
        Intrinsics.checkNotNullParameter(parkModel, "<this>");
        String str2 = StringUtilsKt.DELIMITER + str;
        if (parkModel.isDLR()) {
            HashMap<String, List<String>> sectionMap = parkModel.getSectionMap();
            if (sectionMap == null || (mapPrependInValueLists = prependInValueLists(sectionMap, str2)) == null) {
                listOfKeys = null;
            } else {
                listOfKeys = toListOfKeys(mapPrependInValueLists);
            }
        } else {
            List<SectionModel> sections = parkModel.getSections();
            if (sections != null) {
                listOfKeys = new ArrayList();
                Iterator<T> it = sections.iterator();
                while (it.hasNext()) {
                    CollectionsKt.addAll(listOfKeys, ((SectionModel) it.next()).getRows());
                }
            } else {
                listOfKeys = null;
            }
        }
        List mutableList = listOfKeys != null ? CollectionsKt.toMutableList(listOfKeys) : null;
        if (str2 != null && mutableList != null) {
            mutableList.add(0, str2);
        }
        if (mutableList == null || (strArr = (String[]) mutableList.toArray(new String[0])) == null) {
            strArr = new String[0];
        }
        parkModel.setRowsPicker(strArr);
        List<GarageModel> garages = parkModel.getGarages();
        if (garages != null) {
            for (GarageModel garageModel : garages) {
                List<SectionModel> sections2 = garageModel.getSections();
                if (sections2 != null) {
                    arrayList = new ArrayList();
                    Iterator<T> it2 = sections2.iterator();
                    while (it2.hasNext()) {
                        CollectionsKt.addAll(arrayList, ((SectionModel) it2.next()).getRows());
                    }
                } else {
                    arrayList = null;
                }
                if (garageModel.getSectionMap() != null) {
                    HashMap<String, List<String>> sectionMap2 = garageModel.getSectionMap();
                    if (sectionMap2 == null || (mapPrependInValueLists2 = prependInValueLists(sectionMap2, str2)) == null) {
                        listOfKeys2 = null;
                    } else {
                        listOfKeys2 = toListOfKeys(mapPrependInValueLists2);
                    }
                } else {
                    List<LevelModel> levels = garageModel.getLevels();
                    if (levels != null) {
                        List<LevelModel> list = levels;
                        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                        Iterator<T> it3 = list.iterator();
                        while (it3.hasNext()) {
                            arrayList3.add(((LevelModel) it3.next()).getTitle());
                        }
                        listOfKeys2 = arrayList3;
                    } else {
                        listOfKeys2 = null;
                    }
                }
                List mutableList2 = listOfKeys2 != null ? CollectionsKt.toMutableList(listOfKeys2) : null;
                if (str2 != null && mutableList2 != null) {
                    mutableList2.add(0, str2);
                }
                if (mutableList2 == null || (strArr2 = (String[]) mutableList2.toArray(new String[0])) == null) {
                    strArr2 = new String[0];
                }
                garageModel.setLevelsPicker(strArr2);
                List mutableList3 = arrayList != null ? CollectionsKt.toMutableList(arrayList) : null;
                if (str2 != null && mutableList3 != null) {
                    mutableList3.add(0, str2);
                }
                if (mutableList3 == null || (strArr3 = (String[]) mutableList3.toArray(new String[0])) == null) {
                    strArr3 = new String[0];
                }
                garageModel.setRowsPicker(strArr3);
                List<LevelModel> levels2 = garageModel.getLevels();
                if (levels2 != null) {
                    for (LevelModel levelModel : levels2) {
                        List<SectionModel> sections3 = levelModel.getSections();
                        if (sections3 != null) {
                            arrayList2 = new ArrayList();
                            Iterator<T> it4 = sections3.iterator();
                            while (it4.hasNext()) {
                                CollectionsKt.addAll(arrayList2, ((SectionModel) it4.next()).getRows());
                            }
                        } else {
                            arrayList2 = null;
                        }
                        List mutableList4 = arrayList2 != null ? CollectionsKt.toMutableList(arrayList2) : null;
                        if (str2 != null && mutableList4 != null) {
                            mutableList4.add(0, str2);
                        }
                        if (mutableList4 == null || (strArr4 = (String[]) mutableList4.toArray(new String[0])) == null) {
                            strArr4 = new String[0];
                        }
                        levelModel.setRowsPicker(strArr4);
                    }
                }
            }
        }
        return parkModel;
    }

    @NotNull
    public static final String removeLineBreak(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return StringsKt.replace(str, TicketsAndPassesStringUtils.VALID_NEW_LINE, StringUtilsKt.DELIMITER, true);
    }

    public static final int toColor(@Nullable String str) {
        return Color.parseColor("#" + str);
    }

    @NotNull
    public static final SpannableStringBuilder toColoredSpannable(@NotNull String str, @NotNull String str2, int i) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(str2, "textHighlight");
        String lowerCase = str2.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        int iIndexOf$default = StringsKt.indexOf$default(str, lowerCase, 0, false, 6, (Object) null);
        int length = str2.length() + iIndexOf$default;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(i), iIndexOf$default, length, 34);
        spannableStringBuilder.setSpan(new StyleSpan(1), iIndexOf$default, length, 34);
        return spannableStringBuilder;
    }

    @Nullable
    public static final Spanned toHtml(@Nullable String str) {
        if (str != null) {
            return Html.fromHtml(str, 63);
        }
        return null;
    }

    @NotNull
    public static final List<String> toListOfKeys(@NotNull HashMap<String, List<String>> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, List<String>>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getKey());
        }
        final Function2 function2 = new Function2() { // from class: com.disney.wdpro.transportation.car_finder_ui.util.f
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(TransformationUtilsKt.toListOfKeys$lambda$1((String) obj, (String) obj2));
            }
        };
        return CollectionsKt.toList(CollectionsKt.toSortedSet(arrayList, new Comparator() { // from class: com.disney.wdpro.transportation.car_finder_ui.util.g
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return TransformationUtilsKt.toListOfKeys$lambda$2(function2, obj, obj2);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int toListOfKeys$lambda$1(String str, String str2) {
        Intrinsics.checkNotNull(str);
        if (StringsKt.toIntOrNull(str) != null) {
            Intrinsics.checkNotNull(str2);
            if (StringsKt.toIntOrNull(str2) != null) {
                if (Integer.parseInt(str) > Integer.parseInt(str2)) {
                    return 1;
                }
                if (Integer.parseInt(str) < Integer.parseInt(str2)) {
                    return -1;
                }
            }
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int toListOfKeys$lambda$2(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    public static final /* synthetic */ <T> T toModel(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.reifiedOperationMarker(4, "T");
        KFunction kFunction = (KFunction) CollectionsKt.first(Reflection.getOrCreateKotlinClass(Object.class).getConstructors());
        List parameters = kFunction.getParameters();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(parameters, 10)), 16));
        for (T t : parameters) {
            KParameter kParameter = (KParameter) t;
            linkedHashMap.put(t, (String) TuplesKt.to(kParameter, map.get(kParameter.getName())).getSecond());
        }
        return (T) kFunction.callBy(linkedHashMap);
    }

    public static final int toPx(@NotNull Number number) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        return (int) TypedValue.applyDimension(1, number.floatValue(), Resources.getSystem().getDisplayMetrics());
    }

    @Nullable
    public static final SavedParkInformationModel toSaveParkingModel(@NotNull ParkModel parkModel, @Nullable GuestParkingModel guestParkingModel) {
        Intrinsics.checkNotNullParameter(parkModel, "<this>");
        if (guestParkingModel != null) {
            return parkModel.isDLR() ? getDLRSavedParkInformationModel(parkModel, guestParkingModel) : getWDWSavedParkInformationModel(parkModel, guestParkingModel);
        }
        return null;
    }

    public static final /* synthetic */ <T> T toModel(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        String json = GsonInstrumentation.toJson(new Gson(), obj);
        Gson gson = new Gson();
        Intrinsics.needClassReification();
        return (T) GsonInstrumentation.fromJson(gson, json, new TypeToken<T>() { // from class: com.disney.wdpro.transportation.car_finder_ui.util.TransformationUtilsKt.toModel.2
        }.getType());
    }
}
