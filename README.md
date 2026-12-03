# RawKelp

## 日本語

生の昆布を手に持ち、空中に向かって右クリックを長押しすると食べられる。すでに持っている昆布も対象。生・乾燥のどちらも満腹時は食べられない。

Paper・Folia の Minecraft 1.21.4〜26.3 のうち、各サーバーの公式ビルドがあるバージョンが対象。

1. [Releases](https://github.com/mituba4154/RawKelp/releases/latest) から JAR をダウンロードし、サーバーの `plugins/` に入れる。
2. サーバーを起動すると `plugins/RawKelp/config.yml` が生成される。
3. 設定を変更したらサーバーを再起動する。

| アイテム | 満腹度 `nutrition` | 隠し満腹度 `saturation` |
|---|---:|---:|
| 生の昆布 `raw-kelp` | 1 | 0.2 |
| 乾燥した昆布 `dried-kelp` | 1 | 0.6 |

乾燥した昆布の初期値はバニラと同じ。満腹度1ポイントは空腹ゲージ半目盛り。両方の値を0〜20の範囲で設定でき、満腹度は整数で指定する。設定を変えると、プレイヤーのインベントリにある昆布はログイン時またはスロット更新時に新しい値になる。コンポーネントが異なる昆布は、更新されるまで別スタックになる場合がある。

JDK 21 以上と Maven を使い、`mvn package` で `target/RawKelp-1.0.0.jar` をビルドできる。

## English

Hold raw kelp and hold right-click while aiming at the air to eat it. Existing kelp works as well. Both types can be eaten when the hunger bar is below full.

RawKelp targets official Paper and Folia builds for Minecraft 1.21.4 through 26.3.

1. Download the JAR from the [latest release](https://github.com/mituba4154/RawKelp/releases/latest) and place it in the server's `plugins/` directory.
2. Start the server to generate `plugins/RawKelp/config.yml`.
3. Restart the server after changing the configuration.

| Item | Nutrition | Saturation |
|---|---:|---:|
| Raw kelp (`raw-kelp`) | 1 | 0.2 |
| Dried kelp (`dried-kelp`) | 1 | 0.6 |

Dried kelp uses vanilla values by default. One nutrition point is half a drumstick. Both settings accept values from 0 to 20, with whole numbers for nutrition. After a configuration change, kelp in player inventories gets the new values on login or when its slot changes. Kelp with different components may remain in separate stacks until updated.

Build with JDK 21 or newer and Maven. Running `mvn package` creates `target/RawKelp-1.0.0.jar`.

## License

[GNU Affero General Public License v3.0 only](LICENSE).
