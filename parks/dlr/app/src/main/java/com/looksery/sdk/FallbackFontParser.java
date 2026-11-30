package com.looksery.sdk;

import android.util.Xml;
import com.snap.camerakit.R;
import com.snap.camerakit.internal.t74;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
final class FallbackFontParser {
    private static final Map<String, String> ALL_KNOWN_FONTS;
    private static final String FONT_SUFFIX_REGULAR = "Regular";
    private static final Map<String, List<String>> KNOWN_FONTS;
    private static final List<String> LANG_PRIORITY_ORDER;
    private static final List<String> POSSIBLE_FONT_DIRS;
    private static final String ROBOTO_REGULAR_FONT = "Roboto-Regular.ttf";
    private static final String SYSTEM_ETC_FALLBACK_FONTS_XML = "/system/etc/fallback_fonts.xml";
    private static final String SYSTEM_ETC_FONTS_XML = "/system/etc/fonts.xml";
    private static final String WEIGHT_REGULAR = "400";
    private static final String XML_ATTR_FAMILY = "family";
    private static final String XML_ATTR_FAMILYSET = "familyset";
    private static final String XML_ATTR_FILE = "file";
    private static final String XML_ATTR_FONT = "font";
    private static final String XML_ATTR_LANG = "lang";
    private static final String XML_ATTR_NORMAL = "normal";
    private static final String XML_ATTR_STYLE = "style";
    private static final String XML_ATTR_WEIGHT = "weight";
    private final XmlPullParser mParser;
    private final boolean mTryToResolveFontPaths;

    static {
        HashMap map = new HashMap();
        KNOWN_FONTS = map;
        ALL_KNOWN_FONTS = new HashMap();
        List<String> listAsList = Arrays.asList("en", "emoji", "ar", "ja", "ko", "zh-Hans", "zh-Hant", "hi", "mr", "gu", "pa", "ur", "bn-BD", "bn-IN", "kn", "ml", "ta", "te", "th", "he");
        LANG_PRIORITY_ORDER = listAsList;
        map.put("emoji", Arrays.asList("NotoColorEmoji.ttf", "NotoColorEmojiFlags.ttf", "NotoColorEmojiLegacy.ttf", "SamsungColorEmoji.ttf", "AndroidEmoji.ttf"));
        map.put("ar", Arrays.asList("NotoNaskhArabic-Regular.ttf", "NotoNaskhArabicUI-Regular.ttf"));
        map.put("ja", Arrays.asList("NotoSansCJK-Regular.ttc", "NotoSansJP-Regular.otf", "DroidSansFallback.ttf"));
        map.put("ko", Arrays.asList("NotoSansCJK-Regular.ttc", "SamsungKorean-Regular.ttf", "SamsungKorean.ttf", "NotoSansKR-Regular.otf", "DroidSansFallback.ttf"));
        map.put("zh-Hans", Arrays.asList("NotoSansCJK-Regular.ttc", "NotoSansSC-Regular.otf", "NotoSansHans-Regular.otf", "DroidSansFallback.ttf"));
        map.put("zh-Hant", Arrays.asList("NotoSansCJK-Regular.ttc", "NotoSansTC-Regular.otf", "NotoSansHant-Regular.otf", "DroidSansFallback.ttf"));
        List listAsList2 = Arrays.asList("NotoSansDevanagari-Regular.ttf", "NotoSansDevanagariUI-Regular.ttf", "DroidSansDevanagari-Regular.ttf", "AnjalDevanagariMN-Bold.ttf", "SamsungDevanagari.ttf");
        map.put("hi", listAsList2);
        map.put("mr", listAsList2);
        map.put("gu", Arrays.asList("NotoSansGujarati-Regular.ttf", "NotoSansGujaratiUI-Regular.ttf", "SamsungGujarathi.ttf", "AnjalGujaratiMN.ttf"));
        map.put("pa", Arrays.asList("NotoSansGurmukhi-Regular.ttf", "NotoSansGurmukhiUI-Regular.ttf", "SamsungPunjabi.ttf", "AnjalGurmukhiMN.ttf"));
        map.put("ur", Collections.singletonList("NotoNastaliqUrdu-Regular.ttf"));
        List listAsList3 = Arrays.asList("NotoSansBengali-Regular.ttf", "SECBengali-Regular.ttf", "SECBengaliUI-Regular.ttf", "NotoSansBengaliUI-Regular.ttf", "SamsungBengali.ttf");
        map.put("bn-BD", listAsList3);
        map.put("bn-IN", listAsList3);
        map.put("kn", Arrays.asList("NotoSansKannada-Regular.ttf", "SECKannada-Regular.ttf", "SECKannadaUI-Regular.ttf", "NotoSansKannadaUI-Regular.ttf", "SamsungKannada.ttf"));
        map.put("ml", Arrays.asList("NotoSansMalayalam-Regular.ttf", "SECMalayalam-Regular.ttf", "SECMalayalamUI-Regular.ttf", "NotoSansMalayalamUI-Regular.ttf", "SamsungMalayalam.ttf"));
        map.put("ta", Arrays.asList("NotoSansTamil-Regular.ttf", "SECTamil-Regular.ttf", "SECTamilUI-Regular.ttf", "NotoSansTamilUI-Regular.ttf", "SamsungTamil.ttf", "DroidSansTamil-Regular.ttf"));
        map.put("te", Arrays.asList("NotoSansTelugu-Regular.ttf", "SECTelugu-Regular.ttf", "SECTeluguUI-Regular.ttf", "NotoSansTeluguUI-Regular.ttf", "SamsungTelugu.ttf"));
        map.put("th", Arrays.asList("NotoSansThai-Regular.ttf", "NotoSansThaiUI-Regular.ttf", "SamsungThai.ttf", "DroidSansThai.ttf"));
        for (String str : listAsList) {
            List<String> list = KNOWN_FONTS.get(str);
            if (list != null) {
                for (String str2 : list) {
                    Map<String, String> map2 = ALL_KNOWN_FONTS;
                    if (!map2.containsKey(str2)) {
                        map2.put(str2, str);
                    }
                }
            }
        }
        POSSIBLE_FONT_DIRS = Arrays.asList("/system/fonts/", "/system/font/", "/data/fonts/");
    }

