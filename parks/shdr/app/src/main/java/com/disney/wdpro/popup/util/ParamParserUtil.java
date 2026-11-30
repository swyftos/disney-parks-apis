package com.disney.wdpro.popup.util;

import com.disney.wdpro.popup.model.BaseBean;
import com.disney.wdpro.popup.model.CampaignInfo;
import com.disney.wdpro.popup.model.FifthTemplateBean;
import com.disney.wdpro.popup.model.FirstTemplateBean;
import com.disney.wdpro.popup.model.FourTemplateBean;
import com.disney.wdpro.popup.model.ItemBean;
import com.disney.wdpro.popup.model.SecondTemplateBean;
import com.disney.wdpro.popup.model.TempParam;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ParamParserUtil {
    public static final ParamParserUtil INSTANCE = new ParamParserUtil();

    private ParamParserUtil() {
    }

    private static final int convertToFirst$getPreIndex(Ref$ObjectRef ref$ObjectRef, String str) {
        String[] strArr = (String[]) ref$ObjectRef.element;
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            String str2 = strArr[i];
            if (str != null && StringsKt.startsWith$default(str, str2, false, 2, (Object) null)) {
                return i;
            }
        }
        return -1;
    }

    private final void fillExtProperties(CampaignInfo campaignInfo, BaseBean baseBean) {
        baseBean.setPlanId(campaignInfo.getPlanId());
        baseBean.setSuccess(campaignInfo.isSuccess());
        baseBean.setFailReason(campaignInfo.getFailReason());
    }

    public final Map convertStringToMap(String str) {
        if (str == null) {
            return null;
        }
        List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{"\n"}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSplit$default) {
            String str2 = (String) obj;
            if (!StringsKt.isBlank(str2) && StringsKt.contains$default((CharSequence) str2, (CharSequence) "=", false, 2, (Object) null)) {
                arrayList.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList, 10)), 16));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            List listSplit$default2 = StringsKt.split$default((CharSequence) it.next(), new String[]{"="}, false, 0, 6, (Object) null);
            Pair pair = TuplesKt.to((String) listSplit$default2.get(0), (String) listSplit$default2.get(1));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final BaseBean convertToBaseBean(CampaignInfo campaignInfo, TempParam[] tempParams) {
        Intrinsics.checkNotNullParameter(campaignInfo, "campaignInfo");
        Intrinsics.checkNotNullParameter(tempParams, "tempParams");
        BaseBean baseBean = new BaseBean();
        fillExtProperties(campaignInfo, baseBean);
        for (TempParam tempParam : tempParams) {
            String name = tempParam.getName();
            switch (name.hashCode()) {
                case -2085511294:
                    if (name.equals("closeEvent")) {
                        baseBean.setCloseEvent(tempParam.getValue());
                    }
                    break;
                case -1596971275:
                    if (name.equals("viewEvent")) {
                        baseBean.setViewEvent(tempParam.getValue());
                    }
                    break;
                case -1321546630:
                    if (name.equals("template")) {
                        baseBean.setTemplate(tempParam.getValue());
                    }
                    break;
                case -421383861:
                    if (name.equals("closeProperties")) {
                        baseBean.setCloseProperties(convertStringToMap(tempParam.getValue()));
                    }
                    break;
                case 3355:
                    if (name.equals("id")) {
                        baseBean.setId(tempParam.getValue());
                    }
                    break;
                case 1136248910:
                    if (name.equals("displayDelayTime")) {
                        try {
                            baseBean.setDisplayDelayTime(Integer.parseInt(tempParam.getValue()));
                        } catch (NumberFormatException e) {
                            e.printStackTrace();
                        }
                    }
                    break;
                case 1862097336:
                    if (name.equals("viewProperties")) {
                        baseBean.setViewProperties(convertStringToMap(tempParam.getValue()));
                    }
                    break;
            }
        }
        return baseBean;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final FifthTemplateBean convertToFifth(CampaignInfo campaignInfo, TempParam[] tempParams) {
        Intrinsics.checkNotNullParameter(campaignInfo, "campaignInfo");
        Intrinsics.checkNotNullParameter(tempParams, "tempParams");
        FifthTemplateBean fifthTemplateBean = new FifthTemplateBean();
        fillExtProperties(campaignInfo, fifthTemplateBean);
        for (TempParam tempParam : tempParams) {
            String name = tempParam.getName();
            switch (name.hashCode()) {
                case -1596971275:
                    if (name.equals("viewEvent") && tempParam.getValue().length() > 0) {
                        fifthTemplateBean.setViewEvent(tempParam.getValue());
                    }
                    break;
                case -1321546630:
                    if (name.equals("template")) {
                        fifthTemplateBean.setTemplate(tempParam.getValue());
                    }
                    break;
                case 3355:
                    if (name.equals("id")) {
                        fifthTemplateBean.setId(tempParam.getValue());
                    }
                    break;
                case 629233382:
                    if (name.equals("deeplink")) {
                        fifthTemplateBean.setDeeplink(tempParam.getValue());
                    }
                    break;
                case 1136248910:
                    if (name.equals("displayDelayTime")) {
                        try {
                            fifthTemplateBean.setDisplayDelayTime(Integer.parseInt(tempParam.getValue()));
                        } catch (NumberFormatException e) {
                            e.printStackTrace();
                        }
                    }
                    break;
                case 1862097336:
                    if (name.equals("viewProperties")) {
                        fifthTemplateBean.setViewProperties(convertStringToMap(tempParam.getValue()));
                    }
                    break;
            }
        }
        return fifthTemplateBean;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:101:0x021b  */
    /* JADX WARN: Code duplicated, block: B:102:0x0223  */
    /* JADX WARN: Code duplicated, block: B:105:0x022d  */
    /* JADX WARN: Code duplicated, block: B:106:0x0239  */
    /* JADX WARN: Code duplicated, block: B:109:0x0243  */
    /* JADX WARN: Code duplicated, block: B:110:0x024b  */
    /* JADX WARN: Code duplicated, block: B:113:0x0255  */
    /* JADX WARN: Code duplicated, block: B:114:0x0261  */
    /* JADX WARN: Code duplicated, block: B:117:0x026b  */
    /* JADX WARN: Code duplicated, block: B:152:0x027a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:165:0x027a A[DONT_GENERATE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:0x027a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:0x027a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:0x027a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:0x027a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:0x027a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:171:0x027a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:0x027a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:173:0x027a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x019a  */
    /* JADX WARN: Code duplicated, block: B:78:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:80:0x01bf A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:82:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:86:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:89:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:90:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:93:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:94:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:97:0x0208  */
    /* JADX WARN: Code duplicated, block: B:98:0x0211  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final FirstTemplateBean convertToFirst(CampaignInfo campaignInfo, TempParam[] tempParams) {
        int iConvertToFirst$getPreIndex;
        String strSubstring;
        ItemBean itemBean;
        Intrinsics.checkNotNullParameter(campaignInfo, "campaignInfo");
        Intrinsics.checkNotNullParameter(tempParams, "tempParams");
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = new String[]{"first", "second", "third", "fourth", "fifth"};
        FirstTemplateBean firstTemplateBean = new FirstTemplateBean();
        fillExtProperties(campaignInfo, firstTemplateBean);
        int length = ((Object[]) ref$ObjectRef.element).length;
        ItemBean[] itemBeanArr = new ItemBean[length];
        for (int i = 0; i < length; i++) {
            itemBeanArr[i] = new ItemBean();
        }
        for (TempParam tempParam : tempParams) {
            String name = tempParam.getName();
            switch (name.hashCode()) {
                case -2085511294:
                    if (!name.equals("closeEvent")) {
                        iConvertToFirst$getPreIndex = convertToFirst$getPreIndex(ref$ObjectRef, tempParam.getName());
                        if (iConvertToFirst$getPreIndex == -1) {
                            break;
                        } else {
                            strSubstring = tempParam.getName().substring(((String[]) ref$ObjectRef.element)[iConvertToFirst$getPreIndex].length());
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            if (iConvertToFirst$getPreIndex >= 0 || iConvertToFirst$getPreIndex >= length) {
                                ItemBean itemBean2 = new ItemBean();
                                itemBeanArr[iConvertToFirst$getPreIndex] = itemBean2;
                                itemBean = itemBean2;
                            } else {
                                itemBean = itemBeanArr[iConvertToFirst$getPreIndex];
                            }
                            switch (strSubstring.hashCode()) {
                                case -2094794834:
                                    if (strSubstring.equals("ItemId")) {
                                        itemBean.setId(tempParam.getValue());
                                    }
                                    break;
                                case -1401618136:
                                    if (strSubstring.equals("ItemClickProperties")) {
                                        itemBean.setClickProperties(convertStringToMap(tempParam.getValue()));
                                    }
                                    break;
                                case -157724184:
                                    if (strSubstring.equals("ItemImage")) {
                                        itemBean.setImage(tempParam.getValue());
                                    }
                                    break;
                                case 248446923:
                                    if (strSubstring.equals("ItemViewProperties")) {
                                        itemBean.setViewProperties(convertStringToMap(tempParam.getValue()));
                                    }
                                    break;
                                case 824809861:
                                    if (strSubstring.equals("ItemClickEvent")) {
                                        itemBean.setClickEvent(tempParam.getValue());
                                    }
                                    break;
                                case 1253832774:
                                    if (strSubstring.equals("ItemImageAccessibility")) {
                                        itemBean.setImageAcc(tempParam.getValue());
                                    }
                                    break;
                                case 1421985593:
                                    if (strSubstring.equals("ItemDeeplink")) {
                                        itemBean.setDeepLink(tempParam.getValue());
                                    }
                                    break;
                                case 1503510786:
                                    if (strSubstring.equals("ItemViewEvent")) {
                                        itemBean.setViewEvent(tempParam.getValue());
                                    }
                                    break;
                            }
                        }
                    } else {
                        firstTemplateBean.setCloseEvent(tempParam.getValue());
                        break;
                    }
                    break;
                case -1596971275:
                    if (!name.equals("viewEvent")) {
                        iConvertToFirst$getPreIndex = convertToFirst$getPreIndex(ref$ObjectRef, tempParam.getName());
                        if (iConvertToFirst$getPreIndex == -1) {
                            break;
                        } else {
                            strSubstring = tempParam.getName().substring(((String[]) ref$ObjectRef.element)[iConvertToFirst$getPreIndex].length());
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            if (iConvertToFirst$getPreIndex >= 0) {
                                ItemBean itemBean3 = new ItemBean();
                                itemBeanArr[iConvertToFirst$getPreIndex] = itemBean3;
                                itemBean = itemBean3;
                            } else {
                                ItemBean itemBean4 = new ItemBean();
                                itemBeanArr[iConvertToFirst$getPreIndex] = itemBean4;
                                itemBean = itemBean4;
                            }
                            switch (strSubstring.hashCode()) {
                                case -2094794834:
                                    if (strSubstring.equals("ItemId")) {
                                        itemBean.setId(tempParam.getValue());
                                    }
                                    break;
                                case -1401618136:
                                    if (strSubstring.equals("ItemClickProperties")) {
                                        itemBean.setClickProperties(convertStringToMap(tempParam.getValue()));
                                    }
                                    break;
                                case -157724184:
                                    if (strSubstring.equals("ItemImage")) {
                                        itemBean.setImage(tempParam.getValue());
                                    }
                                    break;
                                case 248446923:
                                    if (strSubstring.equals("ItemViewProperties")) {
                                        itemBean.setViewProperties(convertStringToMap(tempParam.getValue()));
                                    }
                                    break;
                                case 824809861:
                                    if (strSubstring.equals("ItemClickEvent")) {
                                        itemBean.setClickEvent(tempParam.getValue());
                                    }
                                    break;
                                case 1253832774:
                                    if (strSubstring.equals("ItemImageAccessibility")) {
                                        itemBean.setImageAcc(tempParam.getValue());
                                    }
                                    break;
                                case 1421985593:
                                    if (strSubstring.equals("ItemDeeplink")) {
                                        itemBean.setDeepLink(tempParam.getValue());
                                    }
                                    break;
                                case 1503510786:
                                    if (strSubstring.equals("ItemViewEvent")) {
                                        itemBean.setViewEvent(tempParam.getValue());
                                    }
                                    break;
                            }
                        }
                    } else {
                        firstTemplateBean.setViewEvent(tempParam.getValue());
                        break;
                    }
                    break;
                case -1455335568:
                    if (!name.equals("imageRatio")) {
                        iConvertToFirst$getPreIndex = convertToFirst$getPreIndex(ref$ObjectRef, tempParam.getName());
                        if (iConvertToFirst$getPreIndex == -1) {
                            break;
                        } else {
                            strSubstring = tempParam.getName().substring(((String[]) ref$ObjectRef.element)[iConvertToFirst$getPreIndex].length());
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            if (iConvertToFirst$getPreIndex >= 0) {
                                ItemBean itemBean5 = new ItemBean();
                                itemBeanArr[iConvertToFirst$getPreIndex] = itemBean5;
                                itemBean = itemBean5;
                            } else {
                                ItemBean itemBean6 = new ItemBean();
                                itemBeanArr[iConvertToFirst$getPreIndex] = itemBean6;
                                itemBean = itemBean6;
                            }
                            switch (strSubstring.hashCode()) {
                                case -2094794834:
                                    if (strSubstring.equals("ItemId")) {
                                        itemBean.setId(tempParam.getValue());
                                    }
                                    break;
                                case -1401618136:
                                    if (strSubstring.equals("ItemClickProperties")) {
                                        itemBean.setClickProperties(convertStringToMap(tempParam.getValue()));
                                    }
                                    break;
                                case -157724184:
                                    if (strSubstring.equals("ItemImage")) {
                                        itemBean.setImage(tempParam.getValue());
                                    }
                                    break;
                                case 248446923:
                                    if (strSubstring.equals("ItemViewProperties")) {
                                        itemBean.setViewProperties(convertStringToMap(tempParam.getValue()));
                                    }
                                    break;
                                case 824809861:
                                    if (strSubstring.equals("ItemClickEvent")) {
                                        itemBean.setClickEvent(tempParam.getValue());
                                    }
                                    break;
                                case 1253832774:
                                    if (strSubstring.equals("ItemImageAccessibility")) {
                                        itemBean.setImageAcc(tempParam.getValue());
                                    }
                                    break;
                                case 1421985593:
                                    if (strSubstring.equals("ItemDeeplink")) {
                                        itemBean.setDeepLink(tempParam.getValue());
                                    }
                                    break;
                                case 1503510786:
                                    if (strSubstring.equals("ItemViewEvent")) {
                                        itemBean.setViewEvent(tempParam.getValue());
                                    }
                                    break;
                            }
                        }
                    } else {
                        try {
                            firstTemplateBean.setImageRatio(Float.parseFloat(tempParam.getValue()));
                        } catch (NumberFormatException e) {
                            e.printStackTrace();
                        }
                        break;
                    }
                    break;
                case -1379482983:
                    if (!name.equals("maskLayerAlpha")) {
                        iConvertToFirst$getPreIndex = convertToFirst$getPreIndex(ref$ObjectRef, tempParam.getName());
                        if (iConvertToFirst$getPreIndex == -1) {
                            break;
                        } else {
                            strSubstring = tempParam.getName().substring(((String[]) ref$ObjectRef.element)[iConvertToFirst$getPreIndex].length());
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            if (iConvertToFirst$getPreIndex >= 0) {
                                ItemBean itemBean7 = new ItemBean();
                                itemBeanArr[iConvertToFirst$getPreIndex] = itemBean7;
                                itemBean = itemBean7;
                            } else {
                                ItemBean itemBean8 = new ItemBean();
                                itemBeanArr[iConvertToFirst$getPreIndex] = itemBean8;
                                itemBean = itemBean8;
                            }
                            switch (strSubstring.hashCode()) {
                                case -2094794834:
                                    if (strSubstring.equals("ItemId")) {
                                        itemBean.setId(tempParam.getValue());
                                    }
                                    break;
                                case -1401618136:
                                    if (strSubstring.equals("ItemClickProperties")) {
                                        itemBean.setClickProperties(convertStringToMap(tempParam.getValue()));
                                    }
                                    break;
                                case -157724184:
                                    if (strSubstring.equals("ItemImage")) {
                                        itemBean.setImage(tempParam.getValue());
                                    }
                                    break;
                                case 248446923:
                                    if (strSubstring.equals("ItemViewProperties")) {
                                        itemBean.setViewProperties(convertStringToMap(tempParam.getValue()));
                                    }
                                    break;
                                case 824809861:
                                    if (strSubstring.equals("ItemClickEvent")) {
                                        itemBean.setClickEvent(tempParam.getValue());
                                    }
                                    break;
                                case 1253832774:
                                    if (strSubstring.equals("ItemImageAccessibility")) {
                                        itemBean.setImageAcc(tempParam.getValue());
                                    }
                                    break;
                                case 1421985593:
                                    if (strSubstring.equals("ItemDeeplink")) {
                                        itemBean.setDeepLink(tempParam.getValue());
                                    }
                                    break;
                                case 1503510786:
                                    if (strSubstring.equals("ItemViewEvent")) {
                                        itemBean.setViewEvent(tempParam.getValue());
                                    }
                                    break;
                            }
                        }
                    } else {
                        try {
                            firstTemplateBean.setMaskLayerAlpha(Float.parseFloat(tempParam.getValue()));
                        } catch (NumberFormatException e2) {
                            e2.printStackTrace();
                        }
                        break;
                    }
                    break;
                case -1321546630:
                    if (!name.equals("template")) {
                        iConvertToFirst$getPreIndex = convertToFirst$getPreIndex(ref$ObjectRef, tempParam.getName());
                        if (iConvertToFirst$getPreIndex == -1) {
                            break;
                        } else {
                            strSubstring = tempParam.getName().substring(((String[]) ref$ObjectRef.element)[iConvertToFirst$getPreIndex].length());
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            if (iConvertToFirst$getPreIndex >= 0) {
                                ItemBean itemBean9 = new ItemBean();
                                itemBeanArr[iConvertToFirst$getPreIndex] = itemBean9;
                                itemBean = itemBean9;
                            } else {
                                ItemBean itemBean10 = new ItemBean();
                                itemBeanArr[iConvertToFirst$getPreIndex] = itemBean10;
                                itemBean = itemBean10;
                            }
                            switch (strSubstring.hashCode()) {
                                case -2094794834:
                                    if (strSubstring.equals("ItemId")) {
                                        itemBean.setId(tempParam.getValue());
                                    }
                                    break;
                                case -1401618136:
                                    if (strSubstring.equals("ItemClickProperties")) {
                                        itemBean.setClickProperties(convertStringToMap(tempParam.getValue()));
                                    }
                                    break;
                                case -157724184:
                                    if (strSubstring.equals("ItemImage")) {
                                        itemBean.setImage(tempParam.getValue());
                                    }
                                    break;
                                case 248446923:
                                    if (strSubstring.equals("ItemViewProperties")) {
                                        itemBean.setViewProperties(convertStringToMap(tempParam.getValue()));
                                    }
                                    break;
                                case 824809861:
                                    if (strSubstring.equals("ItemClickEvent")) {
                                        itemBean.setClickEvent(tempParam.getValue());
                                    }
                                    break;
                                case 1253832774:
                                    if (strSubstring.equals("ItemImageAccessibility")) {
                                        itemBean.setImageAcc(tempParam.getValue());
                                    }
                                    break;
                                case 1421985593:
                                    if (strSubstring.equals("ItemDeeplink")) {
                                        itemBean.setDeepLink(tempParam.getValue());
                                    }
                                    break;
                                case 1503510786:
                                    if (strSubstring.equals("ItemViewEvent")) {
                                        itemBean.setViewEvent(tempParam.getValue());
                                    }
                                    break;
                            }
                        }
                    } else {
                        firstTemplateBean.setTemplate(tempParam.getValue());
                        break;
                    }
                    break;
                case -421383861:
                    if (!name.equals("closeProperties")) {
                        iConvertToFirst$getPreIndex = convertToFirst$getPreIndex(ref$ObjectRef, tempParam.getName());
                        if (iConvertToFirst$getPreIndex == -1) {
                            break;
                        } else {
                            strSubstring = tempParam.getName().substring(((String[]) ref$ObjectRef.element)[iConvertToFirst$getPreIndex].length());
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            if (iConvertToFirst$getPreIndex >= 0) {
                                ItemBean itemBean11 = new ItemBean();
                                itemBeanArr[iConvertToFirst$getPreIndex] = itemBean11;
                                itemBean = itemBean11;
                            } else {
                                ItemBean itemBean12 = new ItemBean();
                                itemBeanArr[iConvertToFirst$getPreIndex] = itemBean12;
                                itemBean = itemBean12;
                            }
                            switch (strSubstring.hashCode()) {
                                case -2094794834:
                                    if (strSubstring.equals("ItemId")) {
                                        itemBean.setId(tempParam.getValue());
                                    }
                                    break;
                                case -1401618136:
                                    if (strSubstring.equals("ItemClickProperties")) {
                                        itemBean.setClickProperties(convertStringToMap(tempParam.getValue()));
                                    }
                                    break;
                                case -157724184:
                                    if (strSubstring.equals("ItemImage")) {
                                        itemBean.setImage(tempParam.getValue());
                                    }
                                    break;
                                case 248446923:
                                    if (strSubstring.equals("ItemViewProperties")) {
                                        itemBean.setViewProperties(convertStringToMap(tempParam.getValue()));
                                    }
                                    break;
                                case 824809861:
                                    if (strSubstring.equals("ItemClickEvent")) {
                                        itemBean.setClickEvent(tempParam.getValue());
                                    }
                                    break;
                                case 1253832774:
                                    if (strSubstring.equals("ItemImageAccessibility")) {
                                        itemBean.setImageAcc(tempParam.getValue());
                                    }
                                    break;
                                case 1421985593:
                                    if (strSubstring.equals("ItemDeeplink")) {
                                        itemBean.setDeepLink(tempParam.getValue());
                                    }
                                    break;
                                case 1503510786:
                                    if (strSubstring.equals("ItemViewEvent")) {
                                        itemBean.setViewEvent(tempParam.getValue());
                                    }
                                    break;
                            }
                        }
                    } else {
                        firstTemplateBean.setCloseProperties(convertStringToMap(tempParam.getValue()));
                        break;
                    }
                    break;
                case 3355:
                    if (!name.equals("id")) {
                        iConvertToFirst$getPreIndex = convertToFirst$getPreIndex(ref$ObjectRef, tempParam.getName());
                        if (iConvertToFirst$getPreIndex == -1) {
                            break;
                        } else {
                            strSubstring = tempParam.getName().substring(((String[]) ref$ObjectRef.element)[iConvertToFirst$getPreIndex].length());
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            if (iConvertToFirst$getPreIndex >= 0) {
                                ItemBean itemBean13 = new ItemBean();
                                itemBeanArr[iConvertToFirst$getPreIndex] = itemBean13;
                                itemBean = itemBean13;
                            } else {
                                ItemBean itemBean14 = new ItemBean();
                                itemBeanArr[iConvertToFirst$getPreIndex] = itemBean14;
                                itemBean = itemBean14;
                            }
                            switch (strSubstring.hashCode()) {
                                case -2094794834:
                                    if (strSubstring.equals("ItemId")) {
                                        itemBean.setId(tempParam.getValue());
                                    }
                                    break;
                                case -1401618136:
                                    if (strSubstring.equals("ItemClickProperties")) {
                                        itemBean.setClickProperties(convertStringToMap(tempParam.getValue()));
                                    }
                                    break;
                                case -157724184:
                                    if (strSubstring.equals("ItemImage")) {
                                        itemBean.setImage(tempParam.getValue());
                                    }
                                    break;
                                case 248446923:
                                    if (strSubstring.equals("ItemViewProperties")) {
                                        itemBean.setViewProperties(convertStringToMap(tempParam.getValue()));
                                    }
                                    break;
                                case 824809861:
                                    if (strSubstring.equals("ItemClickEvent")) {
                                        itemBean.setClickEvent(tempParam.getValue());
                                    }
                                    break;
                                case 1253832774:
                                    if (strSubstring.equals("ItemImageAccessibility")) {
                                        itemBean.setImageAcc(tempParam.getValue());
                                    }
                                    break;
                                case 1421985593:
                                    if (strSubstring.equals("ItemDeeplink")) {
                                        itemBean.setDeepLink(tempParam.getValue());
                                    }
                                    break;
                                case 1503510786:
                                    if (strSubstring.equals("ItemViewEvent")) {
                                        itemBean.setViewEvent(tempParam.getValue());
                                    }
                                    break;
                            }
                        }
                    } else {
                        firstTemplateBean.setId(tempParam.getValue());
                        break;
                    }
                    break;
                case 990554771:
                    if (!name.equals("closeButtonPosition")) {
                        iConvertToFirst$getPreIndex = convertToFirst$getPreIndex(ref$ObjectRef, tempParam.getName());
                        if (iConvertToFirst$getPreIndex == -1) {
                            break;
                        } else {
                            strSubstring = tempParam.getName().substring(((String[]) ref$ObjectRef.element)[iConvertToFirst$getPreIndex].length());
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            if (iConvertToFirst$getPreIndex >= 0) {
                                ItemBean itemBean15 = new ItemBean();
                                itemBeanArr[iConvertToFirst$getPreIndex] = itemBean15;
                                itemBean = itemBean15;
                            } else {
                                ItemBean itemBean16 = new ItemBean();
                                itemBeanArr[iConvertToFirst$getPreIndex] = itemBean16;
                                itemBean = itemBean16;
                            }
                            switch (strSubstring.hashCode()) {
                                case -2094794834:
                                    if (strSubstring.equals("ItemId")) {
                                        itemBean.setId(tempParam.getValue());
                                    }
                                    break;
                                case -1401618136:
                                    if (strSubstring.equals("ItemClickProperties")) {
                                        itemBean.setClickProperties(convertStringToMap(tempParam.getValue()));
                                    }
                                    break;
                                case -157724184:
                                    if (strSubstring.equals("ItemImage")) {
                                        itemBean.setImage(tempParam.getValue());
                                    }
                                    break;
                                case 248446923:
                                    if (strSubstring.equals("ItemViewProperties")) {
                                        itemBean.setViewProperties(convertStringToMap(tempParam.getValue()));
                                    }
                                    break;
                                case 824809861:
                                    if (strSubstring.equals("ItemClickEvent")) {
                                        itemBean.setClickEvent(tempParam.getValue());
                                    }
                                    break;
                                case 1253832774:
                                    if (strSubstring.equals("ItemImageAccessibility")) {
                                        itemBean.setImageAcc(tempParam.getValue());
                                    }
                                    break;
                                case 1421985593:
                                    if (strSubstring.equals("ItemDeeplink")) {
                                        itemBean.setDeepLink(tempParam.getValue());
                                    }
                                    break;
                                case 1503510786:
                                    if (strSubstring.equals("ItemViewEvent")) {
                                        itemBean.setViewEvent(tempParam.getValue());
                                    }
                                    break;
                            }
                        }
                    } else {
                        firstTemplateBean.setCloseButtonPosition(tempParam.getValue());
                        break;
                    }
                    break;
                case 1136248910:
                    if (!name.equals("displayDelayTime")) {
                        iConvertToFirst$getPreIndex = convertToFirst$getPreIndex(ref$ObjectRef, tempParam.getName());
                        if (iConvertToFirst$getPreIndex == -1) {
                            break;
                        } else {
                            strSubstring = tempParam.getName().substring(((String[]) ref$ObjectRef.element)[iConvertToFirst$getPreIndex].length());
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            if (iConvertToFirst$getPreIndex >= 0) {
                                ItemBean itemBean17 = new ItemBean();
                                itemBeanArr[iConvertToFirst$getPreIndex] = itemBean17;
                                itemBean = itemBean17;
                            } else {
                                ItemBean itemBean18 = new ItemBean();
                                itemBeanArr[iConvertToFirst$getPreIndex] = itemBean18;
                                itemBean = itemBean18;
                            }
                            switch (strSubstring.hashCode()) {
                                case -2094794834:
                                    if (strSubstring.equals("ItemId")) {
                                        itemBean.setId(tempParam.getValue());
                                    }
                                    break;
                                case -1401618136:
                                    if (strSubstring.equals("ItemClickProperties")) {
                                        itemBean.setClickProperties(convertStringToMap(tempParam.getValue()));
                                    }
                                    break;
                                case -157724184:
                                    if (strSubstring.equals("ItemImage")) {
                                        itemBean.setImage(tempParam.getValue());
                                    }
                                    break;
                                case 248446923:
                                    if (strSubstring.equals("ItemViewProperties")) {
                                        itemBean.setViewProperties(convertStringToMap(tempParam.getValue()));
                                    }
                                    break;
                                case 824809861:
                                    if (strSubstring.equals("ItemClickEvent")) {
                                        itemBean.setClickEvent(tempParam.getValue());
                                    }
                                    break;
                                case 1253832774:
                                    if (strSubstring.equals("ItemImageAccessibility")) {
                                        itemBean.setImageAcc(tempParam.getValue());
                                    }
                                    break;
                                case 1421985593:
                                    if (strSubstring.equals("ItemDeeplink")) {
                                        itemBean.setDeepLink(tempParam.getValue());
                                    }
                                    break;
                                case 1503510786:
                                    if (strSubstring.equals("ItemViewEvent")) {
                                        itemBean.setViewEvent(tempParam.getValue());
                                    }
                                    break;
                            }
                        }
                    } else {
                        try {
                            firstTemplateBean.setDisplayDelayTime(Integer.parseInt(tempParam.getValue()));
                        } catch (NumberFormatException e3) {
                            e3.printStackTrace();
                        }
                        break;
                    }
                    break;
                case 1273336940:
                    if (!name.equals("closeAnimation")) {
                        iConvertToFirst$getPreIndex = convertToFirst$getPreIndex(ref$ObjectRef, tempParam.getName());
                        if (iConvertToFirst$getPreIndex == -1) {
                            break;
                        } else {
                            strSubstring = tempParam.getName().substring(((String[]) ref$ObjectRef.element)[iConvertToFirst$getPreIndex].length());
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            if (iConvertToFirst$getPreIndex >= 0) {
                                ItemBean itemBean19 = new ItemBean();
                                itemBeanArr[iConvertToFirst$getPreIndex] = itemBean19;
                                itemBean = itemBean19;
                            } else {
                                ItemBean itemBean110 = new ItemBean();
                                itemBeanArr[iConvertToFirst$getPreIndex] = itemBean110;
                                itemBean = itemBean110;
                            }
                            switch (strSubstring.hashCode()) {
                                case -2094794834:
                                    if (strSubstring.equals("ItemId")) {
                                        itemBean.setId(tempParam.getValue());
                                    }
                                    break;
                                case -1401618136:
                                    if (strSubstring.equals("ItemClickProperties")) {
                                        itemBean.setClickProperties(convertStringToMap(tempParam.getValue()));
                                    }
                                    break;
                                case -157724184:
                                    if (strSubstring.equals("ItemImage")) {
                                        itemBean.setImage(tempParam.getValue());
                                    }
                                    break;
                                case 248446923:
                                    if (strSubstring.equals("ItemViewProperties")) {
                                        itemBean.setViewProperties(convertStringToMap(tempParam.getValue()));
                                    }
                                    break;
                                case 824809861:
                                    if (strSubstring.equals("ItemClickEvent")) {
                                        itemBean.setClickEvent(tempParam.getValue());
                                    }
                                    break;
                                case 1253832774:
                                    if (strSubstring.equals("ItemImageAccessibility")) {
                                        itemBean.setImageAcc(tempParam.getValue());
                                    }
                                    break;
                                case 1421985593:
                                    if (strSubstring.equals("ItemDeeplink")) {
                                        itemBean.setDeepLink(tempParam.getValue());
                                    }
                                    break;
                                case 1503510786:
                                    if (strSubstring.equals("ItemViewEvent")) {
                                        itemBean.setViewEvent(tempParam.getValue());
                                    }
                                    break;
                            }
                        }
                    } else {
                        firstTemplateBean.setCloseAnimation(Intrinsics.areEqual(tempParam.getValue(), "1"));
                        break;
                    }
                    break;
                case 1507053337:
                    if (!name.equals("closeCountdown")) {
                        iConvertToFirst$getPreIndex = convertToFirst$getPreIndex(ref$ObjectRef, tempParam.getName());
                        if (iConvertToFirst$getPreIndex == -1) {
                            break;
                        } else {
                            strSubstring = tempParam.getName().substring(((String[]) ref$ObjectRef.element)[iConvertToFirst$getPreIndex].length());
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            if (iConvertToFirst$getPreIndex >= 0) {
                                ItemBean itemBean111 = new ItemBean();
                                itemBeanArr[iConvertToFirst$getPreIndex] = itemBean111;
                                itemBean = itemBean111;
                            } else {
                                ItemBean itemBean112 = new ItemBean();
                                itemBeanArr[iConvertToFirst$getPreIndex] = itemBean112;
                                itemBean = itemBean112;
                            }
                            switch (strSubstring.hashCode()) {
                                case -2094794834:
                                    if (strSubstring.equals("ItemId")) {
                                        itemBean.setId(tempParam.getValue());
                                    }
                                    break;
                                case -1401618136:
                                    if (strSubstring.equals("ItemClickProperties")) {
                                        itemBean.setClickProperties(convertStringToMap(tempParam.getValue()));
                                    }
                                    break;
                                case -157724184:
                                    if (strSubstring.equals("ItemImage")) {
                                        itemBean.setImage(tempParam.getValue());
                                    }
                                    break;
                                case 248446923:
                                    if (strSubstring.equals("ItemViewProperties")) {
                                        itemBean.setViewProperties(convertStringToMap(tempParam.getValue()));
                                    }
                                    break;
                                case 824809861:
                                    if (strSubstring.equals("ItemClickEvent")) {
                                        itemBean.setClickEvent(tempParam.getValue());
                                    }
                                    break;
                                case 1253832774:
                                    if (strSubstring.equals("ItemImageAccessibility")) {
                                        itemBean.setImageAcc(tempParam.getValue());
                                    }
                                    break;
                                case 1421985593:
                                    if (strSubstring.equals("ItemDeeplink")) {
                                        itemBean.setDeepLink(tempParam.getValue());
                                    }
                                    break;
                                case 1503510786:
                                    if (strSubstring.equals("ItemViewEvent")) {
                                        itemBean.setViewEvent(tempParam.getValue());
                                    }
                                    break;
                            }
                        }
                    } else {
                        try {
                            firstTemplateBean.setCloseCountDown(Integer.parseInt(tempParam.getValue()));
                        } catch (NumberFormatException e4) {
                            e4.printStackTrace();
                        }
                        break;
                    }
                    break;
                case 1859425293:
                    if (!name.equals("showCloseButton")) {
                        iConvertToFirst$getPreIndex = convertToFirst$getPreIndex(ref$ObjectRef, tempParam.getName());
                        if (iConvertToFirst$getPreIndex == -1) {
                            break;
                        } else {
                            strSubstring = tempParam.getName().substring(((String[]) ref$ObjectRef.element)[iConvertToFirst$getPreIndex].length());
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            if (iConvertToFirst$getPreIndex >= 0) {
                                ItemBean itemBean113 = new ItemBean();
                                itemBeanArr[iConvertToFirst$getPreIndex] = itemBean113;
                                itemBean = itemBean113;
                            } else {
                                ItemBean itemBean114 = new ItemBean();
                                itemBeanArr[iConvertToFirst$getPreIndex] = itemBean114;
                                itemBean = itemBean114;
                            }
                            switch (strSubstring.hashCode()) {
                                case -2094794834:
                                    if (strSubstring.equals("ItemId")) {
                                        itemBean.setId(tempParam.getValue());
                                    }
                                    break;
                                case -1401618136:
                                    if (strSubstring.equals("ItemClickProperties")) {
                                        itemBean.setClickProperties(convertStringToMap(tempParam.getValue()));
                                    }
                                    break;
                                case -157724184:
                                    if (strSubstring.equals("ItemImage")) {
                                        itemBean.setImage(tempParam.getValue());
                                    }
                                    break;
                                case 248446923:
                                    if (strSubstring.equals("ItemViewProperties")) {
                                        itemBean.setViewProperties(convertStringToMap(tempParam.getValue()));
                                    }
                                    break;
                                case 824809861:
                                    if (strSubstring.equals("ItemClickEvent")) {
                                        itemBean.setClickEvent(tempParam.getValue());
                                    }
                                    break;
                                case 1253832774:
                                    if (strSubstring.equals("ItemImageAccessibility")) {
                                        itemBean.setImageAcc(tempParam.getValue());
                                    }
                                    break;
                                case 1421985593:
                                    if (strSubstring.equals("ItemDeeplink")) {
                                        itemBean.setDeepLink(tempParam.getValue());
                                    }
                                    break;
                                case 1503510786:
                                    if (strSubstring.equals("ItemViewEvent")) {
                                        itemBean.setViewEvent(tempParam.getValue());
                                    }
                                    break;
                            }
                        }
                    } else {
                        firstTemplateBean.setShowCloseButton(tempParam.getValue());
                        break;
                    }
                    break;
                case 1862097336:
                    if (!name.equals("viewProperties")) {
                        iConvertToFirst$getPreIndex = convertToFirst$getPreIndex(ref$ObjectRef, tempParam.getName());
                        if (iConvertToFirst$getPreIndex == -1) {
                            break;
                        } else {
                            strSubstring = tempParam.getName().substring(((String[]) ref$ObjectRef.element)[iConvertToFirst$getPreIndex].length());
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            if (iConvertToFirst$getPreIndex >= 0) {
                                ItemBean itemBean115 = new ItemBean();
                                itemBeanArr[iConvertToFirst$getPreIndex] = itemBean115;
                                itemBean = itemBean115;
                            } else {
                                ItemBean itemBean116 = new ItemBean();
                                itemBeanArr[iConvertToFirst$getPreIndex] = itemBean116;
                                itemBean = itemBean116;
                            }
                            switch (strSubstring.hashCode()) {
                                case -2094794834:
                                    if (strSubstring.equals("ItemId")) {
                                        itemBean.setId(tempParam.getValue());
                                    }
                                    break;
                                case -1401618136:
                                    if (strSubstring.equals("ItemClickProperties")) {
                                        itemBean.setClickProperties(convertStringToMap(tempParam.getValue()));
                                    }
                                    break;
                                case -157724184:
                                    if (strSubstring.equals("ItemImage")) {
                                        itemBean.setImage(tempParam.getValue());
                                    }
                                    break;
                                case 248446923:
                                    if (strSubstring.equals("ItemViewProperties")) {
                                        itemBean.setViewProperties(convertStringToMap(tempParam.getValue()));
                                    }
                                    break;
                                case 824809861:
                                    if (strSubstring.equals("ItemClickEvent")) {
                                        itemBean.setClickEvent(tempParam.getValue());
                                    }
                                    break;
                                case 1253832774:
                                    if (strSubstring.equals("ItemImageAccessibility")) {
                                        itemBean.setImageAcc(tempParam.getValue());
                                    }
                                    break;
                                case 1421985593:
                                    if (strSubstring.equals("ItemDeeplink")) {
                                        itemBean.setDeepLink(tempParam.getValue());
                                    }
                                    break;
                                case 1503510786:
                                    if (strSubstring.equals("ItemViewEvent")) {
                                        itemBean.setViewEvent(tempParam.getValue());
                                    }
                                    break;
                            }
                        }
                    } else {
                        firstTemplateBean.setViewProperties(convertStringToMap(tempParam.getValue()));
                        break;
                    }
                    break;
                case 2020982052:
                    if (!name.equals("closeAfterClick")) {
                        iConvertToFirst$getPreIndex = convertToFirst$getPreIndex(ref$ObjectRef, tempParam.getName());
                        if (iConvertToFirst$getPreIndex == -1) {
                            break;
                        } else {
                            strSubstring = tempParam.getName().substring(((String[]) ref$ObjectRef.element)[iConvertToFirst$getPreIndex].length());
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            if (iConvertToFirst$getPreIndex >= 0) {
                                ItemBean itemBean117 = new ItemBean();
                                itemBeanArr[iConvertToFirst$getPreIndex] = itemBean117;
                                itemBean = itemBean117;
                            } else {
                                ItemBean itemBean118 = new ItemBean();
                                itemBeanArr[iConvertToFirst$getPreIndex] = itemBean118;
                                itemBean = itemBean118;
                            }
                            switch (strSubstring.hashCode()) {
                                case -2094794834:
                                    if (strSubstring.equals("ItemId")) {
                                        itemBean.setId(tempParam.getValue());
                                    }
                                    break;
                                case -1401618136:
                                    if (strSubstring.equals("ItemClickProperties")) {
                                        itemBean.setClickProperties(convertStringToMap(tempParam.getValue()));
                                    }
                                    break;
                                case -157724184:
                                    if (strSubstring.equals("ItemImage")) {
                                        itemBean.setImage(tempParam.getValue());
                                    }
                                    break;
                                case 248446923:
                                    if (strSubstring.equals("ItemViewProperties")) {
                                        itemBean.setViewProperties(convertStringToMap(tempParam.getValue()));
                                    }
                                    break;
                                case 824809861:
                                    if (strSubstring.equals("ItemClickEvent")) {
                                        itemBean.setClickEvent(tempParam.getValue());
                                    }
                                    break;
                                case 1253832774:
                                    if (strSubstring.equals("ItemImageAccessibility")) {
                                        itemBean.setImageAcc(tempParam.getValue());
                                    }
                                    break;
                                case 1421985593:
                                    if (strSubstring.equals("ItemDeeplink")) {
                                        itemBean.setDeepLink(tempParam.getValue());
                                    }
                                    break;
                                case 1503510786:
                                    if (strSubstring.equals("ItemViewEvent")) {
                                        itemBean.setViewEvent(tempParam.getValue());
                                    }
                                    break;
                            }
                        }
                    } else {
                        firstTemplateBean.setCloseAfterClick(Intrinsics.areEqual(tempParam.getValue(), "1"));
                        break;
                    }
                    break;
                default:
                    iConvertToFirst$getPreIndex = convertToFirst$getPreIndex(ref$ObjectRef, tempParam.getName());
                    if (iConvertToFirst$getPreIndex == -1) {
                        break;
                    } else {
                        strSubstring = tempParam.getName().substring(((String[]) ref$ObjectRef.element)[iConvertToFirst$getPreIndex].length());
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        if (iConvertToFirst$getPreIndex >= 0) {
                            ItemBean itemBean119 = new ItemBean();
                            itemBeanArr[iConvertToFirst$getPreIndex] = itemBean119;
                            itemBean = itemBean119;
                        } else {
                            ItemBean itemBean1110 = new ItemBean();
                            itemBeanArr[iConvertToFirst$getPreIndex] = itemBean1110;
                            itemBean = itemBean1110;
                        }
                        switch (strSubstring.hashCode()) {
                            case -2094794834:
                                if (strSubstring.equals("ItemId")) {
                                    itemBean.setId(tempParam.getValue());
                                }
                                break;
                            case -1401618136:
                                if (strSubstring.equals("ItemClickProperties")) {
                                    itemBean.setClickProperties(convertStringToMap(tempParam.getValue()));
                                }
                                break;
                            case -157724184:
                                if (strSubstring.equals("ItemImage")) {
                                    itemBean.setImage(tempParam.getValue());
                                }
                                break;
                            case 248446923:
                                if (strSubstring.equals("ItemViewProperties")) {
                                    itemBean.setViewProperties(convertStringToMap(tempParam.getValue()));
                                }
                                break;
                            case 824809861:
                                if (strSubstring.equals("ItemClickEvent")) {
                                    itemBean.setClickEvent(tempParam.getValue());
                                }
                                break;
                            case 1253832774:
                                if (strSubstring.equals("ItemImageAccessibility")) {
                                    itemBean.setImageAcc(tempParam.getValue());
                                }
                                break;
                            case 1421985593:
                                if (strSubstring.equals("ItemDeeplink")) {
                                    itemBean.setDeepLink(tempParam.getValue());
                                }
                                break;
                            case 1503510786:
                                if (strSubstring.equals("ItemViewEvent")) {
                                    itemBean.setViewEvent(tempParam.getValue());
                                }
                                break;
                        }
                    }
                    break;
            }
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < length; i2++) {
            ItemBean itemBean20 = itemBeanArr[i2];
            if (!itemBean20.isEmpty()) {
                arrayList.add(itemBean20);
            }
        }
        firstTemplateBean.setItems(arrayList);
        return firstTemplateBean;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final FourTemplateBean convertToFourth(CampaignInfo campaignInfo, TempParam[] tempParams) {
        Intrinsics.checkNotNullParameter(campaignInfo, "campaignInfo");
        Intrinsics.checkNotNullParameter(tempParams, "tempParams");
        FourTemplateBean fourTemplateBean = new FourTemplateBean();
        fillExtProperties(campaignInfo, fourTemplateBean);
        for (TempParam tempParam : tempParams) {
            String name = tempParam.getName();
            switch (name.hashCode()) {
                case -2061780216:
                    if (name.equals("firstButtonDeeplink")) {
                        fourTemplateBean.setFirstButtonDeeplink(tempParam.getValue());
                    }
                    break;
                case -1931721121:
                    if (name.equals("thirdButtonTitle")) {
                        fourTemplateBean.setThirdButtonTitle(tempParam.getValue());
                    }
                    break;
                case -1596971275:
                    if (name.equals("viewEvent") && tempParam.getValue().length() > 0) {
                        fourTemplateBean.setViewEvent(tempParam.getValue());
                    }
                    break;
                case -1480718539:
                    if (name.equals("secondButtonClickProperties")) {
                        fourTemplateBean.setSecondButtonClickProperties(convertStringToMap(tempParam.getValue()));
                    }
                    break;
                case -1432755841:
                    if (name.equals("thirdButtonDeeplink")) {
                        fourTemplateBean.setThirdButtonDeeplink(tempParam.getValue());
                    }
                    break;
                case -1379482983:
                    if (name.equals("maskLayerAlpha")) {
                        try {
                            fourTemplateBean.setMaskLayerAlpha(Float.parseFloat(tempParam.getValue()));
                        } catch (NumberFormatException e) {
                            e.printStackTrace();
                        }
                    }
                    break;
                case -1321546630:
                    if (name.equals("template")) {
                        fourTemplateBean.setTemplate(tempParam.getValue());
                    }
                    break;
                case -1164525964:
                    if (name.equals("thirdButtonId")) {
                        fourTemplateBean.setThirdButtonId(tempParam.getValue());
                    }
                    break;
                case -1119281023:
                    if (name.equals("secondButtonId")) {
                        fourTemplateBean.setSecondButtonId(tempParam.getValue());
                    }
                    break;
                case -760809863:
                    if (name.equals("firstButtonClickProperties")) {
                        fourTemplateBean.setFirstButtonClickProperties(convertStringToMap(tempParam.getValue()));
                    }
                    break;
                case -641864670:
                    if (name.equals("thirdButtonClickProperties")) {
                        fourTemplateBean.setThirdButtonClickProperties(convertStringToMap(tempParam.getValue()));
                    }
                    break;
                case -349765258:
                    if (name.equals("firstButtonTitle")) {
                        fourTemplateBean.setFirstButtonTitle(tempParam.getValue());
                    }
                    break;
                case 3355:
                    if (name.equals("id")) {
                        fourTemplateBean.setId(tempParam.getValue());
                    }
                    break;
                case 3556653:
                    if (name.equals("text")) {
                        fourTemplateBean.setText(tempParam.getValue());
                    }
                    break;
                case 110371416:
                    if (name.equals("title")) {
                        fourTemplateBean.setTitle(tempParam.getValue());
                    }
                    break;
                case 733524669:
                    if (name.equals("firstButtonId")) {
                        fourTemplateBean.setFirstButtonId(tempParam.getValue());
                    }
                    break;
                case 841729484:
                    if (name.equals("secondButtonDeeplink")) {
                        fourTemplateBean.setSecondButtonDeeplink(tempParam.getValue());
                    }
                    break;
                case 911706146:
                    if (name.equals("closePopupAfterClickFirstButton")) {
                        try {
                            fourTemplateBean.setClosePopupAfterClickFirstButton(Boolean.valueOf(Intrinsics.areEqual(tempParam.getValue(), "1")));
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                    }
                    break;
                case 1136248910:
                    if (name.equals("displayDelayTime")) {
                        try {
                            fourTemplateBean.setDisplayDelayTime(Integer.parseInt(tempParam.getValue()));
                        } catch (NumberFormatException e3) {
                            e3.printStackTrace();
                        }
                    }
                    break;
                case 1140887206:
                    if (name.equals("closePopupAfterClickSecondButton")) {
                        try {
                            fourTemplateBean.setClosePopupAfterClickSecondButton(Boolean.valueOf(Intrinsics.areEqual(tempParam.getValue(), "1")));
                        } catch (Exception e4) {
                            e4.printStackTrace();
                        }
                    }
                    break;
                case 1507053337:
                    if (name.equals("closeCountdown")) {
                        try {
                            fourTemplateBean.setCloseCountDown(Integer.parseInt(tempParam.getValue()));
                        } catch (NumberFormatException e5) {
                            e5.printStackTrace();
                        }
                    }
                    break;
                case 1635552562:
                    if (name.equals("secondButtonTitle")) {
                        fourTemplateBean.setSecondButtonTitle(tempParam.getValue());
                    }
                    break;
                case 1862097336:
                    if (name.equals("viewProperties")) {
                        fourTemplateBean.setViewProperties(convertStringToMap(tempParam.getValue()));
                    }
                    break;
                case 2044925337:
                    if (name.equals("closePopupAfterClickThirdButton")) {
                        try {
                            fourTemplateBean.setClosePopupAfterClickThirdButton(Boolean.valueOf(Intrinsics.areEqual(tempParam.getValue(), "1")));
                        } catch (Exception e6) {
                            e6.printStackTrace();
                        }
                    }
                    break;
            }
        }
        return fourTemplateBean;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final SecondTemplateBean convertToSecond(CampaignInfo campaignInfo, TempParam[] tempParams) {
        Intrinsics.checkNotNullParameter(campaignInfo, "campaignInfo");
        Intrinsics.checkNotNullParameter(tempParams, "tempParams");
        SecondTemplateBean secondTemplateBean = new SecondTemplateBean();
        fillExtProperties(campaignInfo, secondTemplateBean);
        for (TempParam tempParam : tempParams) {
            String name = tempParam.getName();
            switch (name.hashCode()) {
                case -2085511294:
                    if (name.equals("closeEvent") && tempParam.getValue().length() > 0) {
                        secondTemplateBean.setCloseEvent(tempParam.getValue());
                    }
                    break;
                case -2066971802:
                    if (name.equals("bottomPadding")) {
                        try {
                            secondTemplateBean.setBottomPadding(Float.parseFloat(tempParam.getValue()));
                        } catch (NumberFormatException e) {
                            e.printStackTrace();
                        }
                    }
                    break;
                case -2037385855:
                    if (name.equals("backgroundImageAccessibility")) {
                        secondTemplateBean.setBgImgAcc(tempParam.getValue());
                    }
                    break;
                case -1596971275:
                    if (name.equals("viewEvent") && tempParam.getValue().length() > 0) {
                        secondTemplateBean.setViewEvent(tempParam.getValue());
                    }
                    break;
                case -1455335568:
                    if (name.equals("imageRatio")) {
                        try {
                            secondTemplateBean.setImageRatio(Float.parseFloat(tempParam.getValue()));
                        } catch (NumberFormatException e2) {
                            e2.printStackTrace();
                        }
                    }
                    break;
                case -1410965406:
                    if (name.equals("iconImage")) {
                        secondTemplateBean.setIconImage(tempParam.getValue());
                    }
                    break;
                case -1379482983:
                    if (name.equals("maskLayerAlpha")) {
                        try {
                            secondTemplateBean.setMaskLayerAlpha(Float.parseFloat(tempParam.getValue()));
                        } catch (NumberFormatException e3) {
                            e3.printStackTrace();
                        }
                    }
                    break;
                case -1321546630:
                    if (name.equals("template")) {
                        secondTemplateBean.setTemplate(tempParam.getValue());
                    }
                    break;
                case -878349690:
                    if (name.equals("imageName")) {
                        secondTemplateBean.setImageName(tempParam.getValue());
                    }
                    break;
                case -800853518:
                    if (name.equals("clickEvent") && tempParam.getValue().length() > 0) {
                        secondTemplateBean.setClickEvent(tempParam.getValue());
                    }
                    break;
                case -421383861:
                    if (name.equals("closeProperties")) {
                        secondTemplateBean.setCloseProperties(convertStringToMap(tempParam.getValue()));
                    }
                    break;
                case 3355:
                    if (name.equals("id")) {
                        secondTemplateBean.setId(tempParam.getValue());
                    }
                    break;
                case 3543679:
                    if (name.equals("swid")) {
                        secondTemplateBean.setSwid(tempParam.getValue());
                    }
                    break;
                case 3556653:
                    if (name.equals("text")) {
                        secondTemplateBean.setText(tempParam.getValue());
                    }
                    break;
                case 110371416:
                    if (name.equals("title")) {
                        secondTemplateBean.setTitle(tempParam.getValue());
                    }
                    break;
                case 524795916:
                    if (name.equals("iconImageAccessibility")) {
                        secondTemplateBean.setIconImgAcc(tempParam.getValue());
                    }
                    break;
                case 629233382:
                    if (name.equals("deeplink")) {
                        secondTemplateBean.setDeeplink(tempParam.getValue());
                    }
                    break;
                case 948150377:
                    if (name.equals("animationInterval")) {
                        try {
                            secondTemplateBean.setAnimationInterval(Float.parseFloat(tempParam.getValue()));
                        } catch (NumberFormatException e4) {
                            e4.printStackTrace();
                        }
                    }
                    break;
                case 1136248910:
                    if (name.equals("displayDelayTime")) {
                        try {
                            secondTemplateBean.setDisplayDelayTime(Integer.parseInt(tempParam.getValue()));
                        } catch (NumberFormatException e5) {
                            e5.printStackTrace();
                        }
                    }
                    break;
                case 1273336940:
                    if (name.equals("closeAnimation")) {
                        secondTemplateBean.setCloseAnimation(Intrinsics.areEqual(tempParam.getValue(), "1"));
                    }
                    break;
                case 1292595405:
                    if (name.equals(UIProperty.backgroundImage)) {
                        secondTemplateBean.setBgImg(tempParam.getValue());
                    }
                    break;
                case 1376904411:
                    if (name.equals("clickProperties")) {
                        secondTemplateBean.setClickProperties(convertStringToMap(tempParam.getValue()));
                    }
                    break;
                case 1507053337:
                    if (name.equals("closeCountdown")) {
                        try {
                            secondTemplateBean.setCloseCountDown(Integer.parseInt(tempParam.getValue()));
                        } catch (NumberFormatException e6) {
                            e6.printStackTrace();
                        }
                    }
                    break;
                case 1859425293:
                    if (name.equals("showCloseButton")) {
                        secondTemplateBean.setShowCloseButton(tempParam.getValue());
                    }
                    break;
                case 1862097336:
                    if (name.equals("viewProperties")) {
                        secondTemplateBean.setViewProperties(convertStringToMap(tempParam.getValue()));
                    }
                    break;
            }
        }
        return secondTemplateBean;
    }
}
