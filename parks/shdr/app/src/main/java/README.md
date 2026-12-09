# Decompiled source — Shanghai Disney Resort (`com.disney.shanghaidisneyland_goo` v14.1)

**Reverse-engineered** code of the SHDR app, obtained **100% statically** (no device, no root):

1. The APK is packed with **SecNeo / Bangcle** — but SecNeo only masks the first 128 KB of each DEX.
2. The 6 real DEX files were reconstructed with [`../../../../tools/secneo_dex_unpack.py`](../../../../tools/secneo_dex_unpack.py) (header + `string_ids` reconstruction from the `map_list`).
3. `jadx 1.5.6` decompilation: `jadx --no-res --no-debug-info -d . out/classes*.dex`.

**Scope:** only the application code **`com/disney/**`** is kept (`com.disney.wdpro.*` = the Disney WDPR platform localized for China, `com.disney.shdr.*`, `com.disney.shanghaidisneyland_goo` = `R` resources). The decompiled third-party SDKs (androidx, baidu, alipay, aliyun, tencent, sensorsdata, bouncycastle, cocos, meicam…) have been **removed** (noise, not specific to SHDR).

**Details of the APIs reconstructed from this code:** see [`../../../SHDR_API_SPEC.md`](../../../SHDR_API_SPEC.md) §9 (Code-Backed API Reference).

> ⚠️ jadx decompilation: synthetic variable names, some bodies with a few residual errors (`jadx` reported a low error rate). The small DEX files (`classes6/7`) have a larger encrypted portion → partial classes; the key application code is in the large DEX files. Educational / interoperability project.
