package com.adobe.marketing.mobile.edge.identity;

import co.ujet.android.ui.adapters.viewholders.ContentCardViewHolder;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.DataReaderException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public final class IdentityItem {
    private static final String LOG_SOURCE = "IdentityItem";
    private final AuthenticatedState authenticatedState;
    private final String id;
    private final boolean primary;

    public IdentityItem(String str, AuthenticatedState authenticatedState, boolean z) {
        if (str == null) {
            throw new IllegalArgumentException("id must be non-null");
        }
        this.id = str;
        this.authenticatedState = authenticatedState == null ? AuthenticatedState.AMBIGUOUS : authenticatedState;
        this.primary = z;
    }

    public IdentityItem(String str) {
        this(str, AuthenticatedState.AMBIGUOUS, false);
    }

    public IdentityItem(IdentityItem identityItem) {
        this(identityItem.id, identityItem.authenticatedState, identityItem.primary);
    }

    public String getId() {
        return this.id;
    }

    public AuthenticatedState getAuthenticatedState() {
        return this.authenticatedState;
    }

    public boolean isPrimary() {
        return this.primary;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("{\"id\": \"");
        sb.append(this.id);
        sb.append("\", \"");
        sb.append("authenticatedState");
        sb.append("\": \"");
        AuthenticatedState authenticatedState = this.authenticatedState;
        sb.append(authenticatedState == null ? "null" : authenticatedState.getName());
        sb.append("\", \"");
        sb.append(ContentCardViewHolder.PRIMARY_BUTTON);
        sb.append("\": ");
        sb.append(this.primary);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || IdentityItem.class != obj.getClass()) {
            return false;
        }
        return this.id.equalsIgnoreCase(((IdentityItem) obj).id);
    }

    public int hashCode() {
        return Objects.hash(this.id);
    }

    Map<String, Object> toObjectMap() {
        HashMap map = new HashMap();
        String str = this.id;
        if (str != null) {
            map.put("id", str);
        }
        AuthenticatedState authenticatedState = this.authenticatedState;
        if (authenticatedState != null) {
            map.put("authenticatedState", authenticatedState.getName());
        } else {
            map.put("authenticatedState", AuthenticatedState.AMBIGUOUS.getName());
        }
        map.put(ContentCardViewHolder.PRIMARY_BUTTON, Boolean.valueOf(this.primary));
        return map;
    }

    static IdentityItem fromData(Map<String, Object> map) {
        if (map == null) {
            return null;
        }
        try {
            return new IdentityItem(DataReader.getString(map, "id"), AuthenticatedState.fromString(DataReader.optString(map, "authenticatedState", AuthenticatedState.AMBIGUOUS.getName())), DataReader.optBoolean(map, ContentCardViewHolder.PRIMARY_BUTTON, false));
        } catch (DataReaderException unused) {
            Log.debug("EdgeIdentity", LOG_SOURCE, "Failed to create IdentityItem from data.", new Object[0]);
            return null;
        } catch (IllegalArgumentException e) {
            Log.debug("EdgeIdentity", LOG_SOURCE, "Failed to create IdentityItem from data as 'id' is null. %s", e.getLocalizedMessage());
            return null;
        }
    }
}