    public FallbackFontParser(XmlPullParser xmlPullParser, boolean z) {
        this.mParser = xmlPullParser;
        this.mTryToResolveFontPaths = z;
    }

    public static File findFontsXmlFile() {
        File file = new File(SYSTEM_ETC_FONTS_XML);
        return !file.exists() ? new File(SYSTEM_ETC_FALLBACK_FONTS_XML) : file;
    }

    private static String getFullPath(String str) {
        for (String str2 : POSSIBLE_FONT_DIRS) {
            if (new File(str2, str).exists()) {
                return t74.a("file:", str2, str);
            }
        }
        return null;
    }

    public static FallbackFontParser newInstance(boolean z) {
        return new FallbackFontParser(Xml.newPullParser(), z);
    }

    /* JADX WARN: Code duplicated, block: B:77:0x0165 A[Catch: all -> 0x00cf, TryCatch #3 {all -> 0x00cf, blocks: (B:8:0x0043, B:9:0x0049, B:11:0x0052, B:39:0x00d3, B:42:0x00de, B:44:0x00ea, B:45:0x00f1, B:47:0x00f9, B:52:0x010b, B:54:0x0111, B:56:0x0119, B:59:0x0126, B:61:0x012c, B:64:0x0135, B:66:0x013b, B:67:0x013f, B:71:0x014b, B:73:0x0153, B:74:0x015b, B:75:0x015f, B:77:0x0165, B:78:0x0169, B:81:0x0172, B:83:0x0180, B:87:0x0192, B:89:0x01a4, B:90:0x01aa, B:92:0x01b3, B:95:0x01c1, B:98:0x01cb, B:100:0x01d3), top: B:116:0x0043 }] */
    public String[] getFallbackFontsForLanguage(File file, String str) {
        String fullPath;
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        try {
            fullPath = LensResource.SOURCE_ANDROID_RESOURCE + R.font.avenir_next_regular;
        } catch (Throwable unused) {
            fullPath = getFullPath(ROBOTO_REGULAR_FONT);
        }
        List listAsList = Arrays.asList(fullPath);
        map.put("en", listAsList);
        int i = 0;
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                String str2 = null;
                this.mParser.setInput(fileInputStream, null);
                while (true) {
                    int i2 = 3;
                    if (this.mParser.next() == 3 && this.mParser.getName().equals(XML_ATTR_FAMILYSET)) {
                        break;
                    }
                    int i3 = 2;
                    if (this.mParser.getEventType() == 2 && this.mParser.getName().equals(XML_ATTR_FAMILY)) {
                        String attributeValue = this.mParser.getAttributeValue(str2, XML_ATTR_LANG);
                        String str3 = str2;
                        while (true) {
                            if (this.mParser.next() == i2 && this.mParser.getName().equals(XML_ATTR_FAMILY)) {
                                break;
                            }
                            if (this.mParser.getEventType() == i3 && (this.mParser.getName().equals(XML_ATTR_FONT) || this.mParser.getName().equals(XML_ATTR_FILE))) {
                                String attributeValue2 = this.mParser.getAttributeValue(str2, XML_ATTR_WEIGHT);
                                String attributeValue3 = this.mParser.getAttributeValue(str2, "style");
                                if (attributeValue == null) {
                                    attributeValue = this.mParser.getAttributeValue(str2, XML_ATTR_LANG);
                                }
                                if (this.mParser.next() == 4) {
                                    String strTrim = this.mParser.getText().trim();
                                    if (str3 == null || ((attributeValue2 != null && attributeValue2.equals(WEIGHT_REGULAR) && attributeValue3 != null && attributeValue3.equals("normal")) || strTrim.contains(FONT_SUFFIX_REGULAR))) {
                                        str3 = strTrim;
                                    }
                                }
                                str2 = null;
                                i2 = 3;
                                i3 = 2;
                            } else {
                                i2 = 3;
                            }
                        }
                        if (str3 != null) {
                            if (!str.equals(attributeValue)) {
                                Map<String, List<String>> map2 = KNOWN_FONTS;
                                if (map2.containsKey(str) && map2.get(str).contains(str3)) {
                                    if (!arrayList.contains(str3)) {
                                        arrayList.add(str3);
                                    }
                                } else if (map2.containsKey(attributeValue) || ALL_KNOWN_FONTS.containsKey(str3)) {
                                    String str4 = ALL_KNOWN_FONTS.get(str3);
                                    if (str4 != null) {
                                        attributeValue = str4;
                                    }
                                    List arrayList3 = (List) map.get(attributeValue);
                                    if (arrayList3 == null) {
                                        arrayList3 = new ArrayList();
                                        map.put(attributeValue, arrayList3);
                                    }
                                    arrayList3.add(str3);
                                } else if (!arrayList2.contains(str3)) {
                                    arrayList2.add(str3);
                                }
                            } else if (!arrayList.contains(str3)) {
                                arrayList.add(str3);
                            }
                        }
                        i = 0;
                    }
                }
                fileInputStream.close();
                ArrayList arrayList4 = new ArrayList();
                arrayList4.addAll(arrayList);
                Iterator<String> it = LANG_PRIORITY_ORDER.iterator();
                while (it.hasNext()) {
                    List list = (List) map.get(it.next());
                    if (list != null) {
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            arrayList4.add((String) it2.next());
                        }
                    }
                }
                arrayList4.addAll(arrayList2);
                if (this.mTryToResolveFontPaths) {
                    ListIterator listIterator = arrayList4.listIterator();
                    while (listIterator.hasNext()) {
                        String str5 = (String) listIterator.next();
                        if (!str5.equals(fullPath)) {
                            String fullPath2 = getFullPath(str5);
                            if (fullPath2 != null) {
                                listIterator.set(fullPath2);
                            } else {
                                listIterator.remove();
                            }
                        }
                    }
                }
                return (String[]) arrayList4.toArray(new String[i]);
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        } catch (IOException | XmlPullParserException unused2) {
            return (String[]) listAsList.toArray(new String[0]);
        }
    }
}
