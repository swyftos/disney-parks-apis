package com.disney.hkdlcore.views.textInstruction;

import android.os.Bundle;
import androidx.lifecycle.b1;
import androidx.navigation.y;
import com.couchbase.lite.internal.core.C4Constants;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class TextInstructionFragmentArgs implements y {
    private final HashMap arguments;

    public static TextInstructionFragmentArgs fromBundle(Bundle bundle) {
        TextInstructionFragmentArgs textInstructionFragmentArgs = new TextInstructionFragmentArgs();
        bundle.setClassLoader(TextInstructionFragmentArgs.class.getClassLoader());
        if (!bundle.containsKey("title")) {
            throw new IllegalArgumentException("Required argument \"title\" is missing and does not have an android:defaultValue");
        }
        String string = bundle.getString("title");
        if (string == null) {
            throw new IllegalArgumentException("Argument \"title\" is marked as non-null but was passed a null value.");
        }
        textInstructionFragmentArgs.arguments.put("title", string);
        if (!bundle.containsKey("contentUrl")) {
            throw new IllegalArgumentException("Required argument \"contentUrl\" is missing and does not have an android:defaultValue");
        }
        String string2 = bundle.getString("contentUrl");
        if (string2 == null) {
            throw new IllegalArgumentException("Argument \"contentUrl\" is marked as non-null but was passed a null value.");
        }
        textInstructionFragmentArgs.arguments.put("contentUrl", string2);
        if (!bundle.containsKey("maintenanceDomain")) {
            textInstructionFragmentArgs.arguments.put("maintenanceDomain", C4Constants.LogDomain.DEFAULT);
            return textInstructionFragmentArgs;
        }
        textInstructionFragmentArgs.arguments.put("maintenanceDomain", bundle.getString("maintenanceDomain"));
        return textInstructionFragmentArgs;
    }

    public static TextInstructionFragmentArgs fromSavedStateHandle(b1 b1Var) {
        TextInstructionFragmentArgs textInstructionFragmentArgs = new TextInstructionFragmentArgs();
        if (!b1Var.a("title")) {
            throw new IllegalArgumentException("Required argument \"title\" is missing and does not have an android:defaultValue");
        }
        String str = (String) b1Var.b("title");
        if (str == null) {
            throw new IllegalArgumentException("Argument \"title\" is marked as non-null but was passed a null value.");
        }
        textInstructionFragmentArgs.arguments.put("title", str);
        if (!b1Var.a("contentUrl")) {
            throw new IllegalArgumentException("Required argument \"contentUrl\" is missing and does not have an android:defaultValue");
        }
        String str2 = (String) b1Var.b("contentUrl");
        if (str2 == null) {
            throw new IllegalArgumentException("Argument \"contentUrl\" is marked as non-null but was passed a null value.");
        }
        textInstructionFragmentArgs.arguments.put("contentUrl", str2);
        if (!b1Var.a("maintenanceDomain")) {
            textInstructionFragmentArgs.arguments.put("maintenanceDomain", C4Constants.LogDomain.DEFAULT);
            return textInstructionFragmentArgs;
        }
        textInstructionFragmentArgs.arguments.put("maintenanceDomain", (String) b1Var.b("maintenanceDomain"));
        return textInstructionFragmentArgs;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        TextInstructionFragmentArgs textInstructionFragmentArgs = (TextInstructionFragmentArgs) obj;
        if (this.arguments.containsKey("title") != textInstructionFragmentArgs.arguments.containsKey("title")) {
            return false;
        }
        if (getTitle() == null ? textInstructionFragmentArgs.getTitle() != null : !getTitle().equals(textInstructionFragmentArgs.getTitle())) {
            return false;
        }
        if (this.arguments.containsKey("contentUrl") != textInstructionFragmentArgs.arguments.containsKey("contentUrl")) {
            return false;
        }
        if (getContentUrl() == null ? textInstructionFragmentArgs.getContentUrl() != null : !getContentUrl().equals(textInstructionFragmentArgs.getContentUrl())) {
            return false;
        }
        if (this.arguments.containsKey("maintenanceDomain") != textInstructionFragmentArgs.arguments.containsKey("maintenanceDomain")) {
            return false;
        }
        return getMaintenanceDomain() == null ? textInstructionFragmentArgs.getMaintenanceDomain() == null : getMaintenanceDomain().equals(textInstructionFragmentArgs.getMaintenanceDomain());
    }

    public String getContentUrl() {
        return (String) this.arguments.get("contentUrl");
    }

    public String getMaintenanceDomain() {
        return (String) this.arguments.get("maintenanceDomain");
    }

    public String getTitle() {
        return (String) this.arguments.get("title");
    }

    public int hashCode() {
        return (((((getTitle() != null ? getTitle().hashCode() : 0) + 31) * 31) + (getContentUrl() != null ? getContentUrl().hashCode() : 0)) * 31) + (getMaintenanceDomain() != null ? getMaintenanceDomain().hashCode() : 0);
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        if (this.arguments.containsKey("title")) {
            bundle.putString("title", (String) this.arguments.get("title"));
        }
        if (this.arguments.containsKey("contentUrl")) {
            bundle.putString("contentUrl", (String) this.arguments.get("contentUrl"));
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
        if (this.arguments.containsKey("title")) {
            b1Var.d("title", (String) this.arguments.get("title"));
        }
        if (this.arguments.containsKey("contentUrl")) {
            b1Var.d("contentUrl", (String) this.arguments.get("contentUrl"));
        }
        if (this.arguments.containsKey("maintenanceDomain")) {
            b1Var.d("maintenanceDomain", (String) this.arguments.get("maintenanceDomain"));
            return b1Var;
        }
        b1Var.d("maintenanceDomain", C4Constants.LogDomain.DEFAULT);
        return b1Var;
    }

    public String toString() {
        return "TextInstructionFragmentArgs{title=" + getTitle() + ", contentUrl=" + getContentUrl() + ", maintenanceDomain=" + getMaintenanceDomain() + "}";
    }

    private TextInstructionFragmentArgs() {
        this.arguments = new HashMap();
    }

    public static final class Builder {
        private final HashMap arguments;

        public Builder(TextInstructionFragmentArgs textInstructionFragmentArgs) {
            HashMap map = new HashMap();
            this.arguments = map;
            map.putAll(textInstructionFragmentArgs.arguments);
        }

        public TextInstructionFragmentArgs build() {
            return new TextInstructionFragmentArgs(this.arguments);
        }

        public String getContentUrl() {
            return (String) this.arguments.get("contentUrl");
        }

        public String getMaintenanceDomain() {
            return (String) this.arguments.get("maintenanceDomain");
        }

        public String getTitle() {
            return (String) this.arguments.get("title");
        }

        public Builder setContentUrl(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"contentUrl\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("contentUrl", str);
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
                map.put("title", str);
                if (str2 != null) {
                    map.put("contentUrl", str2);
                    return;
                }
                throw new IllegalArgumentException("Argument \"contentUrl\" is marked as non-null but was passed a null value.");
            }
            throw new IllegalArgumentException("Argument \"title\" is marked as non-null but was passed a null value.");
        }
    }

    private TextInstructionFragmentArgs(HashMap map) {
        HashMap map2 = new HashMap();
        this.arguments = map2;
        map2.putAll(map);
    }
}
