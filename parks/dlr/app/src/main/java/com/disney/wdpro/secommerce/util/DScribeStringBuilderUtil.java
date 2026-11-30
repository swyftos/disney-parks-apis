package com.disney.wdpro.secommerce.util;

import com.disney.wdpro.secommerce.SpecialEventCommerceConstants;
import com.disney.wdpro.secommerce.mvp.models.DscribeDescription;
import com.disney.wdpro.secommerce.mvp.models.DscribeResponse;
import com.disney.wdpro.secommerce.mvp.models.DscribeSection;
import com.disney.wdpro.secommerce.ui.model.DscribeItem;
import com.google.common.base.y;
import com.google.common.collect.n1;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class DScribeStringBuilderUtil {
    private static final String HREF_MARKER = "'#'";
    private static final String LINK_PATTERN = "\\[.*?\\]";

    public static String constructDescription(DscribeResponse dscribeResponse) {
        StringBuilder sb;
        String str;
        StringBuilder sb2 = new StringBuilder();
        List<String> sourceOrder = dscribeResponse.getSourceOrder();
        if (sourceOrder != null) {
            int i = 0;
            while (i < sourceOrder.size()) {
                String str2 = sourceOrder.get(i);
                Map<String, DscribeDescription> descriptions = dscribeResponse.getDescriptions();
                if (descriptions.get(str2).getSections() != null) {
                    DscribeSection sections = descriptions.get(str2).getSections();
                    String strReplaceLinks = (sections.getTitle() == null || !sections.getTitle().d()) ? "" : (String) sections.getTitle().c();
                    String str3 = (sections.getBody() == null || !sections.getBody().d()) ? "" : (String) sections.getBody().c();
                    String str4 = (sections.getBoldText() == null || !sections.getBoldText().d()) ? "" : (String) sections.getBoldText().c();
                    String str5 = (sections.getLinkText() == null || !sections.getLinkText().d()) ? "" : (String) sections.getLinkText().c();
                    String str6 = (sections.getLink() == null || !sections.getLink().d()) ? "" : (String) sections.getLink().c();
                    String str7 = i != sourceOrder.size() + (-1) ? "" : SpecialEventCommerceConstants.HTML_BREAK;
                    String str8 = i != 0 ? SpecialEventCommerceConstants.HTML_BREAK : "";
                    if (str2.startsWith(SpecialEventCommerceConstants.PARAGRAPH)) {
                        if (!y.b(str4)) {
                            sb2.append(SpecialEventCommerceConstants.HTML_BOLD_START_TAG + str4 + SpecialEventCommerceConstants.HTML_BOLD_END_TAG + SpecialEventCommerceConstants.WHITESPACE);
                        }
                        sb2.append(str8 + replaceLinks(str3, str6, str5) + SpecialEventCommerceConstants.HTML_BREAK);
                    } else if (str2.startsWith(SpecialEventCommerceConstants.BULLET_LIST_TITLE)) {
                        sb2.append(str8 + SpecialEventCommerceConstants.HTML_BOLD_START_TAG + replaceLinks(strReplaceLinks, str6, str5) + SpecialEventCommerceConstants.HTML_BOLD_END_TAG + SpecialEventCommerceConstants.HTML_BREAK);
                    } else if (str2.startsWith(SpecialEventCommerceConstants.BULLET_ITEM)) {
                        if (!y.b(strReplaceLinks)) {
                            strReplaceLinks = replaceLinks(strReplaceLinks, str6, str5);
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append("<b>&#8226;\t");
                            sb3.append(strReplaceLinks);
                            sb3.append(SpecialEventCommerceConstants.HTML_BOLD_END_TAG);
                            if (y.b(str3)) {
                                str7 = SpecialEventCommerceConstants.HTML_BREAK;
                            }
                            sb3.append(str7);
                            sb2.append(sb3.toString());
                        }
                        if (!y.b(str3)) {
                            String strReplaceLinks2 = replaceLinks(str3, str6, str5);
                            StringBuilder sb4 = new StringBuilder();
                            if (y.b(strReplaceLinks)) {
                                sb = new StringBuilder();
                                str = "&#8226;\t";
                            } else {
                                sb = new StringBuilder();
                                str = SpecialEventCommerceConstants.TABS;
                            }
                            sb.append(str);
                            sb.append(strReplaceLinks2);
                            sb4.append(sb.toString());
                            sb4.append(SpecialEventCommerceConstants.HTML_BREAK);
                            sb2.append(sb4.toString());
                        }
                    }
                }
                i++;
            }
        }
        return sb2.toString();
    }

    public static List<DscribeItem> constructDscribe(DscribeResponse dscribeResponse) {
        List<String> sourceOrder = dscribeResponse.getSourceOrder();
        ArrayList arrayListI = n1.i();
        if (sourceOrder != null) {
            int i = 0;
            while (i < sourceOrder.size()) {
                String str = sourceOrder.get(i);
                Map<String, DscribeDescription> descriptions = dscribeResponse.getDescriptions();
                if (descriptions.get(str).getSections() != null) {
                    DscribeSection sections = descriptions.get(str).getSections();
                    String str2 = "";
                    String strReplaceLinks = (sections.getTitle() == null || !sections.getTitle().d()) ? "" : (String) sections.getTitle().c();
                    String str3 = (sections.getBody() == null || !sections.getBody().d()) ? "" : (String) sections.getBody().c();
                    String str4 = (sections.getBoldText() == null || !sections.getBoldText().d()) ? "" : (String) sections.getBoldText().c();
                    String str5 = (sections.getLinkText() == null || !sections.getLinkText().d()) ? "" : (String) sections.getLinkText().c();
                    String str6 = (sections.getLink() == null || !sections.getLink().d()) ? "" : (String) sections.getLink().c();
                    int size = sourceOrder.size() - 1;
                    String str7 = SpecialEventCommerceConstants.HTML_BREAK;
                    String str8 = i != size ? "" : SpecialEventCommerceConstants.HTML_BREAK;
                    if (i == 0) {
                        str7 = "";
                    }
                    if (str.startsWith(SpecialEventCommerceConstants.PARAGRAPH)) {
                        if (!y.b(str4)) {
                            DscribeItem dscribeItem = new DscribeItem();
                            dscribeItem.setMessageType(SpecialEventCommerceConstants.PARAGRAPH);
                            dscribeItem.setMessage(SpecialEventCommerceConstants.HTML_BOLD_START_TAG + str4 + SpecialEventCommerceConstants.HTML_BOLD_END_TAG + SpecialEventCommerceConstants.WHITESPACE);
                            arrayListI.add(dscribeItem);
                        }
                        String strReplaceLinks2 = replaceLinks(str3, str6, str5);
                        DscribeItem dscribeItem2 = new DscribeItem();
                        dscribeItem2.setMessageType(SpecialEventCommerceConstants.PARAGRAPH);
                        StringBuilder sb = new StringBuilder();
                        sb.append(getTitle(strReplaceLinks));
                        if (!y.b(strReplaceLinks2)) {
                            str2 = str7 + strReplaceLinks2;
                        }
                        sb.append(str2);
                        dscribeItem2.setMessage(sb.toString());
                        arrayListI.add(dscribeItem2);
                    } else if (str.startsWith(SpecialEventCommerceConstants.BULLET_LIST_TITLE)) {
                        String strReplaceLinks3 = replaceLinks(strReplaceLinks, str6, str5);
                        DscribeItem dscribeItem3 = new DscribeItem();
                        dscribeItem3.setMessageType(SpecialEventCommerceConstants.BULLET_LIST_TITLE);
                        dscribeItem3.setMessage(str7 + SpecialEventCommerceConstants.HTML_BOLD_START_TAG + strReplaceLinks3 + SpecialEventCommerceConstants.HTML_BOLD_END_TAG);
                        arrayListI.add(dscribeItem3);
                    } else if (str.startsWith(SpecialEventCommerceConstants.BULLET_ITEM)) {
                        if (!y.b(strReplaceLinks)) {
                            strReplaceLinks = replaceLinks(strReplaceLinks, str6, str5);
                            DscribeItem dscribeItem4 = new DscribeItem();
                            dscribeItem4.setMessageType(SpecialEventCommerceConstants.BULLET_ITEM);
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(SpecialEventCommerceConstants.HTML_BOLD_START_TAG);
                            sb2.append(strReplaceLinks);
                            sb2.append(SpecialEventCommerceConstants.HTML_BOLD_END_TAG);
                            sb2.append(y.b(str3) ? "" : str8);
                            dscribeItem4.setMessage(sb2.toString());
                            dscribeItem4.setBulletted(true);
                            arrayListI.add(dscribeItem4);
                        }
                        if (!y.b(str3)) {
                            String strReplaceLinks4 = replaceLinks(str3, str6, str5);
                            DscribeItem dscribeItem5 = new DscribeItem();
                            dscribeItem5.setMessageType(SpecialEventCommerceConstants.BULLET_ITEM);
                            dscribeItem5.setMessage(strReplaceLinks4);
                            dscribeItem5.setBulletted(y.b(strReplaceLinks));
                            arrayListI.add(dscribeItem5);
                        }
                    }
                }
                i++;
            }
        }
        return arrayListI;
    }

    private static String getTitle(String str) {
        if (str.isEmpty()) {
            return "";
        }
        return SpecialEventCommerceConstants.HTML_BOLD_START_TAG + str + SpecialEventCommerceConstants.HTML_BOLD_END_TAG + SpecialEventCommerceConstants.HTML_BREAK;
    }

    private static String replaceLinks(String str, String str2, String str3) {
        if (y.b(textInBetween(str))) {
            return str;
        }
        return str.replace(SpecialEventCommerceConstants.LINK_TEXT, SpecialEventCommerceConstants.LINK_START_TAG.replace(HREF_MARKER, "'" + str2 + "'") + str3 + SpecialEventCommerceConstants.LINK_END_TAG);
    }

    private static String textInBetween(String str) {
        Matcher matcher = Pattern.compile(LINK_PATTERN).matcher(str);
        return matcher.find() ? matcher.group().subSequence(1, matcher.group().length() - 1).toString() : "";
    }
}
