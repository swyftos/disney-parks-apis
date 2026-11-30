package t30;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0012\u001a\u001b\u0010\u0003\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\n\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000b\u001a\u001b\u0010\f\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0001¢\u0006\u0004\b\f\u0010\u0004\u001a\u001b\u0010\r\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0001¢\u0006\u0004\b\r\u0010\u0004\u001a\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u000e\u0010\u0006\u001a\u001b\u0010\u000f\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0001¢\u0006\u0004\b\u000f\u0010\u0004\u001a\u001b\u0010\u0010\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0001¢\u0006\u0004\b\u0010\u0010\u0004\u001a\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0011\u0010\u0006\u001a\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0012\u0010\u0006\u001a#\u0010\u0016\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0018\u0010\u0006\u001a\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0019\u0010\u0006\u001a%\u0010\u001c\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001b\u0010\u001e\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0001¢\u0006\u0004\b\u001e\u0010\u0004\u001a\u001b\u0010 \u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u0001¢\u0006\u0004\b \u0010\u0004\u001a\u001b\u0010!\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0001¢\u0006\u0004\b!\u0010\u0004\u001a\u001d\u0010\"\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\"\u0010#\u001a\u0011\u0010$\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b$\u0010\u0006\u001a\u0011\u0010%\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b%\u0010\u0006\u001a\u0011\u0010&\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b&\u0010\u0006\u001a\u0013\u0010'\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b'\u0010\u0006\u001a\u0013\u0010(\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b(\u0010\u0006\u001a\u0013\u0010)\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b)\u0010\u0006\u001a\u001b\u0010*\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0001¢\u0006\u0004\b*\u0010\u0004\u001a\u0013\u0010+\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b+\u0010\u0006¨\u0006,"}, d2 = {"Lf30/b;", "", "errKey", "x", "(Lf30/b;Ljava/lang/String;)Ljava/lang/String;", "s", "(Lf30/b;)Ljava/lang/String;", "key", "Lg30/b;", "issuer", "q", "(Lf30/b;Ljava/lang/String;Lg30/b;)Ljava/lang/String;", "k", "p", "t", "l", "m", "u", "r", "", "total", "rcCount", "o", "(Lf30/b;II)Ljava/lang/String;", "d", "j", "", "isDvis", "a", "(Lf30/b;Lg30/b;Z)Ljava/lang/String;", "n", "path", "v", "c", "y", "(Lf30/b;Lg30/b;)Ljava/lang/String;", "i", "h", "g", "e", "f", "z", "B", "A", "dpay-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nContentCopyHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContentCopyHelper.kt\ncom/disney/wdpro/paymentsui/utils/ContentCopyHelperKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,231:1\n1#2:232\n1563#3:233\n1634#3,3:234\n774#3:237\n865#3,2:238\n*S KotlinDebug\n*F\n+ 1 ContentCopyHelper.kt\ncom/disney/wdpro/paymentsui/utils/ContentCopyHelperKt\n*L\n136#1:233\n136#1:234,3\n136#1:237\n136#1:238,2\n*E\n"})
public final class h {
    public static final String A(f30.b bVar) {
        Map<String, String> map;
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Map<String, Map<String, String>> mapI = bVar.i();
        if (mapI == null || (map = mapI.get("myDisneyWalletLogoBlack")) == null) {
            return null;
        }
        return map.get("url");
    }

