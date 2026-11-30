package bd;

import ed.t;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0000\u0018\u00002\u00020\u0001:\u0001\u001bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010R \u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\n\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R$\u0010\u001a\u001a\u0004\u0018\u00010\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Lbd/g;", "Lbd/a;", "Lcd/b;", "data", "<init>", "(Lcd/b;)V", "", "templateIconListJsonString", "", "Lbd/g$a;", "B", "(Ljava/lang/String;)Ljava/util/List;", "Lorg/json/JSONObject;", "jsonObject", "A", "(Lorg/json/JSONObject;)Lbd/g$a;", "Ljava/lang/String;", "SELF_TAG", "Ljava/util/List;", "C", "()Ljava/util/List;", "templateItemList", "z", "()Ljava/lang/String;", "setCancelIcon$notificationbuilder_phoneRelease", "(Ljava/lang/String;)V", "cancelIcon", "a", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nMultiIconPushTemplate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiIconPushTemplate.kt\ncom/adobe/marketing/mobile/notificationbuilder/internal/templates/MultiIconPushTemplate\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,117:1\n1#2:118\n*E\n"})
public final class g extends a {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final String SELF_TAG;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final List<MultiIconTemplateItem> templateItemList;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private String cancelIcon;

    /* JADX INFO: renamed from: bd.g$a, reason: from toString */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0015\u0010\n¨\u0006\u0018"}, d2 = {"Lbd/g$a;", "", "", "iconUrl", "Lxc/e;", "actionType", "actionUri", "<init>", "(Ljava/lang/String;Lxc/e;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", "b", "Lxc/e;", "()Lxc/e;", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class MultiIconTemplateItem {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final String iconUrl;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final xc.e actionType;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private final String actionUri;

        public MultiIconTemplateItem(String str, xc.e eVar, String str2) {
            Intrinsics.checkNotNullParameter(str, "iconUrl");
            Intrinsics.checkNotNullParameter(eVar, "actionType");
            this.iconUrl = str;
            this.actionType = eVar;
            this.actionUri = str2;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final xc.e getActionType() {
            return this.actionType;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getActionUri() {
            return this.actionUri;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getIconUrl() {
            return this.iconUrl;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MultiIconTemplateItem)) {
                return false;
            }
            MultiIconTemplateItem multiIconTemplateItem = (MultiIconTemplateItem) other;
            return Intrinsics.areEqual(this.iconUrl, multiIconTemplateItem.iconUrl) && this.actionType == multiIconTemplateItem.actionType && Intrinsics.areEqual(this.actionUri, multiIconTemplateItem.actionUri);
        }

        public int hashCode() {
            int iHashCode = ((this.iconUrl.hashCode() * 31) + this.actionType.hashCode()) * 31;
            String str = this.actionUri;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "MultiIconTemplateItem(iconUrl=" + this.iconUrl + ", actionType=" + this.actionType + ", actionUri=" + this.actionUri + ')';
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(cd.b bVar) {
        super(bVar, null);
        Intrinsics.checkNotNullParameter(bVar, "data");
        this.SELF_TAG = "MultiIconNotificationTemplate";
        List<MultiIconTemplateItem> listB = B(bVar.a("adb_items"));
        if (listB == null) {
            throw new IllegalArgumentException("Required field \"adb_items\" is invalid.");
        }
        this.templateItemList = listB;
        if (listB.size() < 3 || listB.size() > 5) {
            throw new IllegalArgumentException("\"adb_items\" field must have 3 to 5 valid items");
        }
        String string = bVar.getString("adb_cancel_image");
        this.cancelIcon = string;
        if (string == null || string.length() == 0) {
            this.cancelIcon = "cross";
        }
    }

    private final MultiIconTemplateItem A(JSONObject jsonObject) {
        xc.e eVarValueOf;
        String string;
        try {
            String string2 = jsonObject.getString("img");
            if (string2 != null && string2.length() != 0) {
                String string3 = jsonObject.getString("type");
                if (string3 == null || string3.length() == 0) {
                    eVarValueOf = xc.e.NONE;
                } else {
                    Intrinsics.checkNotNullExpressionValue(string3, "actionTypeString");
                    eVarValueOf = xc.e.valueOf(string3);
                }
                if (eVarValueOf == xc.e.WEBURL || eVarValueOf == xc.e.DEEPLINK) {
                    string = jsonObject.getString("uri");
                    if (string != null) {
                        if (string.length() == 0) {
                        }
                    }
                    t.a("PushTemplates", this.SELF_TAG, "Uri is empty for action type " + eVarValueOf + ", cannot create icon item.", new Object[0]);
                    return null;
                }
                string = null;
                Intrinsics.checkNotNullExpressionValue(string2, "imageUri");
                return new MultiIconTemplateItem(string2, eVarValueOf, string);
            }
            t.a("PushTemplates", this.SELF_TAG, "Image uri is empty, cannot create icon item.", new Object[0]);
        } catch (Exception unused) {
        }
        return null;
    }

    private final List<MultiIconTemplateItem> B(String templateIconListJsonString) {
        if (templateIconListJsonString == null || templateIconListJsonString.length() == 0) {
            t.f("PushTemplates", this.SELF_TAG, "Exception in converting rating uri json string to json array, Error : templateIconList Json String is null or empty", new Object[0]);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(templateIconListJsonString);
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                Intrinsics.checkNotNullExpressionValue(jSONObject, "jsonObject");
                MultiIconTemplateItem multiIconTemplateItemA = A(jSONObject);
                if (multiIconTemplateItemA != null) {
                    arrayList.add(multiIconTemplateItemA);
                }
            }
            return arrayList;
        } catch (JSONException e) {
            t.a("PushTemplates", this.SELF_TAG, "Exception in converting template action json string to json array, Error : " + e.getLocalizedMessage(), new Object[0]);
            return null;
        }
    }

    public final List<MultiIconTemplateItem> C() {
        return this.templateItemList;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final String getCancelIcon() {
        return this.cancelIcon;
    }
}
