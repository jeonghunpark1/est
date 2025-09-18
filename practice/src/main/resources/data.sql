-- Member-Subscription 초기 데이터 (Team 제거 버전)

-- 회원 데이터
insert into member (name) values ('홍길동');
insert into member (name) values ('김철수');
insert into member (name) values ('이영희');
insert into member (name) values ('손흥민');

-- 구독 데이터 (member_id는 위 insert 순서 기준 1~4로 매핑)
insert into subscription (plan_name, price, member_id) values ('BASIC', 5000, 1);
insert into subscription (plan_name, price, member_id) values ('PRO',   12000, 1);

insert into subscription (plan_name, price, member_id) values ('BASIC', 5000, 2);

insert into subscription (plan_name, price, member_id) values ('VIP',   20000, 3);

insert into subscription (plan_name, price, member_id) values ('PRO',   12000, 4);
insert into subscription (plan_name, price, member_id) values ('VIP',   20000, 4);
