package com.disney.wdpro.ticketcommerce.couchbase;

import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0002\n\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/couchbase/CommercePricingModal;", "Ljava/io/Serializable;", "<init>", "()V", "strings", "Lcom/disney/wdpro/ticketcommerce/couchbase/CommercePricingModal$Strings;", "getStrings", "()Lcom/disney/wdpro/ticketcommerce/couchbase/CommercePricingModal$Strings;", "setStrings", "(Lcom/disney/wdpro/ticketcommerce/couchbase/CommercePricingModal$Strings;)V", "Strings", "Companion", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CommercePricingModal implements Serializable {
    private static final long serialVersionUID = -1;
    public Strings strings;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R&\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR&\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/couchbase/CommercePricingModal$Strings;", "Ljava/io/Serializable;", "<init>", "()V", "modsNativeDefaultItemBody", "", "", "getModsNativeDefaultItemBody", "()Ljava/util/Map;", "setModsNativeDefaultItemBody", "(Ljava/util/Map;)V", "modsNativeModalBody", "getModsNativeModalBody", "setModsNativeModalBody", "Companion", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Strings implements Serializable {
        private static final long serialVersionUID = -1;
        public Map<String, String> modsNativeDefaultItemBody;
        public Map<String, String> modsNativeModalBody;

        @NotNull
        public final Map<String, String> getModsNativeDefaultItemBody() {
            Map<String, String> map = this.modsNativeDefaultItemBody;
            if (map != null) {
                return map;
            }
            Intrinsics.throwUninitializedPropertyAccessException("modsNativeDefaultItemBody");
            return null;
        }

        @NotNull
        public final Map<String, String> getModsNativeModalBody() {
            Map<String, String> map = this.modsNativeModalBody;
            if (map != null) {
                return map;
            }
            Intrinsics.throwUninitializedPropertyAccessException("modsNativeModalBody");
            return null;
        }

        public final void setModsNativeDefaultItemBody(@NotNull Map<String, String> map) {
            Intrinsics.checkNotNullParameter(map, "<set-?>");
            this.modsNativeDefaultItemBody = map;
        }

        public final void setModsNativeModalBody(@NotNull Map<String, String> map) {
            Intrinsics.checkNotNullParameter(map, "<set-?>");
            this.modsNativeModalBody = map;
        }
    }

    @NotNull
    public final Strings getStrings() {
        Strings strings = this.strings;
        if (strings != null) {
            return strings;
        }
        Intrinsics.throwUninitializedPropertyAccessException("strings");
        return null;
    }

    public final void setStrings(@NotNull Strings strings) {
        Intrinsics.checkNotNullParameter(strings, "<set-?>");
        this.strings = strings;
    }
}
