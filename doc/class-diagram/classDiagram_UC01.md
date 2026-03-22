# クラス図 - UC01: 顧客情報を検索する

> **プロジェクト:** KES01001 注文受付業務改善プロジェクト
> **ソフトウェア:** KIDDA-LA業務システム
> **ユースケース:** UC01 顧客情報を検索する

```mermaid
classDiagram
    direction LR
    %% =========== クラス定義 ============

    class CustomerSearch_jsp {
    }

    class KiddaLaController{
        #doGet(
            request:HttpServletRequest,
            response:HttpServletResponse
        ):void
        #doPost(
            request:HttpServletRequest,
            response:HttpServletResponse
        ):void
    }

    class CustomerSearchAction{
        +execute(data:String[]):String[][]
    }

    class CustomerSearchDBAccess{
        -createConnection():Connection
        -closeConnection(con:Connection):void
        +searchCustomerByTel(tel:String):ArrayList＜Customer＞
        +searchCustomerByKana(kana:String):ArrayList＜Customer＞
        +searchCustomer(tel:String,kana:String):ArrayList＜Customer＞
    }

    class OrderControlUtility {
        +customerToArray(list:ArrayList~Customer~) String[][]
        +itemToArray(list:ArrayList~Item~) String[][]
        +orderToArray(orderDetailList:ArrayList＜OrderDetail＞):String[][]
        +getDate():String
    }
    class Customer{
        -custId: int
        -custName: String
        -kana: String
        -tel: String
        -address: String
        +Customer()
        +Customer(custId:int,custName:String,kana:String,tel:String,address:String)
        +getCustId():int
        +setCustId(custId:int):void
        +getCustName():String
        +setCustName(custName:String):void
        +getKana():String
        +setKana(kana:String):void
        +getTel():String
        +setTel(tel:String):void
        +getAddress():String
        +setAddress(address:String):void
    }

    %% =========== リレーション ============
    CustomerSearch_jsp ..> KiddaLaController
    KiddaLaController ..> CustomerSearchAction
    CustomerSearchAction ..> CustomerSearchDBAccess
    OrderControlUtility ..> Customer
    CustomerSearchDBAccess ..> Customer

    %% =========== 作業箇所の注釈 ============
    note for CustomerSearchDBAccess "★作業②-1 クラス図を完成させる"
    note for Customer "★作業②-2 クラス図を完成させる"
    
```