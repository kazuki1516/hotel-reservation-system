INSERT INTO prefectures (prefecture_id, prefecture_name)
VALUES
  (1, '北海道'),
  (2, '青森県'),
  (3, '岩手県'),
  (4, '宮城県'),
  (5, '秋田県'),
  (6, '山形県'),
  (7, '福島県'),
  (8, '茨城県'),
  (9, '栃木県'),
  (10, '群馬県'),
  (11, '埼玉県'),
  (12, '千葉県'),
  (13, '東京都'),
  (14, '神奈川県'),
  (15, '新潟県'),
  (16, '富山県'),
  (17, '石川県'),
  (18, '福井県'),
  (19, '山梨県'),
  (20, '長野県'),
  (21, '岐阜県'),
  (22, '静岡県'),
  (23, '愛知県'),
  (24, '三重県'),
  (25, '滋賀県'),
  (26, '京都府'),
  (27, '大阪府'),
  (28, '兵庫県'),
  (29, '奈良県'),
  (30, '和歌山県'),
  (31, '鳥取県'),
  (32, '島根県'),
  (33, '岡山県'),
  (34, '広島県'),
  (35, '山口県'),
  (36, '徳島県'),
  (37, '香川県'),
  (38, '愛媛県'),
  (39, '高知県'),
  (40, '福岡県'),
  (41, '佐賀県'),
  (42, '長崎県'),
  (43, '熊本県'),
  (44, '大分県'),
  (45, '宮崎県'),
  (46, '鹿児島県'),
  (47, '沖縄県');

INSERT INTO hotels (hotel_name, prefecture_id, access, image_pass) VALUES
('帝国ホテル',         13, '有楽町駅から徒歩5分', '/image/TIKKHotel.jpeg'),
('京都リバーサイドホテル', 26, '京都駅から徒歩5分', '/image/HotelFukuoka.jpeg'),
('札幌ステイホテル',       01, '札幌駅から徒歩8分', '/image/HotelFukuoka.jpeg'),
('ホテルOSAKA',          27, '大阪駅から徒歩6分', '/image/HotelFukuoka.jpeg'),
('横浜ベイホテル',        14, '横浜駅から徒歩5分', '/image/HotelFukuoka.jpeg'),
('福岡シティホテル',      40, '博多駅から徒歩9分', '/image/HotelFukuoka.jpeg');

INSERT INTO plans (hotel_id, plan_name, room_type, capacity, price, bed_type, meal_type) VALUES
(1, '【インペリアルフロア】デラックスツイン', 'デラックスツイン', 2, 22000, 'ツイン', '朝食付き'),
(1, '【インペリアルフロア】デラックスキング', 'デラックスキング', 2, 24000, 'キング', '朝食付き'),

-- 人気のビジネス向け
(1, 'ビジネス応援プラン（ポイント10%）', 'スーペリアシングル', 1, 15000, 'シングル', '朝食なし'),

-- カップル・記念日
(1, 'アニバーサリープラン【特製ケーキ付き】', 'デラックスダブル', 2, 26000, 'ダブル', '朝食付き'),
(1, '【夜景確約】プレミアムカップルステイ', 'デラックスキング', 2, 28000, 'キング', '朝食なし'),

-- ファミリー向け
(1, 'ファミリーステイ（添い寝無料）', 'スーペリアツイン', 3, 18000, 'ツイン', '朝食なし'),

-- 連泊特価
(1, '2連泊割引プラン', 'モデレートツイン', 2, 18500, 'ツイン', '朝食付き'),

-- 朝食をこだわりたい層向け
(1, '【口コミ高評価】フレンチダイニング朝食付き', 'スーペリアツイン', 2, 23000, 'ツイン', '朝食付き'),

-- 仕事終わり向け
(1, 'レイトチェックイン（20時以降）割引プラン', 'モデレートダブル', 2, 16000, 'ダブル', '朝食なし'),

-- 早割
(1, '早割30（30日前までの予約）', 'スーペリアキング', 2, 17000, 'キング', '朝食なし'),

