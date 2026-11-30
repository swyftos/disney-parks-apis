package com.adobe.marketing.mobile.edge.identity;

import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.NamedCollection;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class ProfileAttributeStore {
    private static final String LOG_SOURCE = "ProfileAttributeStore";
    private final NamedCollection collection;

    ProfileAttributeStore(NamedCollection namedCollection) {
        this.collection = namedCollection;
    }

    String getString(String str) {
        NamedCollection namedCollection = this.collection;
        if (namedCollection == null) {
            Log.warning("EdgeIdentity", LOG_SOURCE, "Profile attributes named collection is null. Unable to read key '" + str + "'.", new Object[0]);
            return null;
        }
        return namedCollection.getString(str, null);
    }

    void setString(String str, String str2) {
        NamedCollection namedCollection = this.collection;
        if (namedCollection == null) {
            Log.warning("EdgeIdentity", LOG_SOURCE, "Profile attributes named collection is null. Unable to write key '" + str + "'.", new Object[0]);
        } else if (str2 == null) {
            namedCollection.remove(str);
        } else {
            namedCollection.setString(str, str2);
        }
    }

    void remove(String str) {
        NamedCollection namedCollection = this.collection;
        if (namedCollection == null) {
            Log.warning("EdgeIdentity", LOG_SOURCE, "Profile attributes named collection is null. Unable to remove key '" + str + "'.", new Object[0]);
        } else {
            namedCollection.remove(str);
        }
    }

    void clearAll() {
        NamedCollection namedCollection = this.collection;
        if (namedCollection == null) {
            Log.warning("EdgeIdentity", LOG_SOURCE, "Profile attributes named collection is null. Unable to clear profile attributes.", new Object[0]);
        } else {
            namedCollection.removeAll();
        }
    }
}
