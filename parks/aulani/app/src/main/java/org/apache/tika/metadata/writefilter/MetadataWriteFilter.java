package org.apache.tika.metadata.writefilter;

import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public interface MetadataWriteFilter extends Serializable {
    void add(String str, String str2, Map<String, String[]> map);

    void filterExisting(Map<String, String[]> map);

    void set(String str, String str2, Map<String, String[]> map);
}
