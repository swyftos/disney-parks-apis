package com.disney.wdpro.service.model.cag;

import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.service.model.CastAsGuest;
import com.disney.wdpro.service.utils.Constants;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.google.gson.annotations.SerializedName;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0016\u0018\u0000 \u001a2\u00020\u0001:\u0002\u0019\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\n\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\t¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/service/model/cag/AssignCastEntitlement;", "", "<init>", "()V", "atsGuest", "", "getAtsGuest", "()Ljava/lang/String;", "setAtsGuest", "(Ljava/lang/String;)V", "activeGuest", "getActiveGuest", "setActiveGuest", "visualId", "getVisualId", "setVisualId", Constants.LAST_NAME, "getLastName", "setLastName", CastAsGuest.GUEST_TYPE_PARTNER, "getPartner", "setPartner", "pernr", "getPernr", "setPernr", "SerializerForAssignCastEntitlement", "Companion", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AssignCastEntitlement {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("active-guest")
    @Nullable
    private String activeGuest;

    @SerializedName("ats-guest")
    @Nullable
    private String atsGuest;

    @Nullable
    private String lastName;

    @Nullable
    private String partner;

    @Nullable
    private String pernr;

    @Nullable
    private String visualId;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/service/model/cag/AssignCastEntitlement$Companion;", "", "<init>", "()V", "Lcom/disney/wdpro/httpclient/h;", "getDecoder", "()Lcom/disney/wdpro/httpclient/h;", "decoder", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final h getDecoder() {
            GsonBuilder gsonBuilder = new GsonBuilder();
            gsonBuilder.registerTypeAdapter(AssignCastEntitlement.class, new SerializerForAssignCastEntitlement());
            return new h.a(gsonBuilder);
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J \u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/service/model/cag/AssignCastEntitlement$SerializerForAssignCastEntitlement;", "Lcom/google/gson/JsonSerializer;", "Lcom/disney/wdpro/service/model/cag/AssignCastEntitlement;", "<init>", "()V", "serialize", "Lcom/google/gson/JsonElement;", "assignCastEntitlement", "type", "Ljava/lang/reflect/Type;", "jsc", "Lcom/google/gson/JsonSerializationContext;", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class SerializerForAssignCastEntitlement implements JsonSerializer<AssignCastEntitlement> {
        @NotNull
        public JsonElement serialize(@NotNull AssignCastEntitlement assignCastEntitlement, @NotNull Type type, @NotNull JsonSerializationContext jsc) {
            Intrinsics.checkNotNullParameter(assignCastEntitlement, "assignCastEntitlement");
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(jsc, "jsc");
            JsonObject jsonTree = new Gson().toJsonTree(assignCastEntitlement);
            Intrinsics.checkNotNull(jsonTree, "null cannot be cast to non-null type com.google.gson.JsonObject");
            JsonObject jsonObject = jsonTree;
            if (assignCastEntitlement.getPernr() == null) {
                jsonObject.remove("pernr");
                return jsonObject;
            }
            if (assignCastEntitlement.getLastName() == null) {
                jsonObject.remove(Constants.LAST_NAME);
            }
            return jsonObject;
        }
    }

    @Nullable
    public final String getActiveGuest() {
        return this.activeGuest;
    }

    @Nullable
    public final String getAtsGuest() {
        return this.atsGuest;
    }

    @Nullable
    public final String getLastName() {
        return this.lastName;
    }

    @Nullable
    public final String getPartner() {
        return this.partner;
    }

    @Nullable
    public final String getPernr() {
        return this.pernr;
    }

    @Nullable
    public final String getVisualId() {
        return this.visualId;
    }

    public final void setActiveGuest(@Nullable String str) {
        this.activeGuest = str;
    }

    public final void setAtsGuest(@Nullable String str) {
        this.atsGuest = str;
    }

    public final void setLastName(@Nullable String str) {
        this.lastName = str;
    }

    public final void setPartner(@Nullable String str) {
        this.partner = str;
    }

    public final void setPernr(@Nullable String str) {
        this.pernr = str;
    }

    public final void setVisualId(@Nullable String str) {
        this.visualId = str;
    }
}
