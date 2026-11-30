package ed;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class s implements h {
    private static final String a = "s";

    s() {
    }

    @Override // ed.h
    public v a(String str) {
        if (str == null || str.isEmpty()) {
            t.b("Services", a, String.format("Failed to create an instance of NamedCollection with name - %s: the collection name is null or empty.", str), new Object[0]);
            return null;
        }
        Context applicationContext = k0.f().a().getApplicationContext();
        if (applicationContext == null) {
            t.b("Services", a, String.format("Failed to create an instance of NamedCollection with name - %s: the ApplicationContext is null", str), new Object[0]);
            return null;
        }
        SharedPreferences sharedPreferences = applicationContext.getSharedPreferences(str, 0);
        SharedPreferences.Editor editorEdit = sharedPreferences != null ? sharedPreferences.edit() : null;
        if (sharedPreferences != null && editorEdit != null) {
            return new l0(sharedPreferences, editorEdit);
        }
        t.b("Services", a, "Failed to create a valid SharedPreferences object or SharedPreferences.Editor object", new Object[0]);
        return null;
    }
}
