package com.disney.wdpro.eservices_ui.olci.data.dto.content;

import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bm\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012(\b\u0002\u0010\u0004\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005j\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0006\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J)\u0010\u0019\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005j\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0006HÆ\u0003J\u0011\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J\u0011\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\fHÆ\u0003Jm\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032(\b\u0002\u0010\u0004\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005j\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R1\u0010\u0004\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005j\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006$"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/Module;", "", "id", "", "sections", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "descriptions", "", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/Description;", "childrenModule", "media", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/Media;", "<init>", "(Ljava/lang/String;Ljava/util/HashMap;Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/Media;)V", "getId", "()Ljava/lang/String;", "getSections", "()Ljava/util/HashMap;", "getDescriptions", "()Ljava/util/List;", "getChildrenModule", "getMedia", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/Media;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Module {
    public static final int $stable = 8;

    @SerializedName("modules")
    @Nullable
    private final List<Module> childrenModule;

    @Nullable
    private final List<Description> descriptions;

    @NotNull
    private final String id;

    @Nullable
    private final Media media;

    @Nullable
    private final HashMap<String, String> sections;

    @JvmOverloads
    public Module() {
        this(null, null, null, null, null, 31, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Module copy$default(Module module, String str, HashMap map, List list, List list2, Media media, int i, Object obj) {
        if ((i & 1) != 0) {
            str = module.id;
        }
        if ((i & 2) != 0) {
            map = module.sections;
        }
        if ((i & 4) != 0) {
            list = module.descriptions;
        }
        if ((i & 8) != 0) {
            list2 = module.childrenModule;
        }
        if ((i & 16) != 0) {
            media = module.media;
        }
        Media media2 = media;
        List list3 = list;
        return module.copy(str, map, list3, list2, media2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final HashMap<String, String> component2() {
        return this.sections;
    }

    @Nullable
    public final List<Description> component3() {
        return this.descriptions;
    }

    @Nullable
    public final List<Module> component4() {
        return this.childrenModule;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Media getMedia() {
        return this.media;
    }

    @NotNull
    public final Module copy(@NotNull String id, @Nullable HashMap<String, String> sections, @Nullable List<Description> descriptions, @Nullable List<Module> childrenModule, @Nullable Media media) {
        Intrinsics.checkNotNullParameter(id, "id");
        return new Module(id, sections, descriptions, childrenModule, media);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Module)) {
            return false;
        }
        Module module = (Module) other;
        return Intrinsics.areEqual(this.id, module.id) && Intrinsics.areEqual(this.sections, module.sections) && Intrinsics.areEqual(this.descriptions, module.descriptions) && Intrinsics.areEqual(this.childrenModule, module.childrenModule) && Intrinsics.areEqual(this.media, module.media);
    }

    @Nullable
    public final List<Module> getChildrenModule() {
        return this.childrenModule;
    }

    @Nullable
    public final List<Description> getDescriptions() {
        return this.descriptions;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final Media getMedia() {
        return this.media;
    }

    @Nullable
    public final HashMap<String, String> getSections() {
        return this.sections;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        HashMap<String, String> map = this.sections;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        List<Description> list = this.descriptions;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<Module> list2 = this.childrenModule;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Media media = this.media;
        return iHashCode4 + (media != null ? media.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Module(id=" + this.id + ", sections=" + this.sections + ", descriptions=" + this.descriptions + ", childrenModule=" + this.childrenModule + ", media=" + this.media + ")";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public Module(@NotNull String str) {
        this(str, null, null, null, null, 30, null);
        Intrinsics.checkNotNullParameter(str, "id");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public Module(@NotNull String str, @Nullable HashMap<String, String> map) {
        this(str, map, null, null, null, 28, null);
        Intrinsics.checkNotNullParameter(str, "id");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public Module(@NotNull String str, @Nullable HashMap<String, String> map, @Nullable List<Description> list) {
        this(str, map, list, null, null, 24, null);
        Intrinsics.checkNotNullParameter(str, "id");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public Module(@NotNull String str, @Nullable HashMap<String, String> map, @Nullable List<Description> list, @Nullable List<Module> list2) {
        this(str, map, list, list2, null, 16, null);
        Intrinsics.checkNotNullParameter(str, "id");
    }

    @JvmOverloads
    public Module(@NotNull String str, @Nullable HashMap<String, String> map, @Nullable List<Description> list, @Nullable List<Module> list2, @Nullable Media media) {
        Intrinsics.checkNotNullParameter(str, "id");
        this.id = str;
        this.sections = map;
        this.descriptions = list;
        this.childrenModule = list2;
        this.media = media;
    }

    public /* synthetic */ Module(String str, HashMap map, List list, List list2, Media media, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? null : map, (i & 4) != 0 ? null : list, (i & 8) != 0 ? null : list2, (i & 16) != 0 ? null : media);
    }
}