-- スイート体験
(1, '【限定】ジュニアスイート体験プラン', 'ジュニアスイート', 2, 45000, 'キング', '朝食付き'),
(1, '朝食付きプラン',   'モデレートツイン', 2, 11800, 'ツイン',     '朝食付き'),
(2, '素泊まりプラン',   'スーペリアダブル', 2, 10500, 'ダブル',     '朝食なし'),
(2, '連泊割プラン',     'スーペリアダブル', 2,  9500, 'ダブル',     '朝食付き'),
(3, 'ファミリープラン', 'トリプル',         4, 15000, 'トリプル',   '朝食付き'),
(4, 'カップルプラン',   'ダブル',           2, 12000, 'ダブル',     '朝食付き'),
(5, '早割プラン',       'セミダブル',       2,  8800, 'セミダブル', '朝食なし'),
(6, '朝食付きプラン',   'スタンダードツイン',2, 11000,'ツイン',     '朝食付き');

insert into
  users (email, password)
values
  (
    'sample@sample.jp',
    '$2a$08$hBocxV325GV9RKzHR.lHreJr8DsMrkg6vg0kRTbNnBvUFknu670GC'
  );

insert into
  users (email, password)
values
  (
    'fuji1516@gmail.com',
    '$2a$08$hBocxV325GV9RKzHR.lHreJr8DsMrkg6vg0kRTbNnBvUFknu670GC'
  );

INSERT INTO
  reservations (
    user_id,
    plan_id,
    guests,
    check_in_date,
    check_out_date,
    total_price,
    last_name,
    first_name,
    last_kana,
    first_kana,
    phone,
    zip_first3,
    zip_last4,
    address,
    canceled
  )
VALUES
  (
    1,
    2,
    2,
    '2025-09-10',
    '2025-09-12',
    47200,
    '山田',
    '太郎',
    'ヤマダ',
    'タロウ',
    '03-1234-5678',
    '150',
    '0001',
    '東京都渋谷区桜丘町26-1 サクラハイツ101',
    FALSE
  );

-- 2) 山田 太郎 さんが 京都リバーサイド「連泊割プラン」を 2泊2名
INSERT INTO
  reservations (
    user_id,
    plan_id,
    guests,
    check_in_date,
    check_out_date,
    total_price,
    last_name,
    first_name,
    last_kana,
    first_kana,
    phone,
    zip_first3,
    zip_last4,
    address,
    canceled
  )
VALUES
  (
    1,
    4,
    2,
    '2025-10-05',
    '2025-10-07',
    38000,
    '山田',
    '太郎',
    'ヤマダ',
    'タロウ',
    '075-234-5678',
    '600',
    '8216',
    '京都府京都市下京区東塩小路町590-2 リバービュー京都302',
    FALSE
  );

-- 3) 鈴木 花子 さんが 札幌ステイ「ファミリープラン」を 1泊3名
INSERT INTO
  reservations (
    user_id,
    plan_id,
    guests,
    check_in_date,
    check_out_date,
    total_price,
    last_name,
    first_name,
    last_kana,
    first_kana,
    phone,
    zip_first3,
    zip_last4,
    address,
    canceled
  )
VALUES
  (
    2,
    4,
    3,
    '2025-08-20',
    '2025-08-21',
    45000,
    '鈴木',
    '花子',
    'スズキ',
    'ハナコ',
    '011-345-6789',
    '060',
    '0042',
    '北海道札幌市中央区大通西5丁目10-3 北都マンション5F',
    FALSE
  );

-- 4) 山田 太郎 さんの過去予約（素泊まりプラン 1泊2名）
INSERT INTO
  reservations (
    user_id,
    plan_id,
    guests,
    check_in_date,
    check_out_date,
    total_price,
    last_name,
    first_name,
    last_kana,
    first_kana,
    phone,
    zip_first3,
    zip_last4,
    address,
    canceled
  )
VALUES
  (
    1,
    3,
    2,
    '2025-07-15',
    '2025-07-16',
    21000,
    '山田',
    '太郎',
    'ヤマダ',
    'タロウ',
    '03-1234-5678',
    '150',
    '0001',
    '東京都渋谷区渋谷3-1-1 渋谷第一ビル8F',
    FALSE
  );

INSERT INTO favorites (user_id, plan_id) VALUES
  (1,2),
  (1,4);