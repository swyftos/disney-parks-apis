package wl0;

import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: wl0.a, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010 \n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u000eBa\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\n¢\u0006\u0004\b\f\u0010\rJx\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\nHÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0019\u001a\u0004\b\u001a\u0010\u0011R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\u0011R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b\u001d\u0010\u0011R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010\u0011R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u0019\u001a\u0004\b!\u0010\u0011\"\u0004\b\"\u0010#R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u0019\u001a\u0004\b%\u0010\u0011R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u0019\u001a\u0004\b'\u0010\u0011R#\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\n8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R&\u00103\u001a\b\u0012\u0004\u0012\u00020\u00020,8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b-\u0010.\u0012\u0004\b1\u00102\u001a\u0004\b/\u00100R,\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b4\u0010)\u0012\u0004\b6\u00102\u001a\u0004\b5\u0010+¨\u00068"}, d2 = {"Lwl0/a;", Utils.Str.EMPTY_STRING, Utils.Str.EMPTY_STRING, "nodeName", "nodeText", "nodeHtmlClass", "id", "href", "accessibilityLabel", "referencingPropertyName", Utils.Str.EMPTY_STRING, "attributes", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Lwl0/a;", "toString", "()Ljava/lang/String;", Utils.Str.EMPTY_STRING, "hashCode", "()I", "other", Utils.Str.EMPTY_STRING, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "c", "b", "getNodeText", "getNodeHtmlClass", "d", "getId", "e", "getHref", "setHref", "(Ljava/lang/String;)V", "f", "getAccessibilityLabel", "g", "getReferencingPropertyName", "h", "Ljava/util/Map;", "getAttributes", "()Ljava/util/Map;", Utils.Str.EMPTY_STRING, "i", "Ljava/util/List;", "getNodeTraits", "()Ljava/util/List;", "getNodeTraits$annotations", "()V", "nodeTraits", "j", "getSourceProperties", "getSourceProperties$annotations", "sourceProperties", "core_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
@SourceDebugExtension({"SMAP\nNodeInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NodeInfo.kt\nio/heap/core/api/model/NodeInfo\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,122:1\n1#2:123\n*E\n"})
public final /* data */ class NodeInfo {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final String nodeName;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    private final String nodeText;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    private final String nodeHtmlClass;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    private final String id;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    private String href;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    @Nullable
    private final String accessibilityLabel;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    @Nullable
    private final String referencingPropertyName;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    private final Map<String, String> attributes;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private final List<String> nodeTraits;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    private final Map<String, String> sourceProperties;

    /* JADX INFO: renamed from: wl0.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010%\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\t\u0010\u000bR\u0018\u0010\f\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u000bR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u000bR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u000bR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u000bR\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u000bR \u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lwl0/a$a;", Utils.Str.EMPTY_STRING, "<init>", "()V", Utils.Str.EMPTY_STRING, "nodeName", "b", "(Ljava/lang/String;)Lwl0/a$a;", "Lwl0/a;", "a", "()Lwl0/a;", "Ljava/lang/String;", "nodeText", "c", "nodeHtmlClass", "d", "id", "e", "href", "f", "accessibilityLabel", "g", "referencingPropertyName", Utils.Str.EMPTY_STRING, "h", "Ljava/util/Map;", "attributes", "core_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
    @SourceDebugExtension({"SMAP\nNodeInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NodeInfo.kt\nio/heap/core/api/model/NodeInfo$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,122:1\n1#2:123\n*E\n"})
    public static final class C0056a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private String nodeName;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @Nullable
        private String nodeText;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @Nullable
        private String nodeHtmlClass;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @Nullable
        private String id;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @Nullable
        private String href;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @Nullable
        private String accessibilityLabel;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        @Nullable
        private String referencingPropertyName;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        @NotNull
        private final Map<String, String> attributes = new LinkedHashMap();

        @NotNull
        public final NodeInfo a() {
            String str = this.nodeName;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nodeName");
                str = null;
            }
            return new NodeInfo(str, this.nodeText, this.nodeHtmlClass, this.id, this.href, this.accessibilityLabel, this.referencingPropertyName, this.attributes, null);
        }

        @NotNull
        public final C0056a b(@NotNull String nodeName) {
            Intrinsics.checkNotNullParameter(nodeName, "nodeName");
            this.nodeName = nodeName;
            return this;
        }
    }

    public /* synthetic */ NodeInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, str7, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NodeInfo b(NodeInfo nodeInfo, String str, String str2, String str3, String str4, String str5, String str6, String str7, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = nodeInfo.nodeName;
        }
        if ((i & 2) != 0) {
            str2 = nodeInfo.nodeText;
        }
        if ((i & 4) != 0) {
            str3 = nodeInfo.nodeHtmlClass;
        }
        if ((i & 8) != 0) {
            str4 = nodeInfo.id;
        }
        if ((i & 16) != 0) {
            str5 = nodeInfo.href;
        }
        if ((i & 32) != 0) {
            str6 = nodeInfo.accessibilityLabel;
        }
        if ((i & 64) != 0) {
            str7 = nodeInfo.referencingPropertyName;
        }
        if ((i & n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER) != 0) {
            map = nodeInfo.attributes;
        }
        String str8 = str7;
        Map map2 = map;
        String str9 = str5;
        String str10 = str6;
        return nodeInfo.a(str, str2, str3, str4, str9, str10, str8, map2);
    }

    @NotNull
    public final NodeInfo a(@NotNull String nodeName, @Nullable String nodeText, @Nullable String nodeHtmlClass, @Nullable String id, @Nullable String href, @Nullable String accessibilityLabel, @Nullable String referencingPropertyName, @NotNull Map<String, String> attributes) {
        Intrinsics.checkNotNullParameter(nodeName, "nodeName");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        return new NodeInfo(nodeName, nodeText, nodeHtmlClass, id, href, accessibilityLabel, referencingPropertyName, attributes);
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getNodeName() {
        return this.nodeName;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NodeInfo)) {
            return false;
        }
        NodeInfo nodeInfo = (NodeInfo) other;
        return Intrinsics.areEqual(this.nodeName, nodeInfo.nodeName) && Intrinsics.areEqual(this.nodeText, nodeInfo.nodeText) && Intrinsics.areEqual(this.nodeHtmlClass, nodeInfo.nodeHtmlClass) && Intrinsics.areEqual(this.id, nodeInfo.id) && Intrinsics.areEqual(this.href, nodeInfo.href) && Intrinsics.areEqual(this.accessibilityLabel, nodeInfo.accessibilityLabel) && Intrinsics.areEqual(this.referencingPropertyName, nodeInfo.referencingPropertyName) && Intrinsics.areEqual(this.attributes, nodeInfo.attributes);
    }

    public int hashCode() {
        int iHashCode = this.nodeName.hashCode() * 31;
        String str = this.nodeText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.nodeHtmlClass;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.id;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.href;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.accessibilityLabel;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.referencingPropertyName;
        return ((iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.attributes.hashCode();
    }

    @NotNull
    public String toString() {
        return "NodeInfo(nodeName=" + this.nodeName + ", nodeText=" + this.nodeText + ", nodeHtmlClass=" + this.nodeHtmlClass + ", id=" + this.id + ", href=" + this.href + ", accessibilityLabel=" + this.accessibilityLabel + ", referencingPropertyName=" + this.referencingPropertyName + ", attributes=" + this.attributes + ')';
    }

    private NodeInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, Map<String, String> map) {
        this.nodeName = str;
        this.nodeText = str2;
        this.nodeHtmlClass = str3;
        this.id = str4;
        this.href = str5;
        this.accessibilityLabel = str6;
        this.referencingPropertyName = str7;
        this.attributes = map;
        this.nodeTraits = CollectionsKt.emptyList();
        this.sourceProperties = MapsKt.emptyMap();
    }
}
