package disney.com.stickies.lib.parser;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import disney.com.stickies.lib.beans.Emo;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class EmoTypeAdapter extends TypeAdapter<Emo> {
    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, Emo emo) throws IOException {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: read */
    public Emo read2(JsonReader jsonReader) throws IOException {
        Emo emo = new Emo();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "id":
                    emo.setCode(jsonReader.nextString().toLowerCase());
                    break;
                case "icon":
                    emo.setUrl(jsonReader.nextString());
                    break;
                case "sort":
                    emo.setSortNumber(Integer.valueOf(jsonReader.nextInt()));
                    break;
                case "title":
                    emo.setName(jsonReader.nextString());
                    break;
            }
        }
        jsonReader.endObject();
        return emo;
    }
}
