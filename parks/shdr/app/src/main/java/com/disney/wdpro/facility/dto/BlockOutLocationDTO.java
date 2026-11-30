package com.disney.wdpro.facility.dto;

import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class BlockOutLocationDTO {
    private List<BlockOutDTO> blockouts;
    private String id;

    public static class BlockOutDTO {
        private List<String> date;
        private String type;

        public List<String> getDates() {
            return this.date;
        }

        public String getType() {
            return this.type;
        }
    }

    public List<BlockOutDTO> getBlockouts() {
        return this.blockouts;
    }

    public String getId() {
        return this.id;
    }
}
