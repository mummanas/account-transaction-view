-- accounts data
insert into accounts values(100001, 'Account1', 'Current', sysdate(), 'INR', '100.50');
insert into accounts values(100002, 'Account2', 'Current', sysdate(), 'USD', '200.50');
insert into accounts values(100003, 'Account3', 'Savings', sysdate(), 'INR', '50.50');

-- trascations data
insert into transactions values(101, 10.5, 10, 'Debit', 'Transactions for Account1', sysdate(), 100001);
insert into transactions values(102, 20.5, 20, 'Credit', 'Transactions for Account1', sysdate(), 100001);
insert into transactions values(103, 30.5, 30, 'Debit', 'Transactions for Account1', sysdate(), 100001);

insert into transactions values(104, 40, 4, 'Debit', 'Transactions for Account2', sysdate(), 100002);
insert into transactions values(105, 50, 10, 'Credit', 'Transactions for Account2', sysdate(), 100002);
insert into transactions values(106, 4.5, 3, 'Debit', 'Transactions for Account2', sysdate(), 100002);

