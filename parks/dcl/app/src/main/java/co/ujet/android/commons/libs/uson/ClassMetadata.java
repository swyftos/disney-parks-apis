package co.ujet.android.commons.libs.uson;

import java.lang.reflect.Field;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class ClassMetadata {
    private ArrayList<Field> fields;
    private ArrayList<String> serializedNames;

    void add(Field field, String str) {
        if (this.fields == null) {
            this.fields = new ArrayList<>();
            this.serializedNames = new ArrayList<>();
        }
        this.fields.add(field);
        this.serializedNames.add(str);
    }

    public Field getField(int i) {
        return this.fields.get(i);
    }

    public String getSerializedName(int i) {
        return this.serializedNames.get(i);
    }

    public int size() {
        ArrayList<Field> arrayList = this.fields;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }
}
