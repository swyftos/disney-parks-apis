package com.disney.hkdlcore.views.textIconList;

import android.os.Bundle;
import androidx.lifecycle.b1;
import androidx.navigation.y;
import com.couchbase.lite.internal.core.C4Constants;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class TextIconListFragmentArgs implements y {
    private final HashMap arguments;

    public static TextIconListFragmentArgs fromBundle(Bundle bundle) {
        TextIconListFragmentArgs textIconListFragmentArgs = new TextIconListFragmentArgs();
        bundle.setClassLoader(TextIconListFragmentArgs.class.getClassLoader());
        if (!bundle.containsKey("listOfTripleTitleNameContent")) {
            throw new IllegalArgumentException("Required argument \"listOfTripleTitleNameContent\" is missing and does not have an android:defaultValue");
        }
        String string = bundle.getString("listOfTripleTitleNameContent");
        if (string == null) {
            throw new IllegalArgumentException("Argument \"listOfTripleTitleNameContent\" is marked as non-null but was passed a null value.");
        }
        textIconListFragmentArgs.arguments.put("listOfTripleTitleNameContent", string);
        if (!bundle.containsKey("title")) {
            throw new IllegalArgumentException("Required argument \"title\" is missing and does not have an android:defaultValue");
        }
        String string2 = bundle.getString("title");
        if (string2 == null) {
            throw new IllegalArgumentException("Argument \"title\" is marked as non-null but was passed a null value.");
        }
        textIconListFragmentArgs.arguments.put("title", string2);
        if (!bundle.containsKey("maintenanceDomain")) {
            textIconListFragmentArgs.arguments.put("maintenanceDomain", C4Constants.LogDomain.DEFAULT);
            return textIconListFragmentArgs;
        }
        textIconListFragmentArgs.arguments.put("maintenanceDomain", bundle.getString("maintenanceDomain"));
        return textIconListFragmentArgs;
    }

    public static TextIconListFragmentArgs fromSavedStateHandle(b1 b1Var) {
        TextIconListFragmentArgs textIconListFragmentArgs = new TextIconListFragmentArgs();
        if (!b1Var.a("listOfTripleTitleNameContent")) {
            throw new IllegalArgumentException("Required argument \"listOfTripleTitleNameContent\" is missing and does not have an android:defaultValue");
        }
        String str = (String) b1Var.b("listOfTripleTitleNameContent");
        if (str == null) {
            throw new IllegalArgumentException("Argument \"listOfTripleTitleNameContent\" is marked as non-null but was passed a null value.");
        }
        textIconListFragmentArgs.arguments.put("listOfTripleTitleNameContent", str);
        if (!b1Var.a("title")) {
            throw new IllegalArgumentException("Required argument \"title\" is missing and does not have an android:defaultValue");
        }
        String str2 = (String) b1Var.b("title");
        if (str2 == null) {
            throw new IllegalArgumentException("Argument \"title\" is marked as non-null but was passed a null value.");
        }
        textIconListFragmentArgs.arguments.put("title", str2);
        if (!b1Var.a("maintenanceDomain")) {
            textIconListFragmentArgs.arguments.put("maintenanceDomain", C4Constants.LogDomain.DEFAULT);
            return textIconListFragmentArgs;
        }
        textIconListFragmentArgs.arguments.put("maintenanceDomain", (String) b1Var.b("maintenanceDomain"));
        return textIconListFragmentArgs;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        TextIconListFragmentArgs textIconListFragmentArgs = (TextIconListFragmentArgs) obj;
        if (this.arguments.containsKey("listOfTripleTitleNameContent") != textIconListFragmentArgs.arguments.containsKey("listOfTripleTitleNameContent")) {
            return false;
        }
        if (getListOfTripleTitleNameContent() == null ? textIconListFragmentArgs.getListOfTripleTitleNameContent() != null : !getListOfTripleTitleNameContent().equals(textIconListFragmentArgs.getListOfTripleTitleNameContent())) {
            return false;
        }
        if (this.arguments.containsKey("title") != textIconListFragmentArgs.arguments.containsKey("title")) {
            return false;
        }
        if (getTitle() == null ? textIconListFragmentArgs.getTitle() != null : !getTitle().equals(textIconListFragmentArgs.getTitle())) {
            return false;
        }
        if (this.arguments.containsKey("maintenanceDomain") != textIconListFragmentArgs.arguments.containsKey("maintenanceDomain")) {
            return false;
        }
        return getMaintenanceDomain() == null ? textIconListFragmentArgs.getMaintenanceDomain() == null : getMaintenanceDomain().equals(textIconListFragmentArgs.getMaintenanceDomain());
    }

    public String getListOfTripleTitleNameContent() {
        return (String) this.arguments.get("listOfTripleTitleNameContent");
    }

    public String getMaintenanceDomain() {
        return (String) this.arguments.get("maintenanceDomain");
    }

    public String getTitle() {
        return (String) this.arguments.get("title");
    }

    public int hashCode() {
        return (((((getListOfTripleTitleNameContent() != null ? getListOfTripleTitleNameContent().hashCode() : 0) + 31) * 31) + (getTitle() != null ? getTitle().hashCode() : 0)) * 31) + (getMaintenanceDomain() != null ? getMaintenanceDomain().hashCode() : 0);
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        if (this.arguments.containsKey("listOfTripleTitleNameContent")) {
            bundle.putString("listOfTripleTitleNameContent", (String) this.arguments.get("listOfTripleTitleNameContent"));
        }
        if (this.arguments.containsKey("title")) {
            bundle.putString("title", (String) this.arguments.get("title"));
        }
        if (this.arguments.containsKey("maintenanceDomain")) {
            bundle.putString("maintenanceDomain", (String) this.arguments.get("maintenanceDomain"));
            return bundle;
        }
        bundle.putString("maintenanceDomain", C4Constants.LogDomain.DEFAULT);
        return bundle;
    }

    public b1 toSavedStateHandle() {
        b1 b1Var = new b1();
        if (this.arguments.containsKey("listOfTripleTitleNameContent")) {
            b1Var.d("listOfTripleTitleNameContent", (String) this.arguments.get("listOfTripleTitleNameContent"));
        }
        if (this.arguments.containsKey("title")) {
            b1Var.d("title", (String) this.arguments.get("title"));
        }
        if (this.arguments.containsKey("maintenanceDomain")) {
            b1Var.d("maintenanceDomain", (String) this.arguments.get("maintenanceDomain"));
            return b1Var;
        }
        b1Var.d("maintenanceDomain", C4Constants.LogDomain.DEFAULT);
        return b1Var;
    }

    public String toString() {
        return "TextIconListFragmentArgs{listOfTripleTitleNameContent=" + getListOfTripleTitleNameContent() + ", title=" + getTitle() + ", maintenanceDomain=" + getMaintenanceDomain() + "}";
    }

    private TextIconListFragmentArgs() {
        this.arguments = new HashMap();
    }

    public static final class Builder {
        private final HashMap arguments;

        public Builder(TextIconListFragmentArgs textIconListFragmentArgs) {
            HashMap map = new HashMap();
            this.arguments = map;
            map.putAll(textIconListFragmentArgs.arguments);
        }

        public TextIconListFragmentArgs build() {
            return new TextIconListFragmentArgs(this.arguments);
        }

        public String getListOfTripleTitleNameContent() {
            return (String) this.arguments.get("listOfTripleTitleNameContent");
        }

        public String getMaintenanceDomain() {
            return (String) this.arguments.get("maintenanceDomain");
        }

        public String getTitle() {
            return (String) this.arguments.get("title");
        }

        public Builder setListOfTripleTitleNameContent(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"listOfTripleTitleNameContent\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("listOfTripleTitleNameContent", str);
            return this;
        }

        public Builder setMaintenanceDomain(String str) {
            this.arguments.put("maintenanceDomain", str);
            return this;
        }

        public Builder setTitle(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"title\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("title", str);
            return this;
        }

        public Builder(String str, String str2) {
            HashMap map = new HashMap();
            this.arguments = map;
            if (str != null) {
                map.put("listOfTripleTitleNameContent", str);
                if (str2 != null) {
                    map.put("title", str2);
                    return;
                }
                throw new IllegalArgumentException("Argument \"title\" is marked as non-null but was passed a null value.");
            }
            throw new IllegalArgumentException("Argument \"listOfTripleTitleNameContent\" is marked as non-null but was passed a null value.");
        }
    }

    private TextIconListFragmentArgs(HashMap map) {
        HashMap map2 = new HashMap();
        this.arguments = map2;
        map2.putAll(map);
    }
}