    public static final String B(f30.b bVar, String str) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        Object obj = bVar.o().get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public static final String a(f30.b bVar, g30.b bVar2, boolean z) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(bVar2, "issuer");
        if (z) {
            Map<String, ?> mapB = bVar.b();
            if (!(mapB instanceof Map)) {
                mapB = null;
            }
            if (mapB == null) {
                return null;
            }
            String upperCase = "dvis".toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            return (String) mapB.get(upperCase);
        }
        if (bVar2 == g30.b.GC) {
            Map<String, ?> mapE = bVar.e();
            if (!(mapE instanceof Map)) {
                mapE = null;
            }
            if (mapE != null) {
                return (String) mapE.get("tenderSelectLabel");
            }
            return null;
        }
        Map<String, ?> mapB2 = bVar.b();
        if (!(mapB2 instanceof Map)) {
            mapB2 = null;
        }
        if (mapB2 != null) {
            return (String) mapB2.get(bVar2.name());
        }
        return null;
    }

    public static /* synthetic */ String b(f30.b bVar, g30.b bVar2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return a(bVar, bVar2, z);
    }

    public static final String c(f30.b bVar, String str) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        Object obj = bVar.a().get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public static final String d(f30.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Object obj = bVar.m().get("cardNumber");
        Map map = obj instanceof Map ? (Map) obj : null;
        if (map != null) {
            return (String) map.get("duplicateCard");
        }
        return null;
    }

    public static final String e(f30.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Object obj = bVar.d().get("dvicCongratsHeader");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public static final String f(f30.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Object obj = bVar.d().get("dvicExplanation");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public static final String g(f30.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Object obj = bVar.a().get("storedCardTermsApp");
        String str = obj instanceof String ? (String) obj : null;
        return str == null ? "" : str;
    }

    public static final String h(f30.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Object obj = bVar.a().get("storeCardCheckboxExplanation");
        String str = obj instanceof String ? (String) obj : null;
        return str == null ? "" : str;
    }

    public static final String i(f30.b bVar) {
        String str;
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Object obj = bVar.a().get("formFieldLabels");
        Map map = obj instanceof Map ? (Map) obj : null;
        return (map == null || (str = (String) map.get("storedCardCheckbox")) == null) ? "" : str;
    }

    public static final String j(f30.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Object obj = bVar.m().get("ean");
        Map map = obj instanceof Map ? (Map) obj : null;
        if (map != null) {
            return (String) map.get("required");
        }
        return null;
    }

    public static final String k(f30.b bVar, String str) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        Object obj = bVar.e().get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public static final String l(f30.b bVar, String str) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        Object obj = bVar.h().get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public static final String m(f30.b bVar, String str) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        Object obj = bVar.g().get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public static final String n(f30.b bVar, String str) {
        Object obj;
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        Object obj2 = bVar.j().get(str);
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        if (str2 != null) {
            return str2;
        }
        Object obj3 = bVar.o().get(str);
        String str3 = obj3 instanceof String ? (String) obj3 : null;
        if (str3 != null) {
            return str3;
        }
        Object obj4 = bVar.h().get(str);
        String str4 = obj4 instanceof String ? (String) obj4 : null;
        if (str4 != null) {
            return str4;
        }
        Object obj5 = bVar.b().get(str);
        String str5 = obj5 instanceof String ? (String) obj5 : null;
        if (str5 != null) {
            return str5;
        }
        Object obj6 = bVar.l().get(str);
        String str6 = obj6 instanceof String ? (String) obj6 : null;
        if (str6 != null) {
            return str6;
        }
        Object obj7 = bVar.n().get(str);
        String str7 = obj7 instanceof String ? (String) obj7 : null;
        if (str7 != null) {
            return str7;
        }
        Map<String, ?> mapC = bVar.c();
        if (!(mapC instanceof Map)) {
            mapC = null;
        }
        if (mapC != null && (obj = mapC.get(str)) != null) {
            String str8 = obj instanceof String ? (String) obj : null;
            if (str8 != null) {
                return str8;
            }
        }
        if (Intrinsics.areEqual(str, "duplicateCard")) {
            return d(bVar);
        }
        return null;
    }

    public static final String o(f30.b bVar, int i, int i2) {
        String strReplaceFirst$default;
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Object obj = bVar.h().get("storedValueDisclaimerMultiple");
        String str = obj instanceof String ? (String) obj : null;
        if (str == null || (strReplaceFirst$default = StringsKt.replaceFirst$default(str, "{{arg}}", String.valueOf(i), false, 4, (Object) null)) == null) {
            return null;
        }
        return StringsKt.replaceFirst$default(strReplaceFirst$default, "{{arg}}", String.valueOf(i2), false, 4, (Object) null);
    }

    public static final String p(f30.b bVar, String str) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        Object obj = bVar.k().get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public static final String q(f30.b bVar, String str, g30.b bVar2) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        return bVar2 == g30.b.GC ? k(bVar, str) : p(bVar, str);
    }

    public static final String r(f30.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        return l(bVar, "storedValueDisclaimer");
    }

    public static final String s(f30.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        return k(bVar, "tenderSelectLabel");
    }

    public static final String t(f30.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Object obj = bVar.k().get("tenderSelectLabel");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public static final String u(f30.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        return l(bVar, "storedValueHeader");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:101:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:103:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:105:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:119:0x01ab A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x0197 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:90:0x0198  */
    /* JADX WARN: Code duplicated, block: B:92:0x019f  */
    /* JADX WARN: Code duplicated, block: B:95:0x01ac  */
    public static final String v(f30.b bVar, String str) {
        Object objB;
        int size;
        int i;
        Map<?, ?> mapW;
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(str, "path");
        String string = StringsKt.trim(str).toString();
        if (string.length() == 0) {
            return null;
        }
        if (StringsKt.startsWith$default(string, "content.copy.", false, 2, (Object) null)) {
            string = StringsKt.trim(StringsKt.removePrefix(string, "content.copy.")).toString();
        } else if (StringsKt.startsWith$default(string, "copy.", false, 2, (Object) null)) {
            string = StringsKt.trim(StringsKt.removePrefix(string, "copy.")).toString();
        }
        List listSplit$default = StringsKt.split$default(string, new String[]{"."}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt.trim((String) it.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.isEmpty()) {
            return null;
        }
        String str2 = (String) arrayList2.get(0);
        switch (str2) {
            case "creditCardBrand":
                objB = bVar.b();
                if (objB == null) {
                    return null;
                }
                size = arrayList2.size();
                for (i = 1; i < size; i++) {
                    String str3 = (String) arrayList2.get(i);
                    mapW = w(objB);
                    if (mapW != null || (objB = mapW.get(str3)) == null) {
                        return null;
                    }
                }
                if (objB instanceof String) {
                    return (String) objB;
                }
                if (!(objB instanceof Number) || (objB instanceof Boolean)) {
                    return objB.toString();
                }
                return null;
            case "images":
                objB = bVar.i();
                if (objB == null) {
                    return null;
                }
                size = arrayList2.size();
                while (i < size) {
                    String str4 = (String) arrayList2.get(i);
                    mapW = w(objB);
                    if (mapW != null) {
                        return null;
                    }
                }
                if (objB instanceof String) {
                    return (String) objB;
                }
                if (objB instanceof Number) {
                    break;
                }
                return objB.toString();
            case "globalErrors":
                objB = bVar.g();
                if (objB == null) {
                    return null;
                }
                size = arrayList2.size();
                while (i < size) {
                    String str5 = (String) arrayList2.get(i);
                    mapW = w(objB);
                    if (mapW != null) {
                        return null;
                    }
                }
                if (objB instanceof String) {
                    return (String) objB;
                }
                if (objB instanceof Number) {
                    break;
                }
                return objB.toString();
            case "GIFT_CARD":
                objB = bVar.e();
                if (objB == null) {
                    return null;
                }
                size = arrayList2.size();
                while (i < size) {
                    String str6 = (String) arrayList2.get(i);
                    mapW = w(objB);
                    if (mapW != null) {
                        return null;
                    }
                }
                if (objB instanceof String) {
                    return (String) objB;
                }
                if (objB instanceof Number) {
                    break;
                }
                return objB.toString();
            case "walletMerge":
                objB = bVar.o();
                if (objB == null) {
                    return null;
                }
                size = arrayList2.size();
                while (i < size) {
                    String str7 = (String) arrayList2.get(i);
                    mapW = w(objB);
                    if (mapW != null) {
                        return null;
                    }
                }
                if (objB instanceof String) {
                    return (String) objB;
                }
                if (objB instanceof Number) {
                    break;
                }
                return objB.toString();
            case "currencySymbol":
                objB = bVar.c();
                if (objB == null) {
                    return null;
                }
                size = arrayList2.size();
                while (i < size) {
                    String str8 = (String) arrayList2.get(i);
                    mapW = w(objB);
                    if (mapW != null) {
                        return null;
                    }
                }
                if (objB instanceof String) {
                    return (String) objB;
                }
                if (objB instanceof Number) {
                    break;
                }
                return objB.toString();
            case "DVIC":
                objB = bVar.d();
                if (objB == null) {
                    return null;
                }
                size = arrayList2.size();
                while (i < size) {
                    String str9 = (String) arrayList2.get(i);
                    mapW = w(objB);
                    if (mapW != null) {
                        return null;
                    }
                }
                if (objB instanceof String) {
                    return (String) objB;
                }
                if (objB instanceof Number) {
                    break;
                }
                return objB.toString();
            case "globals":
                objB = bVar.h();
                if (objB == null) {
                    return null;
                }
                size = arrayList2.size();
                while (i < size) {
                    String str10 = (String) arrayList2.get(i);
                    mapW = w(objB);
                    if (mapW != null) {
                        return null;
                    }
                }
                if (objB instanceof String) {
                    return (String) objB;
                }
                if (objB instanceof Number) {
                    break;
                }
                return objB.toString();
            case "mobileSdk":
                objB = bVar.j();
                if (objB == null) {
                    return null;
                }
                size = arrayList2.size();
                while (i < size) {
                    String str11 = (String) arrayList2.get(i);
                    mapW = w(objB);
                    if (mapW != null) {
                        return null;
                    }
                }
                if (objB instanceof String) {
                    return (String) objB;
                }
                if (objB instanceof Number) {
                    break;
                }
                return objB.toString();
            case "REWARDS_CARD":
                objB = bVar.k();
                if (objB == null) {
                    return null;
                }
                size = arrayList2.size();
                while (i < size) {
                    String str12 = (String) arrayList2.get(i);
                    mapW = w(objB);
                    if (mapW != null) {
                        return null;
                    }
                }
                if (objB instanceof String) {
                    return (String) objB;
                }
                if (objB instanceof Number) {
                    break;
                }
                return objB.toString();
            case "tenderType":
                objB = bVar.l();
                if (objB == null) {
                    return null;
                }
                size = arrayList2.size();
                while (i < size) {
                    String str13 = (String) arrayList2.get(i);
                    mapW = w(objB);
                    if (mapW != null) {
                        return null;
                    }
                }
                if (objB instanceof String) {
                    return (String) objB;
                }
                if (objB instanceof Number) {
                    break;
                }
                return objB.toString();
            case "GIFT_CARD_PARCEL":
                objB = bVar.f();
                if (objB == null) {
                    return null;
                }
                size = arrayList2.size();
                while (i < size) {
                    String str14 = (String) arrayList2.get(i);
                    mapW = w(objB);
                    if (mapW != null) {
                        return null;
                    }
                }
                if (objB instanceof String) {
                    return (String) objB;
                }
                if (objB instanceof Number) {
                    break;
                }
                return objB.toString();
            case "validationErrors":
                objB = bVar.m();
                if (objB == null) {
                    return null;
                }
                size = arrayList2.size();
                while (i < size) {
                    String str15 = (String) arrayList2.get(i);
                    mapW = w(objB);
                    if (mapW != null) {
                        return null;
                    }
                }
                if (objB instanceof String) {
                    return (String) objB;
                }
                if (objB instanceof Number) {
                    break;
                }
                return objB.toString();
            case "walletApp":
                objB = bVar.n();
                if (objB == null) {
                    return null;
                }
                size = arrayList2.size();
                while (i < size) {
                    String str16 = (String) arrayList2.get(i);
                    mapW = w(objB);
                    if (mapW != null) {
                        return null;
                    }
                }
                if (objB instanceof String) {
                    return (String) objB;
                }
                if (objB instanceof Number) {
                    break;
                }
                return objB.toString();
            case "CREDIT_CARD":
                objB = bVar.a();
                if (objB == null) {
                    return null;
                }
                size = arrayList2.size();
                while (i < size) {
                    String str17 = (String) arrayList2.get(i);
                    mapW = w(objB);
                    if (mapW != null) {
                        return null;
                    }
                }
                if (objB instanceof String) {
                    return (String) objB;
                }
                if (objB instanceof Number) {
                    break;
                }
                return objB.toString();
            default:
                if (str2.equals("creditCardBrand")) {
                    objB = bVar.b();
                    if (objB == null) {
                        return null;
                    }
                    size = arrayList2.size();
                    for (i = 1; i < size; i++) {
                        String str18 = (String) arrayList2.get(i);
                        mapW = w(objB);
                        if (mapW != null || (objB = mapW.get(str18)) == null) {
                            return null;
                        }
                    }
                    if (objB instanceof String) {
                        return (String) objB;
                    }
                    if (!(objB instanceof Number) || (objB instanceof Boolean)) {
                        return objB.toString();
                    }
                    return null;
                }
                return null;
        }
    }

    private static final Map<?, ?> w(Object obj) {
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    public static final String x(f30.b bVar, String str) {
        String str2;
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(str, "errKey");
        Object obj = bVar.g().get("suggested");
        Map map = obj instanceof Map ? (Map) obj : null;
        if (map != null && (str2 = (String) map.get(str)) != null) {
            return str2;
        }
        Object obj2 = bVar.g().get("suggested");
        Map map2 = obj2 instanceof Map ? (Map) obj2 : null;
        if (map2 != null) {
            return (String) map2.get("fallback-system-failure");
        }
        return null;
    }

    public static final String y(f30.b bVar, g30.b bVar2) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        if (bVar2 == g30.b.GC) {
            Map<String, ?> mapE = bVar.e();
            if (!(mapE instanceof Map)) {
                mapE = null;
            }
            Object obj = mapE != null ? mapE.get("declinedCard") : null;
            Map map = obj instanceof Map ? (Map) obj : null;
            if (map != null) {
                return (String) map.get("payment");
            }
            return null;
        }
        Map<String, ?> mapK = bVar.k();
        if (!(mapK instanceof Map)) {
            mapK = null;
        }
        Object obj2 = mapK != null ? mapK.get("declinedCard") : null;
        Map map2 = obj2 instanceof Map ? (Map) obj2 : null;
        if (map2 != null) {
            return (String) map2.get("payment");
        }
        return null;
    }

    public static final String z(f30.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Object obj = bVar.a().get("walletLimitReachedSingular");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }
}
