package io.flutter.plugins.sharedpreferences;

import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public interface SharedPreferencesListEncoder {
    List<String> decode(String str);

    String encode(List<String> list);
}
